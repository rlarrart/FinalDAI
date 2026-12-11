package ar.edu.dai.robotmonitor.data

import ar.edu.dai.robotmonitor.mock.OperatorSource
import ar.edu.dai.robotmonitor.remote.ApiClient

enum class OperatorOrigin(val label: String) {
    PUBLIC("HTTPS público"), MOCK("Mock local")
}

data class OperatorInfo(val origin: OperatorOrigin, val name: String, val username: String)

/** Error de la consulta auxiliar. Conserva el origen intentado: no hay fallback que oculte la falla. */
class OperatorLookupException(val origin: OperatorOrigin?, cause: Throwable) : Exception(cause)

interface OperatorRepository {
    /** Lanza [OperatorLookupException] ante cualquier falla (y CancellationException si se cancela). */
    suspend fun lookup(): OperatorInfo
}

class DefaultOperatorRepository(private val client: ApiClient) : OperatorRepository {
    override suspend fun lookup(): OperatorInfo {
        var origin: OperatorOrigin? = null
        try {
            val source = client.operatorSource()
            origin = if (source == OperatorSource.PUBLIC) OperatorOrigin.PUBLIC else OperatorOrigin.MOCK
            val api = if (source == OperatorSource.PUBLIC) client.publicOperator else client.mockOperator
            val dto = api.consultarOperador()
            return OperatorInfo(origin, dto.name, dto.username)
        } catch (e: kotlinx.coroutines.CancellationException) {
            throw e
        } catch (e: Exception) {
            throw OperatorLookupException(origin, e)
        }
    }
}
