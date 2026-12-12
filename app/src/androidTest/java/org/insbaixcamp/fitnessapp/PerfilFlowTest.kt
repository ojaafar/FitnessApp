package org.insbaixcamp.fitnessapp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.espresso.Espresso.closeSoftKeyboard
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.util.Locale

@RunWith(AndroidJUnit4::class)
class PerfilFlowTest {

    // Iniciamos la actividad real de nuestra aplicación.
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun mostraLaiaEnObrir() {
        // Comprobamos los datos iniciales del perfil.
        composeRule
            .onNodeWithText("Laia Soler")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("laia.soler@exemple.com")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("Editar")
            .assertIsDisplayed()
    }

    @Test
    fun guardarActualitzaICancelarConservaElPerfil() {
        // Abrimos el formulario.
        composeRule
            .onNodeWithText("Editar")
            .performClick()

        // Modificamos nombre y peso.
        composeRule
            .onNodeWithText("Nom complet")
            .performScrollTo()
            .performTextReplacement("Laia Actualitzada")

        composeRule
            .onNodeWithText("Pes actual (kg)")
            .performScrollTo()
            .performTextReplacement("62,5")

        closeSoftKeyboard()

        // Cambiamos el objetivo.
        composeRule
            .onNodeWithText("Guanyar massa muscular")
            .performScrollTo()
            .performClick()

        composeRule
            .onNodeWithText("Millorar la salut")
            .performClick()

        // Guardamos los cambios.
        composeRule
            .onNodeWithText("Guardar canvis")
            .performScrollTo()
            .performClick()

        val pesEsperat = String.format(
            Locale.getDefault(),
            "%.1f kg",
            62.5
        )

        // Verificamos los tres datos en el perfil.
        composeRule
            .onNodeWithText("Laia Actualitzada")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText(pesEsperat)
            .performScrollTo()
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("Millorar la salut")
            .performScrollTo()
            .assertIsDisplayed()

        // Volvemos a editar el perfil ya guardado.
        composeRule
            .onNodeWithText("Editar")
            .performScrollTo()
            .performClick()

        composeRule
            .onNodeWithText("Nom complet")
            .performScrollTo()
            .performTextReplacement("NO GUARDAR")

        composeRule
            .onNodeWithText("Pes actual (kg)")
            .performScrollTo()
            .performTextReplacement("99")

        closeSoftKeyboard()

        composeRule
            .onNodeWithText("Millorar la salut")
            .performScrollTo()
            .performClick()

        composeRule
            .onNodeWithText("Mantenir el pes")
            .performClick()

        // Cancelamos esta segunda edición.
        composeRule
            .onNodeWithText("Cancel·lar")
            .performScrollTo()
            .performClick()

        // Deben mantenerse los datos del primer guardado.
        composeRule
            .onNodeWithText("Laia Actualitzada")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText(pesEsperat)
            .performScrollTo()
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("Millorar la salut")
            .performScrollTo()
            .assertIsDisplayed()

        composeRule
            .onNodeWithText("NO GUARDAR")
            .assertDoesNotExist()
    }

    @Test
    fun pesBuit_mostraErrorIConservaElPerfil() {
        composeRule
            .onNodeWithText("Editar")
            .performClick()

        // Borramos el peso.
        composeRule
            .onNodeWithText("Pes actual (kg)")
            .performScrollTo()
            .performTextReplacement("")

        closeSoftKeyboard()

        composeRule
            .onNodeWithText("Guardar canvis")
            .performScrollTo()
            .performClick()

        // Comprobamos el mensaje real de tu aplicación.
        composeRule
            .onNodeWithText("Introdueix un pes vàlid.")
            .performScrollTo()
            .assertIsDisplayed()

        // El formulario debe seguir existiendo.
        composeRule
            .onNodeWithText("Guardar canvis")
            .assertExists()

        // Cancelamos para comprobar que no se guardó el peso vacío.
        composeRule
            .onNodeWithText("Cancel·lar")
            .performScrollTo()
            .performClick()

        val pesInicial = String.format(
            Locale.getDefault(),
            "%.1f kg",
            60.0
        )

        composeRule
            .onNodeWithText("Laia Soler")
            .assertIsDisplayed()

        composeRule
            .onNodeWithText(pesInicial)
            .performScrollTo()
            .assertIsDisplayed()
    }
}