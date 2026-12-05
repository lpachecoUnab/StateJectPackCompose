package co.edu.unab.statejetpackcompose.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource

// Componente Composable sin estado (Stateless) para renderizar la imagen del dado.
// Recibe el recurso de imagen 'imagenResId' por parámetro (State Hoisting).
@Composable
fun ImagenDado(
    imagenResId: Int,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = imagenResId),
        contentDescription = "Cara del dado",
        modifier = modifier
    )
}

// Componente Composable sin estado (Stateless) para mostrar el número total de lanzamientos.
@Composable
fun ContadorLanzamientos(
    contador: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = "Lanzamientos: $contador",
        style = MaterialTheme.typography.titleMedium,
        modifier = modifier
    )
}

// Componente Composable sin estado (Stateless) para el botón de acción.
// Recibe el evento 'onLanzar' desde el componente padre.
@Composable
fun BotonLanzar(
    onLanzar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onLanzar,
        modifier = modifier
    ) {
        Text(text = "Lanzar")
    }
}
