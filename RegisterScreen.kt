package com.vacunacion_animal_app.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vacunacion_animal_app.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch


@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    viewModel: UsuarioViewModel
) {
    val scope = rememberCoroutineScope()
    val (nombre, setNombre) = remember { mutableStateOf("") }
    val (contrasena, setContrasena) = remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    fun registrarUsuario() {
        scope.launch {
            val exito = viewModel.registrarUsuario(nombre, contrasena)
            if (exito) {
                mensaje = "Usuario registrado correctamente"
                // Limpia los campos
                setNombre("")
                setContrasena("")
            } else {
                mensaje = "El usuario ya existe"
            }
        }
    }

    Column(
        Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = nombre,
            onValueChange = setNombre,
            label = { Text("Nombre de usuario") }
        )

        TextField(
            value = contrasena,
            onValueChange = setContrasena,
            label = { Text("Contraseña") }
        )

        // Mostrar el mensaje justo arriba del botón Registrar
        if (mensaje.isNotEmpty()) {
            Text(
                text = mensaje,
                color = if (mensaje.contains("correctamente")) androidx.compose.ui.graphics.Color.Green else androidx.compose.ui.graphics.Color.Red,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Button(
            onClick = { registrarUsuario() },
            Modifier.padding(top = 16.dp)
        ) {
            Text("Registrar")
        }

        Button(
            onClick = { onBack() },
            Modifier.padding(top = 8.dp)
        ) {
            Text("Volver")
        }
    }
}