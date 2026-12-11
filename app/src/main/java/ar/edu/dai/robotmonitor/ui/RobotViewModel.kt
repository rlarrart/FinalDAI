package ar.edu.dai.robotmonitor.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ar.edu.dai.robotmonitor.data.OperationResult
import ar.edu.dai.robotmonitor.data.OperatorLookupException
import ar.edu.dai.robotmonitor.data.OperatorRepository
import ar.edu.dai.robotmonitor.data.RefreshResult
import ar.edu.dai.robotmonitor.data.RobotRepository
import ar.edu.dai.robotmonitor.domain.FleetSnapshot
import ar.edu.dai.robotmonitor.domain.OperationBlockReason
import ar.edu.dai.robotmonitor.domain.OperationOutcome
import ar.edu.dai.robotmonitor.domain.OperationPolicy
import ar.edu.dai.robotmonitor.domain.RobotFilter
import ar.edu.dai.robotmonitor.domain.applyFilter
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private data class RefreshState(val isRefreshing: Boolean = false, val error: String? = null)
private data class Controls(val filter: RobotFilter, val search: String)
private data class Ephemeral(
    val operations: Map<String, OperationOutcome>,
    val operator: OperatorUiState,
    val now: Long
)

class RobotViewModel(
    private val robots: RobotRepository,
    private val operators: OperatorRepository,
    private val clock: () -> Long = { System.currentTimeMillis() },
    tickMillis: Long = 1_000L
) : ViewModel(), RobotActions {

    // ---- Fuentes de estado -------------------------------------------------------------

    /** Room es la fuente de verdad. Eagerly: la validación de acciones siempre ve el dato vigente. */
    private val snapshot: StateFlow<FleetSnapshot?> =
        robots.observeFleet().stateIn(viewModelScope, SharingStarted.Eagerly, null)

    // La carga inicial arranca "en curso": init la dispara una única vez por ViewModel.
    private val refreshState = MutableStateFlow(RefreshState(isRefreshing = true))
    private val filter = MutableStateFlow(RobotFilter.ALL)
    private val search = MutableStateFlow("")

    /** Resultados por robot. Vive en el ViewModel: sobrevive a rotación y a segundo plano. */
    private val operations = MutableStateFlow<Map<String, OperationOutcome>>(emptyMap())
    private val operator = MutableStateFlow<OperatorUiState>(OperatorUiState.Idle)

    /** Reloj para que la antigüedad y el bloqueo por telemetría vieja se actualicen solos. */
    private val ticker = flow {
        while (true) {
            emit(clock())
            delay(tickMillis)
        }
    }

    private var refreshJob: Job? = null

    private val controls = combine(filter, search) { f, s -> Controls(f, s) }
    private val ephemeral = combine(operations, operator, ticker) { ops, op, now ->
        Ephemeral(ops, op, now)
    }

    val uiState: StateFlow<RobotUiState> =
        combine(snapshot, refreshState, controls, ephemeral) { snap, refresh, c, e ->
            buildState(snap, refresh, c, e)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RobotUiState())

    init {
        // Carga inicial controlada: una vez por ViewModel, no por recomposición ni por rotación.
        launchRefresh()
    }

    // ---- Acciones ----------------------------------------------------------------------

    override fun onRefresh() = launchRefresh()

    override fun onFilterChange(filter: RobotFilter) {
        this.filter.value = filter
    }

    override fun onSearchChange(text: String) {
        search.value = text
    }

    override fun onLookupOperator() {
        var started = false
        operator.update { current ->
            if (current is OperatorUiState.Loading) {
                started = false
                current
            } else {
                started = true
                OperatorUiState.Loading
            }
        }
        if (!started) return
        viewModelScope.launch {
            operator.value = try {
                OperatorUiState.Success(operators.lookup())
            } catch (e: OperatorLookupException) {
                OperatorUiState.Error(e.origin?.label, "No se pudo consultar el operador.")
            }
        }
    }

    override fun onRequestOperation(robotId: String) {
        requestOperation(robotId)
    }

    /**
     * Valida y, si corresponde, inicia la solicitud. La validación se hace ACÁ (con el dato vigente
     * de Room y el reloj de este instante), no en el botón. Devuelve los motivos de rechazo o vacío
     * si se inició. Nunca reenvía por su cuenta: cada envío nace de una acción explícita.
     */
    fun requestOperation(robotId: String): List<OperationBlockReason> {
        val now = clock()
        val robot = snapshot.value?.robots?.firstOrNull { it.id == robotId }
        var reasons: List<OperationBlockReason> = emptyList()

        // Evaluación + reserva del "en curso" en una única operación atómica:
        // dos toques seguidos no pueden pasar ambos la validación.
        operations.update { current ->
            reasons = if (robot == null) {
                listOf(OperationBlockReason.RobotNotFound)
            } else {
                OperationPolicy.validate(
                    robot, now, requestInFlight = current[robotId] is OperationOutcome.InFlight
                )
            }
            if (reasons.isEmpty()) current + (robotId to OperationOutcome.InFlight) else current
        }
        if (reasons.isNotEmpty()) return reasons

        viewModelScope.launch {
            val outcome = when (val result = robots.requestOperation(robotId)) {
                is OperationResult.Accepted -> OperationOutcome.Accepted(result.detail)
                is OperationResult.Rejected -> OperationOutcome.Rejected(result.detail)
                is OperationResult.Unknown -> OperationOutcome.Unknown(result.cause)
            }
            operations.update { it + (robotId to outcome) }
        }
        return emptyList()
    }

    private fun launchRefresh() {
        if (refreshJob?.isActive == true) return // sin consultas superpuestas
        refreshState.update { it.copy(isRefreshing = true) } // el error previo se mantiene hasta resolver
        refreshJob = viewModelScope.launch {
            refreshState.value = when (val result = robots.refresh()) {
                RefreshResult.Success -> RefreshState(isRefreshing = false, error = null)
                is RefreshResult.Failure -> RefreshState(isRefreshing = false, error = result.message)
            }
        }
    }

    // ---- Construcción del estado -------------------------------------------------------

    private fun buildState(
        snap: FleetSnapshot?,
        refresh: RefreshState,
        controls: Controls,
        eph: Ephemeral
    ): RobotUiState {
        val status = when {
            snap == null -> FleetStatus.LOADING
            snap.hasStoredFleet -> when {
                refresh.error != null -> FleetStatus.ERROR_WITH_DATA
                snap.robots.isEmpty() -> FleetStatus.EMPTY_CONFIRMED
                else -> FleetStatus.CONTENT
            }
            refresh.error != null -> FleetStatus.ERROR_NO_DATA
            else -> FleetStatus.LOADING
        }
        val all = snap?.robots.orEmpty()
        val visible = all.applyFilter(controls.filter, controls.search)
        return RobotUiState(
            fleetStatus = status,
            errorMessage = refresh.error,
            isRefreshing = refresh.isRefreshing,
            lastSyncAt = snap?.lastSyncAt,
            filter = controls.filter,
            search = controls.search,
            totalCount = all.size,
            criticalCount = all.count { it.isCritical },
            items = visible.map { robot ->
                val outcome = eph.operations[robot.id]
                RobotItemUi(
                    robot = robot,
                    ageSeconds = robot.telemetryAgeMillis(eph.now) / 1000L,
                    isCritical = robot.isCritical,
                    blockReasons = OperationPolicy.validate(
                        robot, eph.now, requestInFlight = outcome is OperationOutcome.InFlight
                    ),
                    outcome = outcome
                )
            },
            operator = eph.operator
        )
    }
}
