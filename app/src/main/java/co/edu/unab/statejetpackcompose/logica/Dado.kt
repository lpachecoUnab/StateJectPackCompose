package co.edu.unab.statejetpackcompose.logica

import co.edu.unab.statejetpackcompose.R

// Función de lógica pura que genera un número aleatorio entre 1 y 6 (ambos inclusive).
// Al estar aislada fuera de la UI, se facilita su mantenimiento y la creación de pruebas unitarias.
fun lanzarDado(): Int {
    return (1..6).random()
}

// Función de lógica pura que mapea el resultado numérico del dado (1 a 6) con su respectivo recurso de imagen vectorial.
fun imagenDelDado(numero: Int): Int {
    return when (numero) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        6 -> R.drawable.dice_6
        else -> R.drawable.dice_1 // Valor de respaldo seguro
    }
}
