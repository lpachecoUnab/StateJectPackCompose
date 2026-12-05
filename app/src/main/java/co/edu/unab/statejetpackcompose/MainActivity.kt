package co.edu.unab.statejetpackcompose

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import co.edu.unab.statejetpackcompose.ui.DadosScreen
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme

// MainActivity representa la ventana y el ciclo de vida principal de la aplicación en Android.
class MainActivity : ComponentActivity() {

    // 1. onCreate: Se ejecuta cuando la Activity es creada por primera vez en memoria.
    // Aquí se inicializan variables de configuración y se define la interfaz de usuario con setContent.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.i("my-app", "onCreate: Activity creada id=${hashCode()}")
        setContent {
            StateJetPackComposeTheme {
                DadosScreen()
            }
        }
    }

    // 2. onStart: Se ejecuta cuando la Activity se vuelve visible ante el usuario.
    // Prepara la interfaz para que aparezca en pantalla.
    override fun onStart() {
        super.onStart()
        Log.i("my-app", "onStart: Activity visible id=${hashCode()}")
    }

    // 3. onResume: Se ejecuta cuando la Activity entra en primer plano y está lista para interactuar.
    // Es el estado en el que el usuario interactúa activamente con la app.
    override fun onResume() {
        super.onResume()
        Log.i("my-app", "onResume: Activity interactiva (en primer plano) id=${hashCode()}")
    }

    // 4. onPause: Se ejecuta cuando la Activity pierde el foco parcialmente (ej. se abre otra ventana o diálogo).
    // Se usa para pausar animaciones o guardar datos temporales.
    override fun onPause() {
        super.onPause()
        Log.i("my-app", "onPause: Activity perdiendo foco id=${hashCode()}")
    }

    // 5. onStop: Se ejecuta cuando la Activity deja de ser visible completamente para el usuario.
    // Ocurre cuando el usuario minimiza la app o abre otra aplicación.
    override fun onStop() {
        super.onStop()
        Log.i("my-app", "onStop: Activity oculta en segundo plano id=${hashCode()}")
    }

    // 6. onRestart: Se ejecuta cuando la Activity vuelve a iniciarse tras haber estado detenida (onStop).
    // Ocurre justo antes de pasar de nuevo por onStart.
    override fun onRestart() {
        super.onRestart()
        Log.i("my-app", "onRestart: Activity reiniciando id=${hashCode()}")
    }

    // 7. onDestroy: Se ejecuta antes de que la Activity sea destruida por completo de la memoria.
    // Ocurre si el usuario cierra la aplicación o si el sistema necesita liberar memoria.
    override fun onDestroy() {
        super.onDestroy()
        Log.i("my-app", "onDestroy: Activity destruida id=${hashCode()}")
    }
}
