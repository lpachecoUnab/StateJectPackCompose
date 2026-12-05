package co.edu.unab.statejetpackcompose.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.edu.unab.statejetpackcompose.R
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme

// Fase 1A: Pantalla 'DadosScreen' con estado local guardado mediante rememberSaveable.
// rememberSaveable permite que el estado sobreviva a cambios de configuración como la rotación de pantalla.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DadosScreen(modifier: Modifier = Modifier) {

    // Estado para guardar el ID de la imagen de la cara actual del dado (inicia en dice_1).
    // Usamos rememberSaveable para preservar la cara al rotar la pantalla.
    var caraActual by rememberSaveable { mutableIntStateOf(R.drawable.dice_1) }

    // Estado para llevar el contador total de lanzamientos realizados.
    var contadorLanzamientos by rememberSaveable { mutableIntStateOf(0) }

    // Contenedor principal con Scaffold y barra superior TopAppBar.
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Fase 1A · Lanzador de Dados") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        // Disposición vertical para centrar la imagen del dado, el contador y el botón de lanzamiento.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Componente de imagen que renderiza la cara del dado según el estado 'caraActual'.
            Image(
                painter = painterResource(id = caraActual),
                contentDescription = "Cara del dado"
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Muestra el número total de lanzamientos realizados.
            Text(
                text = "Lanzamientos: $contadorLanzamientos",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botón 'Lanzar' que genera un número aleatorio entre 1 y 6 y actualiza los estados.
            Button(onClick = {
                val numeroAleatorio = (1..6).random()

                val caras = listOf(
                    R.drawable.dice_1,
                    R.drawable.dice_2,
                    R.drawable.dice_3,
                    R.drawable.dice_4,
                    R.drawable.dice_5,
                    R.drawable.dice_6
                )

                // Actualizamos la cara actual y sumamos 1 al contador de lanzamientos.
                caraActual = caras[numeroAleatorio - 1]
                contadorLanzamientos++
            }) {
                Text(text = "Lanzar")
            }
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
