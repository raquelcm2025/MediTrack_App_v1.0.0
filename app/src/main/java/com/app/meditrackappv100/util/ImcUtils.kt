package com.app.meditrackappv100.util

object ImcUtils {
    fun calcularImc(pesoKg: Double, alturaM: Double): Double =
        if (alturaM > 0) pesoKg / (alturaM * alturaM) else 0.0

    fun clasificar(imc: Double): String = when {
        imc < 18.5 -> "Bajo peso"
        imc < 25.0 -> "Peso normal"
        imc < 30.0 -> "Sobrepeso"
        else -> "Obesidad"
    }
}
