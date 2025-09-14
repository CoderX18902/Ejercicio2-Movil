package com.example.ejercicio1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ejercicio2.ui.theme.Ejercicio2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContadorConBloqueo(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ContadorConBloqueo(modifier: Modifier = Modifier) {
    var ephemeral by remember { mutableStateOf(0) }
    var persistent by rememberSaveable { mutableStateOf(0) }
    var bloqueado by remember { mutableStateOf(true) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Comparando estados", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))


        Button(
            onClick = { if (!bloqueado) ephemeral++ },
            enabled = !bloqueado
        ) {
            Text("Ephemeral (remember): $ephemeral")
        }

        Spacer(Modifier.height(8.dp))


        Button(
            onClick = { if (!bloqueado) persistent++ },
            enabled = !bloqueado
        ) {
            Text("Persistente (rememberSaveable): $persistent")
        }

        Spacer(Modifier.height(16.dp))

        if (bloqueado) {
            Text(
                text = "Contador bloqueado",
                color = Color.Red,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(Modifier.height(16.dp))


        Button(
            onClick = { bloqueado = !bloqueado },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (bloqueado) Color(0xFF6200EE) else Color.Green
            )
        ) {
            Text(if (bloqueado) "Desbloquear" else "Bloquear")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ContadorConBloqueoPreview() {
    Ejercicio2Theme {
        ContadorConBloqueo()
    }
}
