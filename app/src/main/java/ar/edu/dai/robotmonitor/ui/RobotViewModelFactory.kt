package ar.edu.dai.robotmonitor.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import ar.edu.dai.robotmonitor.data.DefaultOperatorRepository
import ar.edu.dai.robotmonitor.data.DefaultRobotRepository
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.remote.ApiClient

/**
 * Único lugar que ensambla dependencias. Solo se invoca cuando el ViewModel todavía no existe
 * (la rotación reutiliza la instancia), así que no se recrea el cliente ni se repite la carga inicial.
 */
class RobotViewModelFactory(context: Context) : ViewModelProvider.Factory {
    private val appContext = context.applicationContext

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        require(modelClass.isAssignableFrom(RobotViewModel::class.java)) {
            "ViewModel no soportado: ${modelClass.name}"
        }
        val client = ApiClient(MockSettings(appContext))
        val database = RobotDatabase.get(appContext)
        return RobotViewModel(
            robots = DefaultRobotRepository(client.api, database),
            operators = DefaultOperatorRepository(client)
        ) as T
    }
}
