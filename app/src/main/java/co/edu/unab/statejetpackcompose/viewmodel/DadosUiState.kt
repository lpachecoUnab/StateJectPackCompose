package co.edu.unab.statejetpackcompose.viewmodel

import co.edu.unab.statejetpackcompose.R

// Data class inmutable que representa la estructura completa del estado de la interfaz de usuario para la pantalla de Dados.
// Al definir sus propiedades con 'val', garantizamos que solo el ViewModel pueda emitir una nueva copia del estado (Single Source of Truth).
data class DadosUiState(
    val caraActual: Int = R.drawable.dice_1,
    val numero: Int = 1,
    val contadorLanzamientos: Int = 0
)
