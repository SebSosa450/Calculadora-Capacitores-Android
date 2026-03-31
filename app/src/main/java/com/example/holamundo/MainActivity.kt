package com.example.holamundo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.holamundo.ui.theme.HolaMundoTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolaMundoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Sebas",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var cap1 by remember { mutableStateOf("") }
    var cap2 by remember { mutableStateOf("") }
    var cap3 by remember { mutableStateOf("") }
    var textoResultado by remember { mutableStateOf("") }

    //Variable para recordar qué modo estamos usando. Empieza en verdadero (Paralelo).
    var esParalelo by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Calculadora de Capacitores")
        Spacer(modifier = Modifier.height(16.dp))

        //Botón que cambia el modo al hacerle clic
        Button(onClick = { esParalelo = !esParalelo }) {
            Text(text = if (esParalelo) "Modo: PARALELO (Tocar para cambiar)" else "Modo: SERIE (Tocar para cambiar)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = cap1,
            onValueChange = { cap1 = it },
            label = { Text("Capacitor 1") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = cap2,
            onValueChange = { cap2 = it },
            label = { Text("Capacitor 2") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = cap3,
            onValueChange = { cap3 = it },
            label = { Text("Capacitor 3") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val c1Num = cap1.trim().toIntOrNull() ?: 0
            val c2Num = cap2.trim().toIntOrNull() ?: 0
            val c3Num = cap3.trim().toIntOrNull() ?: 0

            //Decidimos qué función llamar basados en el modo seleccionado
            if (esParalelo) {
                textoResultado = calcularCapacitanciaParalelo(c1Num, c2Num, c3Num)
            } else {
                textoResultado = calcularCapacitanciaSerie(c1Num, c2Num, c3Num)
            }
        }) {
            Text(text = "Calcular")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = textoResultado)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HolaMundoTheme {
        Greeting("Android")
    }
}

fun calcularCapacitanciaParalelo(c1: Int, c2: Int, c3: Int): String {
    val total = c1 + c2 + c3
    return "Capacitancia en paralelo: $total microfaradios"
}

fun calcularCapacitanciaSerie(c1: Int, c2: Int, c3: Int): String {
    // Protección contra división por cero
    if (c1 == 0 || c2 == 0 || c3 == 0) {
        return "Error: Para el cálculo en serie, ningún capacitor puede ser 0 o estar vacío."
    }

    // Aplicamos la fórmula con decimales (1.0) para mayor precisión
    val total = 1.0 / (1.0 / c1 + 1.0 / c2 + 1.0 / c3)

    // Recortamos el resultado a 2 decimales
    val totalFormateado = String.format("%.2f", total)

    return "Capacitancia en serie: $totalFormateado microfaradios"
}