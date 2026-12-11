package ar.edu.dai.robotmonitor.ui

import ar.edu.dai.robotmonitor.data.OperatorInfo
import ar.edu.dai.robotmonitor.domain.OperationBlockReason
import ar.edu.dai.robotmonitor.domain.OperationOutcome
import ar.edu.dai.robotmonitor.domain.Robot
import ar.edu.dai.robotmonitor.domain.RobotFilter

/** Los cuatro estados que la consigna pide distinguir (más el contenido normal). */
enum class FleetStatus {
    /** Todavía no hay datos ni error: carga inicial en curso. */
    LOADING,

    /** Hay datos almacenados y no hubo error en la última consulta. */
    CONTENT,

    /** La última consulta exitosa devolvió una flota vacía (confirmado, no es "sin datos"). */
    EMPTY_CONFIRMED,

    /** Falló la consulta y no existe ninguna flota válida almacenada. */
    ERROR_NO_DATA,

    /** Falló la consulta pero se muestra la última flota válida almacenada. */
    ERROR_WITH_DATA
}

data class RobotItemUi(
    val robot: Robot,
    val ageSeconds: Long,
    val isCritical: Boolean,
    /** Vacío = se puede solicitar. Calculado con la misma política que valida el ViewModel. */
    val blockReasons: List<OperationBlockReason>,
    val outcome: OperationOutcome?
) {
    val canRequest: Boolean get() = blockReasons.isEmpty()
}

sealed interface OperatorUiState {
    data object Idle : OperatorUiState
    data object Loading : OperatorUiState
    data class Success(val info: OperatorInfo) : OperatorUiState
    data class Error(val originLabel: String?, val message: String) : OperatorUiState
}

data class RobotUiState(
    val fleetStatus: FleetStatus = FleetStatus.LOADING,
    val errorMessage: String? = null,
    val isRefreshing: Boolean = false,
    val lastSyncAt: Long? = null,
    val filter: RobotFilter = RobotFilter.ALL,
    val search: String = "",
    val totalCount: Int = 0,
    val criticalCount: Int = 0,
    val items: List<RobotItemUi> = emptyList(),
    val operator: OperatorUiState = OperatorUiState.Idle
)

/** Acciones que la UI comunica al ViewModel. La UI no ejecuta lógica de datos. */
interface RobotActions {
    fun onRefresh()
    fun onFilterChange(filter: RobotFilter)
    fun onSearchChange(text: String)
    fun onRequestOperation(robotId: String)
    fun onLookupOperator()
}
