package com.example.imccalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.imccalculator.ui.theme.ImcCalculatorTheme
import kotlin.math.pow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ImcCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ImcCalculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ImcCalculator(modifier: Modifier = Modifier) {

    var peso by remember { mutableStateOf("") }
    var estatura by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }

    var resultado by remember { mutableStateOf("") }
    var clasificacion by remember { mutableStateOf("") }
    var recomendacion by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Text(
            text = "Calculadora de IMC",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = estatura,
            onValueChange = { estatura = it },
            label = { Text("Estatura (cm)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text("Género")

        Column(Modifier.selectableGroup()) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = genero == "Masculino",
                    onClick = { genero = "Masculino" }
                )
                Text("Masculino")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = genero == "Femenino",
                    onClick = { genero = "Femenino" }
                )
                Text("Femenino")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                if (peso.isBlank() || estatura.isBlank() || genero.isBlank()) {
                    resultado = "Complete todos los campos"
                    clasificacion = ""
                    recomendacion = ""
                } else {
                    try {
                        val pesoDouble = peso.toDouble()
                        val estaturaMetros = estatura.toDouble() / 100

                        val imc = pesoDouble / estaturaMetros.pow(2)

                        resultado = String.format("%.2f", imc)

                        clasificacion = when {
                            imc < 18.5 -> "Bajo peso"
                            imc < 24.9 -> "Peso normal"
                            imc < 29.9 -> "Sobrepeso"
                            else -> "Obesidad"
                        }

                        recomendacion = when (clasificacion) {
                            "Bajo peso" ->
                                "Se recomienda aumentar la ingesta calórica con supervisión profesional."
                            "Peso normal" ->
                                "Mantenga una alimentación equilibrada y actividad física regular."
                            "Sobrepeso" ->
                                "Se recomienda mejorar hábitos alimenticios y aumentar actividad física."
                            else ->
                                "Se recomienda consultar un profesional de salud para un plan personalizado."
                        }

                    } catch (e: Exception) {
                        resultado = "Datos inválidos"
                        clasificacion = ""
                        recomendacion = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular IMC")
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (resultado.isNotBlank()) {

            Text("IMC: $resultado", style = MaterialTheme.typography.titleMedium)

            if (clasificacion.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Clasificación: $clasificacion")
            }

            if (recomendacion.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Recomendación:")
                Text(recomendacion)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ImcPreview() {
    ImcCalculatorTheme {
        ImcCalculator()
    }
}