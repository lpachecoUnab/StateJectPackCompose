package co.edu.unab.statejetpackcompose

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlin.math.ceil

data class IVAUIState(
    val valorInput: String = "",
    val porcentajeInput: String = "",
    val valor: Double = 0.0,
    val porcentaje: Double = 0.0,
    val iva: Double = 0.0,
    val total: Double = 0.0,
    val redondear: Boolean = false
)
class IvaViewModel: ViewModel() {
    init {
        Log.i("my-app", "IvaViewModel")
    }

    var uiState by mutableStateOf(IVAUIState())
        private set

    fun onValorChange(nuevo: String) =
//        uiState.copy(valorInput = nuevo)
        actualizar(uiState.copy(valorInput = nuevo))


    fun onPorcentajeChange(nuevo: String)
    = actualizar(uiState.copy(porcentajeInput = nuevo))

    fun onRedondearChange(nuevo: Boolean)
    = actualizar(uiState.copy(redondear = nuevo))

    fun actualizar(estado: IVAUIState){
        var valor = estado.valorInput.toDoubleOrNull() ?: 0.0
        var porcentaje = estado.porcentajeInput.toDoubleOrNull() ?: 0.0
        var total =
            if (estado.redondear) ceil (valor + (valor * porcentaje / 100))
            else valor + (valor * porcentaje / 100)

        uiState = estado.copy(
            valor = valor,
            porcentaje = porcentaje,
            total = total
        )
    }
}