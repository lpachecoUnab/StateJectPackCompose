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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.edu.unab.statejetpackcompose.R
import co.edu.unab.statejetpackcompose.logica.imagenDelDado
import co.edu.unab.statejetpackcompose.logica.lanzarDado
import co.edu.unab.statejetpackcompose.ui.componentes.BotonLanzar
import co.edu.unab.statejetpackcompose.ui.componentes.ContadorLanzamientos
import co.edu.unab.statejetpackcompose.ui.componentes.ImagenDado
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme

// Fase 2: Pantalla 'DadosScreen' refactorizada usando componentes sin estado (Stateless)
// e invocando la lógica de negocio aislada en 'Dado.kt'.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DadosScreen(modifier: Modifier = Modifier) {

    // Estado local preservado con rememberSaveable para sobrevivir a la rotación de pantalla.
    var caraActual by rememberSaveable { mutableIntStateOf(R.drawable.dice_1) }
    var contadorLanzamientos by rememberSaveable { mutableIntStateOf(0) }

    // Scaffold como contenedor principal de la pantalla con barra superior.
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Fase 2 · Dados con Componentes") },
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

            // Componente stateless para mostrar la imagen del dado según la cara actual.
            ImagenDado(imagenResId = caraActual)

            Spacer(modifier = Modifier.height(16.dp))

            // Componente stateless para mostrar la cantidad total de lanzamientos.
            ContadorLanzamientos(contador = contadorLanzamientos)

            Spacer(modifier = Modifier.height(16.dp))

            // Componente stateless para el botón de lanzamiento.
            // Al pulsar, se invoca 'lanzarDado()' para obtener el nuevo número y 'imagenDelDado()' para la imagen.
            BotonLanzar(onLanzar = {
                val numero = lanzarDado()
                caraActual = imagenDelDado(numero)
                contadorLanzamientos++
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
