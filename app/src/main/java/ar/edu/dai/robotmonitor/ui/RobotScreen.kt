package ar.edu.dai.robotmonitor.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ar.edu.dai.robotmonitor.domain.OperationBlockReason
import ar.edu.dai.robotmonitor.domain.OperationOutcome
import ar.edu.dai.robotmonitor.domain.OperationPolicy
import ar.edu.dai.robotmonitor.domain.RobotFilter
import java.text.DateFormat
import java.util.Date

private val Critical = Color(0xFFB3261E)
private val Ok = Color(0xFF1B6B3A)
private val Warn = Color(0xFF8A5A00)

/** Punto de entrada: obtiene el estado del ViewModel con conocimiento del ciclo de vida. */
@Composable
fun RobotRoute(viewModel: RobotViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    RobotScreen(state = state, actions = viewModel)
}

/** Pantalla sin estado propio: recibe estado inmutable y emite acciones. No toca datos. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RobotScreen(state: RobotUiState, actions: RobotActions) {
    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text("Robot Operations Monitor", style = MaterialTheme.typography.headlineSmall)
                Text("DAI · Final práctico", style = MaterialTheme.typography.labelMedium)
            }
            item { OperatorCard(state.operator, actions::onLookupOperator) }
            item {
                OutlinedTextField(
                    value = state.search, onValueChange = actions::onSearchChange,
                    label = { Text("Buscar por nombre o ID") }, singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = state.filter == RobotFilter.ALL,
                        onClick = { actions.onFilterChange(RobotFilter.ALL) },
                        label = { Text("Todos (${state.totalCount})") }
                    )
                    FilterChip(
                        selected = state.filter == RobotFilter.CRITICAL,
                        onClick = { actions.onFilterChange(RobotFilter.CRITICAL) },
                        label = { Text("Críticos (${state.criticalCount})") }
                    )
                }
            }
            item {
                Button(
                    onClick = actions::onRefresh, enabled = !state.isRefreshing,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Actualizar") }
                if (state.isRefreshing) LinearProgressIndicator(Modifier.fillMaxWidth())
            }
            item { FleetBanner(state) }

            if (state.fleetStatus == FleetStatus.CONTENT || state.fleetStatus == FleetStatus.ERROR_WITH_DATA) {
                item { Text("Robots: ${state.items.size}", style = MaterialTheme.typography.titleMedium) }
                if (state.items.isEmpty() && state.totalCount > 0) {
                    item {
                        Text(
                            "Ningún robot coincide con el filtro o la búsqueda.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
                items(state.items, key = { it.robot.id }) { robotUi ->
                    RobotCard(robotUi, onRequest = { actions.onRequestOperation(robotUi.robot.id) })
                }
            }
        }
    }
}

@Composable
private fun FleetBanner(state: RobotUiState) {
    val synced = state.lastSyncAt?.let {
        "Última consulta válida: " + DateFormat.getTimeInstance().format(Date(it))
    }
    when (state.fleetStatus) {
        FleetStatus.LOADING -> Text("Cargando flota…", style = MaterialTheme.typography.bodyMedium)
        FleetStatus.CONTENT -> if (synced != null) Text(synced, style = MaterialTheme.typography.bodySmall)
        FleetStatus.EMPTY_CONFIRMED -> Column {
            Text("Flota vacía confirmada: la consulta fue exitosa y no hay robots.",
                style = MaterialTheme.typography.bodyMedium)
            if (synced != null) Text(synced, style = MaterialTheme.typography.bodySmall)
        }
        FleetStatus.ERROR_NO_DATA -> Text(
            "Error sin datos: ${state.errorMessage}. No hay una flota almacenada para mostrar.",
            color = Critical, style = MaterialTheme.typography.bodyMedium
        )
        FleetStatus.ERROR_WITH_DATA -> Column {
            Text(
                "La última consulta falló (${state.errorMessage}). " +
                    if (state.totalCount == 0) "La última flota válida estaba vacía."
                    else "Se muestran los últimos datos válidos, que pueden estar desactualizados.",
                color = Warn, style = MaterialTheme.typography.bodyMedium
            )
            if (synced != null) Text(synced, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun OperatorCard(state: OperatorUiState, onLookup: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("Operador", style = MaterialTheme.typography.titleSmall)
            OutlinedButton(
                onClick = onLookup, enabled = state !is OperatorUiState.Loading
            ) { Text("Consultar operador") }
            if (state is OperatorUiState.Loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            val text = when (state) {
                OperatorUiState.Idle -> "Sin consulta"
                OperatorUiState.Loading -> "Consultando operador..."
                is OperatorUiState.Success ->
                    "${state.info.origin.label}: ${state.info.name} (${state.info.username})"
                is OperatorUiState.Error ->
                    (state.originLabel?.let { "$it: " } ?: "") + state.message
            }
            Text(text, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun RobotCard(item: RobotItemUi, onRequest: () -> Unit) {
    val robot = item.robot
    val inFlight = item.outcome is OperationOutcome.InFlight
    Card(
        Modifier.fillMaxWidth(),
        colors = if (item.isCritical) CardDefaults.cardColors(containerColor = Color(0xFFFCEDEB))
        else CardDefaults.cardColors()
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("${robot.id} · ${robot.name}", style = MaterialTheme.typography.titleMedium)
            Text("Sector: ${robot.sector}")
            Text("Batería: ${robot.battery}% · Estado: ${robot.status}")
            if (item.isCritical) {
                Text("CRÍTICO", color = Critical, style = MaterialTheme.typography.labelLarge)
            }
            LinearProgressIndicator(
                progress = (robot.battery / 100f).coerceIn(0f, 1f),
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                "Antigüedad de telemetría: ${item.ageSeconds}s (máx. ${OperationPolicy.MAX_TELEMETRY_AGE_MILLIS / 1000}s)",
                style = MaterialTheme.typography.bodySmall
            )
            Button(onClick = onRequest, enabled = item.canRequest, modifier = Modifier.fillMaxWidth()) {
                Text(if (inFlight) "Solicitud en curso…" else "Solicitar operación")
            }
            if (inFlight) LinearProgressIndicator(Modifier.fillMaxWidth())
            if (!item.canRequest && !inFlight) {
                Text(
                    "No se puede solicitar: " + item.blockReasons.joinToString("; ") { it.message() },
                    color = Warn, style = MaterialTheme.typography.bodySmall
                )
            }
            item.outcome?.let { OutcomeText(it) }
        }
    }
}

@Composable
private fun OutcomeText(outcome: OperationOutcome) {
    val (text, color) = when (outcome) {
        OperationOutcome.InFlight -> "Solicitud en curso: esperando respuesta del gateway." to Warn
        is OperationOutcome.Accepted ->
            "Aceptada por el gateway (${outcome.detail}). Esto NO confirma que el robot la haya ejecutado." to Ok
        is OperationOutcome.Rejected -> "Rechazada explícitamente: ${outcome.detail}." to Critical
        is OperationOutcome.Unknown ->
            "Resultado desconocido (${outcome.cause}). No se sabe si el robot la recibió; no se reenvía sola." to Warn
    }
    Text(text, color = color, style = MaterialTheme.typography.bodySmall)
}

private fun OperationBlockReason.message(): String = when (this) {
    OperationBlockReason.InFlight -> "ya hay una solicitud en curso"
    is OperationBlockReason.NotIdle -> "el estado es ${status} (debe ser IDLE)"
    is OperationBlockReason.LowBattery -> "batería $battery% (mínimo ${OperationPolicy.MIN_BATTERY}%)"
    is OperationBlockReason.StaleTelemetry ->
        "telemetría de hace ${ageSeconds}s (máximo ${OperationPolicy.MAX_TELEMETRY_AGE_MILLIS / 1000}s)"
    OperationBlockReason.RobotNotFound -> "el robot ya no está en la flota"
}
