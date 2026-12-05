package co.edu.unab.statejetpackcompose

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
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




@Composable
@Preview
fun MainScreen(modifier: Modifier = Modifier) {

    var contador1 = 0
    var contador2 by remember { mutableStateOf(0) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Componente de texto estático que muestra la etiqueta requerida "Contador=1".
        Text(text = "Contador = $contador2")

        // Botón de la interfaz. Su evento onClick está vacío porque por ahora no manejaremos estado.
        Button(onClick = {
            contador2++
            Log.i("info", "Di click")
        }) {
            // Texto que se muestra dentro del botón.
            Text(text = "Incrementar")
        }
    }
}
