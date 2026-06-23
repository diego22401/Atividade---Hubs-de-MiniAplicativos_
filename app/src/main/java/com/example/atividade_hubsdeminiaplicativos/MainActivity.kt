package com.example.miniaplicativosandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

enum class Tela {
    MENU,
    CONTADOR,
    IMC,
    SORTEIO
}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState
                    TelaSorteio { telaAtual = Tela.MENU }
            }
        }
    }
}

@Composable
fun TelaMenu(onNavegar: (Tela) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Hub de Mini Aplicativos",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { onNavegar(Tela.CONTADOR) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Contador")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { onNavegar(Tela.IMC) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculadora de IMC")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { onNavegar(Tela.SORTEIO) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sorteador")
        }
    }
}

@Composable
fun TelaContador(onVoltar: () -> Unit) {

    var contador by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            "Contador",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            contador.toString(),
            fontSize = 50.sp,
            color = Color.Blue
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { contador++ }) {
            Text("Incrementar")
        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}

@Composable
fun TelaIMC(onVoltar: () -> Unit) {

    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            "Calculadora de IMC",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {

            val p = peso.toDoubleOrNull()
            val a = altura.toDoubleOrNull()

            if (p != null && a != null && a > 0) {

                val imc = p / (a * a)

                resultado = String.format("Seu IMC é %.2f", imc)

            } else {

                resultado = "Digite valores válidos"

            }

        }) {

            Text("Calcular")

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            resultado,
            fontSize = 24.sp,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}

@Composable
fun TelaSorteio(onVoltar: () -> Unit) {

    var numero by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            "Sorteador de Número",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            numero.toString(),
            fontSize = 60.sp,
            color = Color(0xFF00897B)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {

            numero = Random.nextInt(1, 101)

        }) {

            Text("Sortear")

        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedButton(onClick = onVoltar) {
            Text("Voltar")
        }
    }
}