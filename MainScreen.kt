package com.vacunacion_animal_app.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.TextButton
import androidx.compose.ui.layout.ContentScale
import com.vacunacion_animal_app.R
import kotlinx.coroutines.launch
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.NavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    //var selectedOption by remember { mutableStateOf("Inicio") }

    var selectedOption by rememberSaveable { mutableStateOf("Inicio") }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            Column(
                modifier = Modifier
                    .background(color = Color(0xFFE0E0E0))
            ) {
                Box(
                    modifier = Modifier
                        .width(300.dp)
                        .height(200.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.minsal_logo),
                        contentDescription = "Imagen del menú",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .width(290.dp)
                            .height(190.dp)
                            .align(Alignment.Center)
                    )
                }
                Column(
                    modifier = Modifier.width(250.dp)
                ) {
                    // Opciones existentes
                    TextButton(
                        onClick = {
                            selectedOption = "Inicio"
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Inicio")
                    }
                    /*
                    TextButton(
                        onClick = {
                            selectedOption = "Perfil"
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Perfil")
                    }
                    */
                    // Nuevas opciones
                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    TextButton(
                        onClick = {
                            selectedOption = "RegistrarPropietario"
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Registrar Propietario")
                    }
                    TextButton(
                        onClick = {
                            selectedOption = "RegistrarMascota"
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Registrar Mascota")
                    }
                    TextButton(
                        onClick = {
                            selectedOption = "Vacunacion"
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Vacunación")
                    }

                    HorizontalDivider(Modifier.padding(vertical = 8.dp))
                    // Cerrar sesión
                    TextButton(
                        onClick = {
                            scope.launch { drawerState.close() }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cerrar Sesión")
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                }
            }
        }
    ) {
        // Contenido principal
        Column {
            TopAppBar(
                title = { Text("Vacunación Animal") },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            scope.launch { drawerState.open() }
                        }
                    ) {
                        Icon(Icons.Filled.Menu, contentDescription = "Abrir menú")
                    }
                }
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                when (selectedOption) {
                    "Inicio" -> Text("Pantalla de Inicio")
                    "Perfil" -> Text("Pantalla de Perfil")
                    "RegistrarPropietario" -> {
                        // Aquí puedes llamar tu composable personalizado
                        //RegistrarPropietarioScreen()
                        UsuariosExternosScreen(navController = navController)
                    }
                    "RegistrarMascota" -> {
                        // Pantalla para registrar mascota
                        //RegistrarMascotaScreen()
                    }
                    "Vacunacion" -> {
                        // Pantalla para vacunaciones
                        //VacunacionScreen()
                    }
                }
            }
        }
    }
}





