
package com.example.baism_cw_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.baism_cw_2.ui.theme.BAISMCW2Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BAISMCW2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    CalculatorScreen()
                }
            }
        }
    }
}

@Composable
fun CalculatorScreen() {
    var first by remember { mutableStateOf("") }
    var second by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("—") }

    fun calculate(operation: String) {
        val a = first.replace(',', '.').toDoubleOrNull()
        val b = second.replace(',', '.').toDoubleOrNull()

        if (a == null || b == null ||
            !a.isFinite() || !b.isFinite()
        ) {
            result = "Wprowadź poprawne liczby"
            return
        }

        try {
            val value = when (operation) {
                "+" -> Calculator.add(a, b)
                "-" -> Calculator.subtract(a, b)
                "*" -> Calculator.multiply(a, b)
                "/" -> Calculator.divide(a, b)
                else -> error("Nieznana operacja")
            }

            result = if (value.isFinite()) {
                value.toString()
            } else {
                "Wynik poza zakresem"
            }
        } catch (e: IllegalArgumentException) {
            result = e.message ?: "Błąd obliczeń"
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Kalkulator",
            style = MaterialTheme.typography.headlineLarge
        )

        Text("BAISM – Ćwiczenie 2")

        Spacer(Modifier.height(32.dp))

        OutlinedTextField(
            value = first,
            onValueChange = { first = it },
            label = { Text("Pierwsza liczba") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = second,
            onValueChange = { second = it },
            label = { Text("Druga liczba") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("+", "-", "*", "/").forEach { operation ->
                Button(
                    onClick = { calculate(operation) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(operation)
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Wynik")
                Text(
                    text = result,
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        OutlinedButton(
            onClick = {
                first = ""
                second = ""
                result = "—"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Wyczyść")
        }
    }
}
