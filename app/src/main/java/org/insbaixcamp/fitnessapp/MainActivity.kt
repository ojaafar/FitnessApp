package org.insbaixcamp.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.fitnessapp.ui.screen.EditProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.ExerciseScreen
import org.insbaixcamp.fitnessapp.ui.screen.ProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

enum class AppTab(val titol: String, val icona: ImageVector) {
    PROFILE("Perfil", Icons.Default.Person),
    WEIGHT("Pes", Icons.Default.MonitorWeight),
    ROUTINE("Rutina", Icons.Default.FitnessCenter)
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FitnessAppTheme {
                FitnessApp()
            }
        }
    }
}

@Composable
fun FitnessApp() {
    var actualTab by remember { mutableStateOf(AppTab.PROFILE) }

    var nom by remember { mutableStateOf("Laia Soler") }
    var email by remember { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixement by remember { mutableStateOf("14/05/1999") }
    var genere by remember { mutableStateOf("Dona") }

    var alçada by remember { mutableIntStateOf(165) }
    var pes by remember { mutableDoubleStateOf(60.0) }
    var pesObjectiu by remember { mutableDoubleStateOf(55.0) }

    var objectius by remember {
        mutableStateOf("Guanyar massa muscular")
    }

    var nivellActivitat by remember {
        mutableStateOf("Moderat")
    }

    var fotoUri by remember { mutableStateOf<String?>(null) }
    var editant by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                AppTab.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = actualTab == tab,
                        onClick = { actualTab = tab },
                        icon = {
                            Icon(
                                imageVector = tab.icona,
                                contentDescription = tab.titol
                            )
                        },
                        label = { Text(tab.titol) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            when (actualTab) {
                AppTab.PROFILE -> {
                    if (editant) {
                        EditProfileScreen(
                            nom = nom,
                            email = email,
                            dataNaixement = dataNaixement,
                            genere = genere,
                            alçada = alçada,
                            pes = pes,
                            pesObjectiu = pesObjectiu,
                            objectiu = objectius,
                            nivellActivitat = nivellActivitat,
                            fotoUri = fotoUri,
                            guardar = { nouNom, nouEmail, novaData, nouGenere,
                                        novaAlçada, nouPes, nouPesObjectiu,
                                        nouObjectiu, nouNivell, novaFoto ->
                                nom = nouNom
                                email = nouEmail
                                dataNaixement = novaData
                                genere = nouGenere
                                alçada = novaAlçada
                                pes = nouPes
                                pesObjectiu = nouPesObjectiu
                                objectius = nouObjectiu
                                nivellActivitat = nouNivell
                                fotoUri = novaFoto
                                editant = false
                            },
                            cancelar = { editant = false }
                        )
                    } else {
                        ProfileScreen(
                            nom = nom,
                            email = email,
                            dataNaixement = dataNaixement,
                            genere = genere,
                            alçada = alçada,
                            pes = pes,
                            pesObjectiu = pesObjectiu,
                            objectius = objectius,
                            nivellActivitat = nivellActivitat,
                            fotoUri = fotoUri,
                            editar = { editant = true }
                        )
                    }
                }

                AppTab.WEIGHT -> {
                    WeightTrackingScreen(
                        pesActual = pes,
                        pesObjectiu = pesObjectiu,
                        alçada = alçada,
                        onPesActualitzat = { nouPes ->
                            pes = nouPes
                        }
                    )
                }

                AppTab.ROUTINE -> {
                    ExerciseScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessPreview() {
    FitnessAppTheme {
        FitnessApp()
    }
}
