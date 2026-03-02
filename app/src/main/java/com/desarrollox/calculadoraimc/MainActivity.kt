package com.desarrollox.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.desarrollox.calculadoraimc.ui.theme.CalculadoraIMCTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {
                ImcScreen()
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImcScreen() {
    var nombre   by remember { mutableStateOf("") }
    var peso     by remember { mutableStateOf("") }
    var estatura by remember { mutableStateOf("") }

    var resultadoImc   by remember { mutableStateOf<Float?>(null) }
    var nombreMostrado by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Calculadora IMC") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            BotonCalcularImc {
                // ✅ El cálculo ocurre AQUÍ, cuando el usuario presiona
                val imc = validarDatos(peso, estatura)
                if (imc == null) {
                    scope.launch {
                        snackbarHostState.showSnackbar("Peso y estatura deben ser números válidos y mayores a 0")
                    }
                } else {
                    resultadoImc   = imc
                    nombreMostrado = nombre
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .fillMaxSize()
        ) {
            // 2. Formulario
            FormularioImc(
                nombre   = nombre,
                peso     = peso,
                estatura = estatura,
                onNombreChange   = { nombre   = it },
                onPesoChange     = { peso     = it },
                onEstaturaChange = { estatura = it }
            )

            Spacer(modifier = Modifier.padding(16.dp))

            if (resultadoImc != null) {
                ResultadoImc(
                    nombre   = nombreMostrado,
                    estatura = estatura,
                    peso     = peso,
                    imc      = resultadoImc!!
                )
            }
        }
    }
}

@Composable
fun FormularioImc(
    nombre:   String,
    peso:     String,
    estatura: String,
    onNombreChange:   (String) -> Unit,
    onPesoChange:     (String) -> Unit,
    onEstaturaChange: (String) -> Unit
) {
    OutlinedTextField(
        value          = nombre,
        onValueChange  = onNombreChange,
        label          = { Text("Ingrese su nombre") },
        modifier       = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.padding(8.dp))

    OutlinedTextField(
        value         = peso,
        onValueChange = onPesoChange,
        label         = { Text("Ingrese su peso (Kg)") },
        modifier      = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.padding(8.dp))

    OutlinedTextField(
        value         = estatura,
        onValueChange = onEstaturaChange,
        label         = { Text("Ingrese su estatura (m)") },
        modifier      = Modifier.fillMaxWidth()
    )
}

@Composable
fun ResultadoImc(
    nombre:   String,
    estatura: String,
    peso:     String,
    imc:      Float
) {
    val categoria = determinarCategoria(imc)

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text       = "Resultados",
            fontSize   = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.padding(4.dp))
        Text(text = "Nombre: $nombre")
        Text(text = "Peso: $peso kg")
        Text(text = "Estatura: $estatura m")
        Text(
            text       = "IMC: ${"%.2f".format(imc)}",
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text       = "Categoría: $categoria",
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun BotonCalcularImc(onCalcular: () -> Unit) {
    FloatingActionButton(
        onClick        = onCalcular,
        containerColor = Color.Black,
        contentColor   = Color.White
    ) {
        Icon(
            imageVector        = Icons.Default.Check,
            contentDescription = "Calcular IMC"
        )
    }
}

fun validarDatos(peso: String, estatura: String): Float? {
    val p = peso.toFloatOrNull()
    val e = estatura.toFloatOrNull()
    return when {
        p == null || e == null -> null
        p <= 0f || e <= 0f     -> null
        else                   -> p / (e * e)
    }
}

fun determinarCategoria(imc: Float): String {
    return when {
        imc < 18.5f  -> "Bajo peso"
        imc < 25.0f  -> "Normal"
        imc < 30.0f  -> "Sobrepeso"
        else         -> "Obesidad"
    }
}