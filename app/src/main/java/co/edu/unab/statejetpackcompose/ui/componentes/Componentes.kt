package co.edu.unab.statejetpackcompose.ui.componentes

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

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

// Componente visual para mostrar la tabla comparativa de los 4 tipos de almacenamiento de estado (Fase 1D).
@Composable
fun ComparativaEstadosCard(
    local: Int,
    remember: Int,
    saveable: Int,
    viewModel: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Comparativa de Estados (Fase 1D):",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "1. Variable local: $local (se reinicia al recomponer)")
            Text(text = "2. remember: $remember (se reinicia al rotar)")
            Text(text = "3. rememberSaveable: $saveable (sobrevive a rotación)")
            Text(text = "4. ViewModel: $viewModel (sobrevive a rotación)")
        }
    }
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
