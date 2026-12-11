package ar.edu.dai.robotmonitor.data

import ar.edu.dai.robotmonitor.domain.FleetSnapshot
import ar.edu.dai.robotmonitor.domain.Robot
import ar.edu.dai.robotmonitor.domain.RobotStatus
import ar.edu.dai.robotmonitor.local.RobotDao
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.local.SyncStateEntity
import ar.edu.dai.robotmonitor.remote.RobotApi
import ar.edu.dai.robotmonitor.remote.RobotDto
import androidx.room.withTransaction
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

sealed interface RefreshResult {
    data object Success : RefreshResult
    data class Failure(val message: String) : RefreshResult
}

/** Resultado de POST /robots/{id}/operations ya clasificado. */
sealed interface OperationResult {
    /** Aceptada por el gateway. No demuestra ejecución física. */
    data class Accepted(val detail: String) : OperationResult

    /** Rechazo explícito (accepted = false o HTTP 4xx). */
    data class Rejected(val detail: String) : OperationResult

    /** Sin respuesta utilizable: no se sabe si se aplicó. */
    data class Unknown(val cause: String) : OperationResult
}

interface RobotRepository {
    /** Fuente de verdad local y observable. Emite al cambiar la flota o la marca de sincronización. */
    fun observeFleet(): Flow<FleetSnapshot>

    /** Consulta la flota completa y reemplaza Room en una transacción. Nunca lanza (salvo cancelación). */
    suspend fun refresh(): RefreshResult

    /** Un único intento. Nunca reintenta ni reenvía. Nunca lanza (salvo cancelación). */
    suspend fun requestOperation(robotId: String): OperationResult
}

class DefaultRobotRepository(
    private val api: RobotApi,
    private val database: RobotDatabase,
    private val dao: RobotDao = database.robotDao(),
    private val clock: () -> Long = { System.currentTimeMillis() }
) : RobotRepository {

    override fun observeFleet(): Flow<FleetSnapshot> =
        combine(dao.observarTodos(), dao.observarSync()) { robots, sync ->
            FleetSnapshot(robots.map { it.toDomain() }, sync?.lastSyncAt)
        }

    override suspend fun refresh(): RefreshResult {
        // 1) Red. Si falla, Room NO se toca: la última información válida queda intacta.
        val remote: List<RobotDto> = try {
            api.obtenerRobots()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            return RefreshResult.Failure(describeFetchError(e))
        }
        // 2) Persistencia atómica: borrar + insertar + marca de sincronización, todo o nada.
        //    Una lista vacía es válida (flota vacía) y borra la tabla.
        return try {
            database.withTransaction {
                dao.eliminarTodos()
                dao.insertarTodos(remote.map { it.toEntity() })
                dao.guardarSync(SyncStateEntity(lastSyncAt = clock()))
            }
            RefreshResult.Success
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            // Excepción dentro de withTransaction => rollback: se conserva lo anterior.
            RefreshResult.Failure("No se pudo guardar la flota recibida (se conserva la anterior)")
        }
    }

    override suspend fun requestOperation(robotId: String): OperationResult = try {
        val reply = api.solicitarOperacion(robotId)
        if (reply.accepted) OperationResult.Accepted(reply.detail)
        else OperationResult.Rejected(reply.detail)
    } catch (e: CancellationException) {
        throw e
    } catch (e: HttpException) {
        // 4xx: el servidor respondió y no la aceptó. 5xx: no sabemos qué llegó a procesar.
        if (e.code() in 400..499) OperationResult.Rejected("El servidor respondió HTTP ${e.code()}")
        else OperationResult.Unknown("El servidor respondió HTTP ${e.code()}")
    } catch (e: SocketTimeoutException) {
        OperationResult.Unknown("Sin respuesta (tiempo de espera agotado)")
    } catch (e: IOException) {
        OperationResult.Unknown(e.message ?: "Falla de comunicación")
    } catch (e: Exception) {
        OperationResult.Unknown("Respuesta ilegible del servidor")
    }

    private fun describeFetchError(e: Exception): String = when (e) {
        is HttpException -> "El servidor respondió HTTP ${e.code()}"
        is SocketTimeoutException -> "Tiempo de espera agotado"
        is IOException -> e.message ?: "Falla de comunicación"
        else -> "Respuesta inválida del servidor"
    }
}

private fun RobotEntity.toDomain() =
    Robot(id, name, sector, battery, RobotStatus.parse(status), updatedAt)

private fun RobotDto.toEntity() =
    RobotEntity(id, name, sector, battery, status, updatedAt)
