package co.edu.unab.statejetpackcompose

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import co.edu.unab.statejetpackcompose.ui.theme.StateJetPackComposeTheme
import kotlin.math.ceil

//@Composable
//@Preview
//fun Calculadora() {
//
//    var valor by remember { mutableStateOf("") }
//    var porcentaje by remember { mutableStateOf("") }
//
//    // Scaffold proporciona la estructura visual básica de Material Design (soporta topBar, bottomBar, etc.).
//    Scaffold(
//        modifier = Modifier.fillMaxSize()
//    ) { innerPadding ->
//        // Contenedor principal que organiza la interfaz en forma vertical.
//        // Aplicamos 'innerPadding' para evitar que los elementos queden ocultos por las barras del sistema.
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(innerPadding)
//                .padding(16.dp),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            campoNumerico(
//                value = valor,
//                onValueChange = { valor = it },
//                label = "Valor"
//            )
//            Spacer(
//                Modifier.height(
//                    16.dp
//                )
//            )
//            campoNumerico(
//                value = porcentaje,
//                onValueChange = { porcentaje = it },
//                label = "Porcentaje"
//            )
//
//        }
//    }
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadoraIVA(modifier: Modifier = Modifier, myViewModel: IvaViewModel = viewModel() ) {

    Log.i("my-app", "Creo calculadora IVA")

    var estado = myViewModel.uiState

//    var valorInput: String by rememberSaveable { mutableStateOf("") }
//    var porcentajeInput: String by rememberSaveable { mutableStateOf("") }
//    var redondear by remember { mutableStateOf(false) }

//    var valor = estado.valorInput.toDoubleOrNull() ?: 0.0
//    var porcentaje = porcentajeInput.toDoubleOrNull() ?: 0.0

//    var total =
//        if (redondear) ceil (valor + (valor * porcentaje / 100))
//        else valor + (valor * porcentaje / 100)


    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Etapa 3 · Calculadora IVA") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top,
        ) {
            CampoNumerico(
                value = estado.valorInput,
                onValueChange = {myViewModel.onValorChange(it)},
                label = "Valor del producto",
                prefijo = "$ ",
                isError = estado.valorInput.isBlank(),
            )
            Spacer(modifier = Modifier.height(12.dp))
            CampoNumerico(
                value = estado.porcentajeInput,
                onValueChange = {myViewModel.onPorcentajeChange(it)},
                label = "Porcentaje de IVA",
                prefijo = "% ",
                isError = estado.porcentajeInput.isBlank(),
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "Redondear IVA")
                Switch(
                    checked = estado.redondear,
                    onCheckedChange = {myViewModel.onRedondearChange(it)},
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Card (
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                ) {
                    Text(text = "Valor producto: $ ${estado.total}")
                    Text(text = "IVA: $ ${estado.porcentaje}")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Total a pagar: $ ${estado.total}",
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
fun CampoNumerico(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    prefijo: String,
    modifier: Modifier = Modifier,
    isError: Boolean,
    supportingText: @Composable (() -> Unit) ?= null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        prefix = { Text(text = prefijo) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier.fillMaxWidth(),
        isError = isError,
        supportingText = supportingText
    )
}

// Función de Vista Previa (Preview) para visualizar el diseño en Android Studio.
// Al envolver 'CalculadoraIVA()' dentro de 'StateJetPackComposeTheme', se aplican las paletas de colores y tipografías personalizadas del proyecto.
@Preview(showBackground = true)
@Composable
fun CalculadoraIVAPreview() {
    StateJetPackComposeTheme {
        CalculadoraIVA()
    }
}