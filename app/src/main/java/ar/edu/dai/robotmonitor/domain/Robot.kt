package ar.edu.dai.robotmonitor.domain

/**
 * Modelo de dominio puro (sin Android, Room ni Retrofit).
 * Las reglas de negocio viven acá para poder aplicarlas desde el ViewModel
 * y no depender del estado visual de un botón.
 */
enum class RobotStatus {
    IDLE, WORKING, ERROR,

    /** Valor recibido que el cliente no reconoce. Nunca habilita operaciones. */
    UNKNOWN;

    companion object {
        fun parse(raw: String): RobotStatus =
            entries.firstOrNull { it != UNKNOWN && it.name == raw } ?: UNKNOWN
    }
}

data class Robot(
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: RobotStatus,
    /** Epoch en milisegundos: instante en que se generó la muestra de telemetría. */
    val updatedAt: Long
) {
    /** Condición crítica: estado ERROR **o** batería estrictamente inferior al 20 %. */
    val isCritical: Boolean
        get() = status == RobotStatus.ERROR || battery < CRITICAL_BATTERY_BELOW

    /** Antigüedad de la telemetría respecto de [now]. Nunca negativa (reloj adelantado). */
    fun telemetryAgeMillis(now: Long): Long = (now - updatedAt).coerceAtLeast(0L)

    companion object {
        const val CRITICAL_BATTERY_BELOW = 20
    }
}

/** Última flota válida conocida. [lastSyncAt] es null si nunca hubo una consulta exitosa. */
data class FleetSnapshot(
    val robots: List<Robot>,
    val lastSyncAt: Long?
) {
    /** Hay información válida almacenada, aunque sea una flota vacía confirmada. */
    val hasStoredFleet: Boolean get() = robots.isNotEmpty() || lastSyncAt != null
}

enum class RobotFilter { ALL, CRITICAL }

fun List<Robot>.applyFilter(filter: RobotFilter, search: String): List<Robot> {
    val query = search.trim()
    return filter { robot ->
        val matchesSearch = query.isEmpty() ||
            robot.name.contains(query, ignoreCase = true) ||
            robot.id.contains(query, ignoreCase = true)
        val matchesFilter = filter == RobotFilter.ALL || robot.isCritical
        matchesSearch && matchesFilter
    }
}

/** Motivos por los que NO se puede iniciar una solicitud. */
sealed interface OperationBlockReason {
    data object InFlight : OperationBlockReason
    data class NotIdle(val status: RobotStatus) : OperationBlockReason
    data class LowBattery(val battery: Int) : OperationBlockReason
    data class StaleTelemetry(val ageSeconds: Long) : OperationBlockReason
    data object RobotNotFound : OperationBlockReason
}

/** Resultado de una solicitud ya iniciada. */
sealed interface OperationOutcome {
    /** Enviada; todavía no hay respuesta. */
    data object InFlight : OperationOutcome

    /** El gateway la aceptó. NO prueba que el robot la haya ejecutado físicamente. */
    data class Accepted(val detail: String) : OperationOutcome

    /** Rechazo explícito: sabemos que no se aceptó. */
    data class Rejected(val detail: String) : OperationOutcome

    /** Falla de comunicación: no sabemos si el gateway la recibió o la aplicó. */
    data class Unknown(val cause: String) : OperationOutcome
}

object OperationPolicy {
    const val MIN_BATTERY = 20
    const val MAX_TELEMETRY_AGE_MILLIS = 30_000L

    /**
     * Devuelve TODOS los motivos de bloqueo (lista vacía = se puede solicitar).
     * Las cuatro condiciones deben cumplirse simultáneamente.
     * [now] se toma en el momento de evaluar, nunca en el de renderizar.
     */
    fun validate(robot: Robot, now: Long, requestInFlight: Boolean): List<OperationBlockReason> =
        buildList {
            if (requestInFlight) add(OperationBlockReason.InFlight)
            if (robot.status != RobotStatus.IDLE) add(OperationBlockReason.NotIdle(robot.status))
            if (robot.battery < MIN_BATTERY) add(OperationBlockReason.LowBattery(robot.battery))
            val age = robot.telemetryAgeMillis(now)
            if (age > MAX_TELEMETRY_AGE_MILLIS) add(OperationBlockReason.StaleTelemetry(age / 1000L))
        }
}
