package org.insbaixcamp.fitnessapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import org.insbaixcamp.fitnessapp.R
import org.insbaixcamp.fitnessapp.model.Exercise

@Composable
fun ExerciseItem(exercise: Exercise) {
    // Compose observa los cambios de configuración del idioma.
    val locale = LocalConfiguration.current.locales[0]

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Row {
            AsyncImage(
                model = exercise.gifUrl,
                placeholder = painterResource(
                    R.drawable.ic_launcher_foreground
                ),
                contentDescription = exercise.name,
                error = painterResource(
                    R.drawable.ic_launcher_foreground
                ),
                modifier = Modifier
                    .width(70.dp)
                    .height(70.dp)
            )

            Column(
                modifier = Modifier.padding(horizontal = 8.dp)
            ) {
                Text(
                    text = exercise.name.replaceFirstChar {
                        if (it.isLowerCase()) {
                            it.titlecase(locale)
                        } else {
                            it.toString()
                        }
                    },
                    fontSize = 16.sp,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = exercise.bodyParts.joinToString(),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ExerciseItemPreview() {
    val exercise = Exercise(
        exerciseId = "1",
        name = "Pull-ups",
        gifUrl = "",
        bodyParts = listOf("back"),
        equipments = listOf("body weight"),
        targetMuscles = listOf("lats"),
        instructions = listOf(
            "Agafa la barra amb les dues mans.",
            "Puja el cos fins que la barbeta superi la barra.",
            "Baixa lentament fins a la posició inicial."
        )
    )

    ExerciseItem(exercise)
}