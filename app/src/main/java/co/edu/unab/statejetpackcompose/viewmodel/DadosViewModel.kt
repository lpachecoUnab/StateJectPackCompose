package co.edu.unab.statejetpackcompose.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import co.edu.unab.statejetpackcompose.logica.imagenDelDado
import co.edu.unab.statejetpackcompose.logica.lanzarDado

// ViewModel encargado de gestionar el estado de la pantalla de Dados y controlar la lógica de negocio.
// Sobrevive a rotaciones de pantalla y mantiene los logs de su ciclo de vida.
class DadosViewModel : ViewModel() {

    // Log del ciclo de vida: Se invoca automáticamente cuando Android instancia este ViewModel.
    init {
        Log.i("my-app", "DadosViewModel creado id=${hashCode()}")
    }

    // Estado observable 'uiState'.
    // El modificador 'private set' restringe la modificación del estado únicamente dentro de esta clase.
    var uiState by mutableStateOf(DadosUiState())
        private set

    // Manejador del evento 'onLanzar' invocado desde la UI.
    // Genera el nuevo lanzamiento y actualiza la copia inmutable de 'uiState'.
    fun onLanzar() {
        val nuevoNumero = lanzarDado()
        val nuevaCara = imagenDelDado(nuevoNumero)

        uiState = uiState.copy(
            caraActual = nuevaCara,
            numero = nuevoNumero,
            contadorLanzamientos = uiState.contadorLanzamientos + 1
        )
    }

    // Log del ciclo de vida: Se ejecuta cuando la Activity propietaria finaliza y el ViewModel se destruye de memoria.
    override fun onCleared() {
        super.onCleared()
        Log.i("my-app", "DadosViewModel destruido id=${hashCode()}")
    }
}
