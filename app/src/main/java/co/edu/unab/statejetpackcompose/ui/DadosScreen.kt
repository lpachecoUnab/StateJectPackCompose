package co.edu.unab.statejetpackcompose.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import co.edu.unab.statejetpackcompose.ui.componentes.BotonLanzar
import co.edu.unab.statejetpackcompose.ui.componentes.ContadorLanzamientos
import co.edu.unab.statejetpackcompose.ui.componentes.ImagenDado
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme
import co.edu.unab.statejetpackcompose.viewmodel.DadosViewModel

// Fase 1C: Pantalla 'DadosScreen' vinculada al 'DadosViewModel' mediante la función viewModel().
// Toda la UI pasa a ser puramente representativa y reactiva al estado provisto por el ViewModel.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DadosScreen(
    modifier: Modifier = Modifier,
    myViewModel: DadosViewModel = viewModel()
) {
    // Obtenemos el estado inmutable desde el ViewModel.
    val estado = myViewModel.uiState

    // Scaffold como contenedor principal de la pantalla con barra de título.
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Fase 1C · Dados con ViewModel") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Componente stateless para la imagen del dado usando el estado del ViewModel.
            ImagenDado(imagenResId = estado.caraActual)

            Spacer(modifier = Modifier.height(16.dp))

            // Componente stateless para el contador usando el estado del ViewModel.
            ContadorLanzamientos(contador = estado.contadorLanzamientos)

            Spacer(modifier = Modifier.height(16.dp))

            // El botón de acción notifica directamente al ViewModel ejecutando 'myViewModel.onLanzar()'.
            BotonLanzar(onLanzar = {
                myViewModel.onLanzar()
            })
        }
    }
}

// Vista previa para Android Studio con el tema de la aplicación.
@Preview(showBackground = true)
@Composable
fun DadosScreenPreview() {
    StateJetPackComposeTheme {
        DadosScreen()
    }
}
