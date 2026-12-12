package org.insbaixcamp.fitnessapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.espresso.Espresso.closeSoftKeyboard
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.fitnessapp.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Locale

@RunWith(AndroidJUnit4::class)
class WeightTrackingIntegrationTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun afegirPes_actualitzaPesIMCIHistorial() {

        // ARRANGE: preparamos la pantalla con datos conocidos.
        composeRule.setContent {

            // En tu app, este estado pertenece a FitnessApp.
            // Aquí reproducimos esa conexión para probar la pantalla.
            var pesActual by remember {
                mutableStateOf(60.0)
            }

            FitnessAppTheme {
                WeightTrackingScreen(
                    pesActual = pesActual,
                    pesObjectiu = 58.0,
                    alçada = 170,
                    onPesActualitzat = { nouPes ->
                        pesActual = nouPes
                    }
                )
            }
        }

        // Usamos el formato del dispositivo:
        // algunos muestran 62.5 y otros 62,5.
        val pesInicialEsperat = String.format(
            Locale.getDefault(),
            "%.1f kg",
            60.0
        )

        val pesNouEsperat = String.format(
            Locale.getDefault(),
            "%.1f kg",
            62.5
        )

        // Para 62.5 kg y 170 cm, el IMC calculado es 21.63.
        // Tu pantalla lo muestra con un decimal: 21.6.
        val imcEsperat = String.format(
            Locale.getDefault(),
            "%.1f",
            21.6
        )

        // Comprobamos el estado inicial.
        composeRule
            .onNodeWithTag("current_weight")
            .assertIsDisplayed()
            .assertTextEquals(pesInicialEsperat)

        // Tu pantalla comienza con tres registros de ejemplo.
        composeRule
            .onAllNodesWithTag("weight_history_item")
            .assertCountEquals(3)

        // ACT: escribimos un peso nuevo.
        composeRule
            .onNodeWithTag("weight_input")
            .performScrollTo()
            .performTextReplacement("62.5")

        // Cerramos el teclado para que no tape otros elementos.
        closeSoftKeyboard()

        // Pulsamos el botón real de la pantalla.
        composeRule
            .onNodeWithTag("add_weight")
            .performScrollTo()
            .performClick()

        // ASSERT 1: se ha actualizado el peso actual.
        composeRule
            .onNodeWithTag("current_weight")
            .performScrollTo()
            .assertIsDisplayed()
            .assertTextEquals(pesNouEsperat)

        // ASSERT 2: se ha recalculado el IMC.
        composeRule
            .onNodeWithTag("bmi_value")
            .performScrollTo()
            .assertIsDisplayed()
            .assertTextEquals(imcEsperat)

        // ASSERT 3: ahora hay cuatro registros.
        composeRule
            .onAllNodesWithTag("weight_history_item")
            .assertCountEquals(4)

        // ASSERT 4: el primer registro contiene el nuevo peso.
        // Tu pantalla añade los nuevos registros al principio.
        composeRule
            .onAllNodesWithTag("weight_history_item")[0]
            .performScrollTo()
            .assertIsDisplayed()
            .assertTextEquals(pesNouEsperat)
    }
}