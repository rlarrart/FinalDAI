package ar.edu.dai.robotmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import ar.edu.dai.robotmonitor.ui.RobotRoute
import ar.edu.dai.robotmonitor.ui.RobotViewModel
import ar.edu.dai.robotmonitor.ui.RobotViewModelFactory

/**
 * Solo hospeda la UI. No crea clientes, no consulta, no persiste: eso es del ViewModel/Repository.
 * `by viewModels` conserva la instancia ante rotación, por lo que la carga inicial no se repite.
 */
class MainActivity : ComponentActivity() {
    private val viewModel: RobotViewModel by viewModels { RobotViewModelFactory(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF174C72))) {
                RobotRoute(viewModel)
            }
        }
    }
}
