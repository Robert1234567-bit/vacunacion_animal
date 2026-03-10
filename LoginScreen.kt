package com.vacunacion_animal_app.views

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.navigation.NavController
import com.vacunacion_animal_app.R
import com.vacunacion_animal_app.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch

@Composable
fun PantallaDeLogin(
    viewModel: UsuarioViewModel,
    onLoginExitoso: () -> Unit = {},
    //onRegisterClicked: () -> Unit,
    navController: NavController // Agrega el navController si lo vas a usar
) {
    val logoPainter = painterResource(id = R.drawable.minsal_logo)
    LoginScreenWithLogo(
        viewModel = viewModel,
        onLoginSuccess = onLoginExitoso,
        logoPainter = logoPainter,
        onRegisterClicked = { navController.navigate("register") }
    )
}

@Composable
fun LoginScreenWithLogo(
    viewModel: UsuarioViewModel,
    onLoginSuccess: () -> Unit,
    logoPainter: Painter,
    onRegisterClicked: () -> Unit // Añadimos este parámetro
) {
    // Contenedor principal
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logo arriba
        Image(
            painter = logoPainter,
            contentDescription = "Logo",
            modifier = Modifier
                .size(150.dp)
                .padding(bottom = 24.dp)
        )

        // Contenido del login
        LoginContent(viewModel, onLoginSuccess, onRegisterClicked)
    }
}


@Composable
fun LoginContent(
    viewModel: UsuarioViewModel,
    onLoginSuccess: () -> Unit,
    onRegisterClicked: () -> Unit
) {
    val loginState by viewModel.loginEstado.collectAsState()
    val scope = rememberCoroutineScope()
    val (nombre, setNombre) = remember { mutableStateOf("") }
    val (contrasena, setContrasena) = remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    LaunchedEffect(loginState) {
        if (loginState == true) {
            onLoginSuccess()
        } else if (loginState == false) {
            mensaje = "Usuario o contraseña incorrecta"
        }
    }

    // Layout con los campos y botones
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Campos de texto
        TextField(
            value = nombre,
            onValueChange = setNombre,
            label = { Text("Nombre de usuario") }
        )
        TextField(
            value = contrasena,
            onValueChange = setContrasena,
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation()
        )

        // Row con los botones
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
        ) {
            // Botón iniciar sesion
            Button(
                onClick = {
                    scope.launch {
                        viewModel.verificarLogin(nombre, contrasena)
                    }
                },
                modifier = Modifier.width(120.dp)
            ) {
                Text(
                    "Iniciar Sesión",
                    fontSize = 12.sp
                )
            }

            // Botón registrarse
            Button(
                //onClick = {
                    //scope.launch {
                        //viewModel.registrarUsuario(nombre, contrasena)
                    //}
                //},
                onClick = onRegisterClicked,
                modifier = Modifier.width(120.dp)
            ) {
                Text(
                    "Registrarse",
                    fontSize = 12.sp
                )
            }
        }

        // Mensaje de error
        if (mensaje.isNotEmpty()) {
            Text(mensaje, color = Color.Red)
        }
    }
}
