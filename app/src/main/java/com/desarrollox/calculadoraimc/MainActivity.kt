package com.desarrollox.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.desarrollox.calculadoraimc.ui.theme.CalculadoraIMCTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {
                calculadoraIMC()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun calculadoraIMC() {
    var nombre by remember { mutableStateOf("") }
    var peso by remember {mutableStateOf("")}
    var estatura by remember {mutableStateOf("")}

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {Text("CalculadoraIMC")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(70.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = {nombre = it},
                label = {Text("Ingrese su nombre")}
            )

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = peso,
                onValueChange = {peso = it},
                label = {Text("Ingrese un peso (Kg)")}
            )

            Spacer(modifier = Modifier.padding(10.dp))

            OutlinedTextField(
                value = estatura,
                onValueChange = {estatura = it},
                label = {Text("Ingrese una estatura (m)")}
            )
        }
    }
}
