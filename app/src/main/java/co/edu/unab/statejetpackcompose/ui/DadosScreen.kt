package co.edu.unab.statejetpackcompose.ui

import android.util.Log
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import co.edu.unab.statejetpackcompose.ui.componentes.BotonLanzar
import co.edu.unab.statejetpackcompose.ui.componentes.ComparativaEstadosCard
import co.edu.unab.statejetpackcompose.ui.componentes.ImagenDado
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme
import co.edu.unab.statejetpackcompose.viewmodel.DadosViewModel

// Fase 1D: Comparativa práctica entre los 4 tipos de almacenamiento de estado en Compose:
// 1. Variable local (contadorLocal) -> Se reinicia en cada recomposición.
// 2. remember (contadorRemember) -> Mantiene valor en recomposición, se reinicia al rotar.
// 3. rememberSaveable (contadorSaveable) -> Sobrevive a recomposición y a rotación.
// 4. ViewModel (myViewModel.uiState) -> Sobrevive a recomposición y rotación (patrón arquitectónico oficial).
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DadosScreen(
    modifier: Modifier = Modifier,
    myViewModel: DadosViewModel = viewModel()
) {
    // Obtenemos el estado inmutable desde el ViewModel.
    val estado = myViewModel.uiState

    // 1. Variable local simple: No es preservada por Compose; se reinicia a 0 en cada recomposición.
    var contadorLocal = 0

    // 2. remember: Guarda el valor durante la recomposición en memoria, pero se destruye al rotar la pantalla.
    var contadorRemember by remember { mutableIntStateOf(0) }

    // 3. rememberSaveable: Guarda el valor en un Bundle, por lo que sobrevive a cambios de configuración (rotación).
    var contadorSaveable by rememberSaveable { mutableIntStateOf(0) }

    // Logcat de Recomposición: Registra en Logcat el valor de los 4 contadores cada vez que la pantalla se redibuja.
    Log.i(
        "my-app",
        "Recomposición DadosScreen -> local=$contadorLocal | remember=$contadorRemember | saveable=$contadorSaveable | viewModel=${estado.contadorLanzamientos}"
    )

    // Scaffold como contenedor principal con la barra superior TopAppBar.
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Fase 1D · Comparativa de Estados") },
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

            // Componente stateless para mostrar la imagen del dado actual.
            ImagenDado(imagenResId = estado.caraActual)

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjeta visual comparativa con los 4 contadores en tiempo real.
            ComparativaEstadosCard(
                local = contadorLocal,
                remember = contadorRemember,
                saveable = contadorSaveable,
                viewModel = estado.contadorLanzamientos
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Al hacer clic, incrementamos las 4 variables simultáneamente para evaluar cuál sobrevive.
            BotonLanzar(onLanzar = {
                contadorLocal++
                contadorRemember++
                contadorSaveable++
                myViewModel.onLanzar()
            })
        }
    }
}

// Vista previa para Android Studio con el tema aplicado.
@Preview(showBackground = true)
@Composable
fun DadosScreenPreview() {
    StateJetPackComposeTheme {
        DadosScreen()
    }
}
