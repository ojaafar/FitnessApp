package org.insbaixcamp.fitnessapp

import org.insbaixcamp.fitnessapp.tools.CalcularIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalcularIMCTest {

    @Test
    fun calcularIMC_pesNormal_retorna2449() {
        // ARRANGE: preparamos los datos.
        val pesActual = 75.0
        val alcada = 175

        // ACT: ejecutamos la función real de nuestra aplicación.
        val resultat = CalcularIMC.calcularIMC(pesActual, alcada)

        // ASSERT: comprobamos que devuelve el resultado esperado.
        assertEquals(24.49, resultat, 0.001)
    }

    @Test
    fun calcularIMC_pesNegatiu_retornaZero() {
        // Un peso negativo debe devolver 0.0.
        val resultat = CalcularIMC.calcularIMC(
            pesActual = -1.0,
            alçada = 175
        )

        assertEquals(0.0, resultat, 0.001)
    }

    @Test
    fun calcularIMC_alcadaNegativa_retornaZero() {
        // Una altura negativa debe devolver 0.0.
        val resultat = CalcularIMC.calcularIMC(
            pesActual = 75.0,
            alçada = -1
        )

        assertEquals(0.0, resultat, 0.001)
    }

    @Test
    fun calcularIMC_pesZero_retornaZero() {
        // Comprobamos el caso límite de peso igual a cero.
        val resultat = CalcularIMC.calcularIMC(
            pesActual = 0.0,
            alçada = 175
        )

        assertEquals(0.0, resultat, 0.001)
    }

    @Test
    fun calcularIMC_alcadaZero_retornaZero() {
        // La función debe evitar dividir entre cero.
        val resultat = CalcularIMC.calcularIMC(
            pesActual = 70.0,
            alçada = 0
        )

        assertEquals(0.0, resultat, 0.001)
    }
}