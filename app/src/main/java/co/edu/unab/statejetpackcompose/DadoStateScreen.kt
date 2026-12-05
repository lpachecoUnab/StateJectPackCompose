package co.edu.unab.statejetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme

// Pantalla composable para simular el lanzamiento de un dado con estado local.
// Se incluye @OptIn para permitir el uso de TopAppBar de Material 3 (API experimental).
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DadoStateScreen() {

    // Estado observable que almacena el ID del recurso de la imagen actual del dado.
    // Usamos 'remember' para preservar el valor durante las recomposiciones y 'mutableStateOf'
    // para notificar a Jetpack Compose que redibuje la UI cuando su valor cambie.
    var caraActual by remember { mutableStateOf(R.drawable.dice_1) }

    // Scaffold proporciona la estructura visual básica de la pantalla acorde a las guías de Material Design 3.
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            // Barra de título superior (TopAppBar) con colores del tema.
            TopAppBar(
                title = { Text(text = "Juego de Dados") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        // Column organiza sus componentes de forma vertical en el centro de la pantalla.
        // Se aplica 'innerPadding' para evitar solapamientos con la barra superior de Scaffold.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Muestra la imagen según la variable de estado 'caraActual'.
            // Al cambiar el valor de 'caraActual', la Image se vuelve a renderizar con la nueva cara.
            Image(
                painter = painterResource(id = caraActual),
                contentDescription = "Cara del dado"
            )

            // Botón para simular el lanzamiento del dado al hacer clic.
            Button(onClick = {
                // Genera un número entero aleatorio entre 1 y 6 (incluidos).
                val numero = (1..6).random()

                // Lista que contiene las imágenes de las 6 caras del dado.
                val caras = listOf(
                    R.drawable.dice_1,
                    R.drawable.dice_2,
                    R.drawable.dice_3,
                    R.drawable.dice_4,
                    R.drawable.dice_5,
                    R.drawable.dice_6
                )

                // Cambia el estado 'caraActual' obteniendo la imagen correspondiente de la lista.
                // Se resta 1 al número aleatorio porque los índices de la lista van de 0 a 5.
                caraActual = caras[numero - 1]
            }) {
                // Texto que se muestra dentro del botón.
                Text(text = "Lanzar dado")
            }
        }
    }
}

// Vista previa envuelta en el tema de la aplicación para visualización correcta en el editor.
@Preview(showBackground = true)
@Composable
fun DadoStateScreenPreview() {
    StateJetPackComposeTheme {
        DadoStateScreen()
    }
}
