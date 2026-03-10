package com.vacunacion_animal_app.views

import android.content.res.Configuration
import com.vacunacion_animal_app.data.UsuariosExternos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
//import kotlinx.coroutines.launch
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.vacunacion_animal_app.data.AppDataBase
import com.vacunacion_animal_app.data.Departamento
import com.vacunacion_animal_app.repository.DepartamentoRepository
import com.vacunacion_animal_app.viewmodel.DepartamentoViewModel
import com.vacunacion_animal_app.viewmodel.DepartamentoViewModelFactory
import com.vacunacion_animal_app.data.Municipio
import com.vacunacion_animal_app.repository.MunicipioRepository
import com.vacunacion_animal_app.viewmodel.MunicipioViewModel
import com.vacunacion_animal_app.viewmodel.MunicipioViewModelFactory

import com.vacunacion_animal_app.data.Distrito
import com.vacunacion_animal_app.repository.DistritoRepository
import com.vacunacion_animal_app.viewmodel.DistritoViewModel
import com.vacunacion_animal_app.viewmodel.DistritoViewModelFactory

import com.vacunacion_animal_app.repository.UsuariosExternosRepository
import com.vacunacion_animal_app.viewmodel.UsuariosExternosViewModel
import com.vacunacion_animal_app.viewmodel.UsuariosExternosViewModelFactory
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import java.util.Date
//import kotlin.toString


@Composable
fun UsuariosExternosScreen(
    //viewModel: UsuariosExternosViewModel = viewModel()
    navController: NavController
) {
    // Obtener el contexto y la base de datos, y crear el ViewModel
    val context = LocalContext.current

    // ViewModel de usuariosExternos
    val dao = AppDataBase.getDatabase(context).usuariosExternosDao()
    val repository = UsuariosExternosRepository(dao)
    val factory = UsuariosExternosViewModelFactory(repository)
    val viewModel: UsuariosExternosViewModel = viewModel(factory = factory)

    // Variables para cargar departamentos
    val daoDepartamentos = AppDataBase.getDatabase(context).departamentoDao()
    val repoDepartamentos = DepartamentoRepository(daoDepartamentos)
    val factoryDepartamentos = DepartamentoViewModelFactory(repoDepartamentos)
    val viewModelDepartamentos: DepartamentoViewModel = viewModel(factory = factoryDepartamentos)
    // Ahora puedes usar ambos ViewModels en tu UI
    val departamentos by viewModelDepartamentos.departamentos.collectAsState()

    // Variables para cargar de municipios
    val daoMunicipios = AppDataBase.getDatabase(context).municipioDao()
    val repoMunicipios = MunicipioRepository(daoMunicipios)
    val factoryMunicipios = MunicipioViewModelFactory(repoMunicipios)
    val viewModelMunicipios: MunicipioViewModel = viewModel(factory = factoryMunicipios)
    val municipios by viewModelMunicipios.municipios.collectAsState()

    // Variables para cargar de municipios
    val daoDistritos = AppDataBase.getDatabase(context).distritoDao()
    val repoDistritos = DistritoRepository(daoDistritos)
    val factoryDistritos = DistritoViewModelFactory(repoDistritos)
    val viewModelDistritos: DistritoViewModel = viewModel(factory = factoryDistritos)
    val distritos by viewModelDistritos.distritos.collectAsState()


    // Show/Hide dialog
    var mostrarDialogo by rememberSaveable { mutableStateOf(false) }

    // Estados para todos los campos
    var tipoVinculo by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellido by remember { mutableStateOf("") }
    var tipoDocumento by remember { mutableStateOf("") }
    var numeroDocumento by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var correoElectronico by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Variables para mantener los IDs seleccionados
    var departamentoId by remember { mutableStateOf<Long?>(null) }
    var municipioId by remember { mutableStateOf<Long?>(null) }
    var distritoId  by remember { mutableStateOf<Long?>(null) }
    var estado by remember { mutableStateOf("1") }

    val usuarios by viewModel.usuarios.collectAsState(initial = emptyList())


    // Filtrar
    var buscarPor by remember { mutableStateOf("") }
    val usuariosFiltrados = usuarios.filter {
        it.nombre.contains(buscarPor, ignoreCase = true) ||
                it.apellido.contains(buscarPor, ignoreCase = true) ||
                it.correoElectronico.contains(buscarPor, ignoreCase = true)
    }

    val configuration = LocalConfiguration.current

    val orientation = configuration.orientation
    //val screenWidthDp = configuration.screenWidthDp

    val fontSize = remember(orientation) {
        if (orientation == Configuration.ORIENTATION_LANDSCAPE) {
            13.sp
        } else {
            12.sp
        }
    }
    /*
    val fontSize = remember(screenWidthDp) {
        when {
            screenWidthDp < 360 -> 8.sp
            screenWidthDp < 480 -> 8.sp
            else -> 12.sp
        }
    }

     */

////////tabla

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        // Barra de búsqueda y botón registrar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = buscarPor,
                onValueChange = { buscarPor = it },
                label = { Text("Buscar") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                // limpiar inputs antes de abrir
                tipoVinculo = ""
                nombre = ""
                apellido = ""
                tipoDocumento = ""
                numeroDocumento = ""
                direccion = ""
                telefono = ""
                correoElectronico = ""
                password = ""
                departamentoId = null
                municipioId = null
                distritoId = null
                estado = "1"
                mostrarDialogo = true
            }) {
                Text("Registrar")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            // Cabecera
            HorizontalDivider(color = Color.Black)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray) // Fondo gris para el header
                    //.padding(8.dp)
                    .height(IntrinsicSize.Min),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) {
                    Text("Nombre",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(2.5f), contentAlignment = Alignment.Center) {
                    Text("Correo",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Gray)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(1.5f), contentAlignment = Alignment.Center) {
                    Text("Teléfono",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) {
                    Text("Departamento",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) {
                    Text("Municipio",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) {
                    Text("Distrito",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) {
                    Text("Acciones",
                        fontSize = fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black)
                }
                Spacer(modifier = Modifier.width(2.dp))
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                        .background(Color.Black)
                )
            }

            HorizontalDivider(color = Color.Black)

            // Lista de usuarios
            LazyColumn {
                items(usuariosFiltrados) { usuario ->
                    // fila de cada usuario
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)

                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "${usuario.nombre} ${usuario.apellido}",
                            fontSize = fontSize,
                            modifier = Modifier.weight(2f),
                            maxLines = if (orientation == Configuration.ORIENTATION_PORTRAIT) 2 else Int.MAX_VALUE,
                            overflow = if (orientation == Configuration.ORIENTATION_PORTRAIT) TextOverflow.Ellipsis else TextOverflow.Clip
                        )

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = usuario.correoElectronico,
                            fontSize = fontSize,
                            modifier = Modifier.weight(2.5f),
                            maxLines = if (orientation == Configuration.ORIENTATION_PORTRAIT) 1 else Int.MAX_VALUE,
                            overflow = if (orientation == Configuration.ORIENTATION_PORTRAIT) TextOverflow.Ellipsis else TextOverflow.Visible
                        )

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = usuario.telefono, fontSize = fontSize ,modifier = Modifier.weight(1.5f)
                        )
                        val departamentoNombre = departamentos.find { it.id == usuario.departamentoId }?.nomb_depar ?: "-"

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = departamentoNombre,
                            fontSize = fontSize ,
                            modifier = Modifier
                                .weight(2f)

                        )
                        val municipioNombre = municipios.find { it.id == usuario.municipioId }?.nomb_munic ?: "-"

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = municipioNombre,
                            fontSize = fontSize,
                            //maxLines = 1,
                            //overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(2f)
                        )
                        val distritoNombre = distritos.find { it.id == usuario.distritoId }?.nomb_dist ?: "-"

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = distritoNombre, fontSize = fontSize, modifier = Modifier.weight(2f)
                        )
                        // columna de acciones

                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Button(
                            onClick = {
                                navController.navigate("animales/${usuario.id}")
                            },
                            modifier = Modifier.weight(2f)
                        ) {
                            Text("Animales",
                                fontSize = fontSize
                            )
                        }
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                    }
                    HorizontalDivider(color = Color.Black)
                }
            }
        }
    }


    // Diálogo con todos los campos
    if (mostrarDialogo) {
        Log.d("UsuariosExternos", "Antes de abrir, departamentoId = $departamentoId")
        RegistrarUsuarioExternalDialog(
            onDismiss = { mostrarDialogo = false },
            onGuardar = { nuevoUsuario ->
                viewModel.agregarNuevoUsuario(nuevoUsuario)
                mostrarDialogo = false
            },
            onUpdateCampo = { campo, valor ->
                when (campo) {
                    "tipoVinculo" -> tipoVinculo = valor
                    "nombre" -> nombre = valor
                    "apellido" -> apellido = valor
                    "tipoDocumento" -> tipoDocumento = valor
                    "numeroDocumento" -> numeroDocumento = valor
                    "direccion" -> direccion = valor
                    "telefono" -> telefono = valor
                    "correoElectronico" -> correoElectronico = valor
                    "password" -> password = valor
                    "departamentoId" -> departamentoId = valor.toLongOrNull()
                    "municipioId" -> municipioId = valor.toLongOrNull()
                    "distritoId" -> distritoId = valor.toLongOrNull()
                    "estado" -> estado = valor
                }
            },
            departamentos = departamentos,
            departamentoIdSeleccionado = departamentoId,
            onDepartamentoSeleccionado = { departamentoId = it },

            municipios = municipios,
            municipioIdSeleccionado = municipioId,
            onMunicipioSeleccionado = { municipioId = it },

            distritos = distritos,
            distritoIdSeleccionado = distritoId,
            onDistritoSeleccionado = { distritoId = it },

            // --- Aquí agregar las dos propiedades necesarias para el dropdown ---
            tipoVinculoSeleccionado = tipoVinculo,
            onTipoVinculoSeleccionado = { nuevoTipo ->
                tipoVinculo = nuevoTipo
            }

        )
    }
}




@Composable
fun DepartamentoDropdown(
    departamentos: List<Departamento>,
    departamentoIdSeleccionado: Long?,
    onDepartamentoSeleccionado: (Long) -> Unit
) {
    LaunchedEffect(departamentos) {
        Log.d("Dropdown", "Recibiendo departamentos: ${departamentos.size}")
    }

    val seleccion = departamentos.find { it.id == departamentoIdSeleccionado }
    var expanded by remember { mutableStateOf(false) }

    Box {
        // Usamos un OutlinedTextField sin .clickable
        OutlinedTextField(
            value = seleccion?.nomb_depar ?: "Selecciona un departamento",
            onValueChange = {}, // sin efecto
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth(),
            label = { Text("Departamento") },
            trailingIcon = {
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
            },
            // Para abrir cuando el usuario toca el campo
            // Ponemos una condición para abrir en clics
            // Pero, esta es la forma correcta: usar onClick sobre el OutlinedTextField
            // en Compose ahora, se recomienda que sea en `interactionSource` o en `decorationBox`.
        )

        // Alternativa simple: envolvemos en un Box y hacemos click allí
        Box(
            Modifier
                .matchParentSize()
                .clickable {
                    expanded = true
                    Log.d("Dropdown", "Se clickeó para expandir")
                }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
                Log.d("Dropdown", "Se cerró el dropdown")
            }
        ) {
            departamentos.forEach { dept ->
                DropdownMenuItem(
                    onClick = {
                        Log.d("Dropdown", "Seleccionado departamento: ${dept.nomb_depar} (id=${dept.id})")
                        onDepartamentoSeleccionado(dept.id)
                        expanded = false
                    },
                    text = {
                        Text(dept.nomb_depar)
                    }
                )
            }
        }
    }
}

@Composable
fun MunicipioDropdown(
    municipios: List<Municipio>,
    municipioIdSeleccionado: Long?,
    onMunicipioSeleccionado: (Long) -> Unit
) {
    LaunchedEffect(municipios) {
        Log.d("Dropdown", "Recibiendo municipios: ${municipios.size}")
    }

    val seleccion = municipios.find { it.id == municipioIdSeleccionado }
    var expanded by remember { mutableStateOf(false) }

    Box {
        // Usamos un OutlinedTextField sin .clickable
        OutlinedTextField(
            value = seleccion?.nomb_munic ?: "Selecciona un municipio",
            onValueChange = {}, // sin efecto
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth(),
            label = { Text("Municipio") },
            trailingIcon = {
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
            },
            // Para abrir cuando el usuario toca el campo
            // Ponemos una condición para abrir en clics
            // Pero, esta es la forma correcta: usar onClick sobre el OutlinedTextField
            // en Compose ahora, se recomienda que sea en `interactionSource` o en `decorationBox`.
        )

        // Alternativa simple: envolvemos en un Box y hacemos click allí
        Box(
            Modifier
                .matchParentSize()
                .clickable {
                    expanded = true
                    Log.d("Dropdown", "Se clickeó para expandir")
                }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
                Log.d("Dropdown", "Se cerró el dropdown")
            }
        ) {
            municipios.forEach { muni ->
                DropdownMenuItem(
                    onClick = {
                        Log.d("Dropdown", "Seleccionado departamento: ${muni.nomb_munic} (id=${muni.id})")
                        onMunicipioSeleccionado(muni.id)
                        expanded = false
                    },
                    text = {
                        Text(muni.nomb_munic)
                    }
                )
            }
        }
    }
}

@Composable
fun DistritoDropdown(
    distritos: List<Distrito>,
    distritoIdSeleccionado: Long?,
    onDistritoSeleccionado: (Long) -> Unit
) {
    LaunchedEffect(distritos) {
        Log.d("Dropdown", "Recibiendo municipios: ${distritos.size}")
    }

    val seleccion = distritos.find { it.id == distritoIdSeleccionado }
    var expanded by remember { mutableStateOf(false) }

    Box {
        // Usamos un OutlinedTextField sin .clickable
        OutlinedTextField(
            value = seleccion?.nomb_dist ?: "Selecciona un distrito",
            onValueChange = {}, // sin efecto
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth(),
            label = { Text("Distrito") },
            trailingIcon = {
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
            },
            // Para abrir cuando el usuario toca el campo
            // Ponemos una condición para abrir en clics
            // Pero, esta es la forma correcta: usar onClick sobre el OutlinedTextField
            // en Compose ahora, se recomienda que sea en `interactionSource` o en `decorationBox`.
        )

        // Alternativa simple: envolvemos en un Box y hacemos click allí
        Box(
            Modifier
                .matchParentSize()
                .clickable {
                    expanded = true
                    Log.d("Dropdown", "Se clickeó para expandir")
                }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = {
                expanded = false
                Log.d("Dropdown", "Se cerró el dropdown")
            }
        ) {
            distritos.forEach { distr ->
                DropdownMenuItem(
                    onClick = {
                        Log.d("Dropdown", "Seleccionado departamento: ${distr.nomb_dist} (id=${distr.id})")
                        onDistritoSeleccionado(distr.id)
                        expanded = false
                    },
                    text = {
                        Text(distr.nomb_dist)
                    }
                )
            }
        }
    }
}

@Composable
fun TipoVinculoDropdown(
    opciones: List<Pair<String, String>>,          // Ej: "PROPIETARIO" to "propietario"
    tipoVinculoSeleccionado: String?,               // Valor actual
    onTipoVinculoSeleccionado: (String) -> Unit     // callback para seleccion
) {
    var expanded by remember { mutableStateOf(false) }
    val seleccion = opciones.find { it.second == tipoVinculoSeleccionado }

    Box {
        // Envuelta en Box para detectar clics
        OutlinedTextField(
            value = seleccion?.first ?: "Selecciona un Tipo",
            onValueChange = {}, // sin efecto
            readOnly = true,
            modifier = Modifier
                .fillMaxWidth(),
            label = { Text("Tipo Vínculo") },
            trailingIcon = {
                Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
            }
        )

        // Detecta clics en toda el área del TextField
        Box(
            modifier = Modifier
                .matchParentSize()
                .clickable { expanded = true }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            opciones.forEach { (label, value) ->
                DropdownMenuItem(
                    onClick = {
                        onTipoVinculoSeleccionado(value)
                        expanded = false
                    },
                    text = {
                        Text(text = label)
                    }
                )
            }
        }
    }
}


@Composable
fun RegistrarUsuarioExternalDialog(
    onDismiss: () -> Unit,

    onGuardar: (UsuariosExternos) -> Unit,
    onUpdateCampo: (String, String) -> Unit,
    departamentos: List<Departamento>, // Nuevo parámetro
    departamentoIdSeleccionado: Long?, // Nuevo parámetro
    onDepartamentoSeleccionado: (Long) -> Unit, // Nuevo parámetro
    municipios: List<Municipio>, // Nuevo parámetro
    municipioIdSeleccionado: Long?, // Nuevo parámetro
    onMunicipioSeleccionado: (Long) -> Unit, // Nuevo parámetro
    distritos: List<Distrito>, // Nuevo parámetro
    distritoIdSeleccionado: Long?, // Nuevo parámetro
    onDistritoSeleccionado: (Long) -> Unit, // Nuevo parámetro
    tipoVinculoSeleccionado: String,
    onTipoVinculoSeleccionado: (String) -> Unit

// aquí agregamos
) {
    // Estados de error para cada campo
    var showErrorNombre by remember { mutableStateOf(false) }
    var showErrorApellido by remember { mutableStateOf(false) }
    var showErrorCorreo by remember { mutableStateOf(false) }
    var showErrorCorreoFaltaArroba by remember { mutableStateOf(false) }
    var showErrorDireccion by remember { mutableStateOf(false) }
    var showErrorTelefono by remember { mutableStateOf(false) }
    var showErrorTipoVinculo by remember { mutableStateOf(false) }

    var showErrorTipoDocumento by remember { mutableStateOf(false) }
    var showErrorNumeroDocumento by remember { mutableStateOf(false) }

    var showErrorDepartamento by remember { mutableStateOf(false) }
    var showErrorMunicipio by remember { mutableStateOf(false) }
    var showErrorDistrito by remember { mutableStateOf(false) }

    var showErrorPassword by remember { mutableStateOf(false) }
    var showErrorConfirmPassword by remember { mutableStateOf(false) }

    // Estados internos
    //var tipoVinculo by remember { mutableStateOf("") }
    var nombre by rememberSaveable  { mutableStateOf("") }
    var apellido by rememberSaveable  { mutableStateOf("") }
    //var tipoDocumento by rememberSaveable  { mutableStateOf("") }
    var numeroDocumento by rememberSaveable  { mutableStateOf("") }
    var direccion by rememberSaveable  { mutableStateOf("") }
    var telefono by rememberSaveable  { mutableStateOf("") }
    var correoElectronico by rememberSaveable  { mutableStateOf("") }
    var password by rememberSaveable  { mutableStateOf("") }
    var confirmPassword by rememberSaveable { mutableStateOf("") }

    //var estado by rememberSaveable  { mutableStateOf("") }
    var estado = "1"  // constante, no necesita ser mutable
    //var tipoVinculoSeleccionado by remember { mutableStateOf("") }
    // Variables de selección en estado (Long? para que sean nulas o con valor)
    var departamentoId by rememberSaveable  { mutableStateOf<Long?>(departamentoIdSeleccionado) }
    var municipioId by rememberSaveable  { mutableStateOf<Long?>(municipioIdSeleccionado) }
    var distritoId  by rememberSaveable  { mutableStateOf<Long?>(distritoIdSeleccionado) }
    // Filtros dependientes
    val municipiosFiltrados = if (departamentoId != null) {
        municipios.filter { it.departamento_id == departamentoId }
    } else {
        emptyList()
    }

    val distritosFiltrados = if (municipioId != null) {
        distritos.filter { it.municipio_id == municipioId }
    } else {
        emptyList()
    }

    val opcionesTipoVinculo = listOf(
        "PROPIETARIO" to "propietario",
        "REPRESENTANTE" to "representante"
    )
    var tipoVinculoSeleccionado by rememberSaveable  { mutableStateOf<String?>(null) }
    // Estado para controlar si está abierto el dropdown
    var expandedTipoVinculo by rememberSaveable  { mutableStateOf(false) }
    // Estado para guardar la selección
    var tipoVinculo by rememberSaveable  { mutableStateOf("") }

    val opcionesTipoDocumento = listOf("dui", "Pasaporte")
    var tipoDocumento by rememberSaveable { mutableStateOf("dui") }




    // La interfaz
    AlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(dismissOnClickOutside = false),
        title = { Text("Registrar Usuario Externo") },
        text =
            {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    // Campo Nombre
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = {
                            nombre = it
                            if (it.trim().isNotEmpty()) showErrorNombre = false
                        },
                        label = { Text("Nombre") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (showErrorNombre) {
                        Text(
                            text = "Por favor, ingrese un nombre",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    OutlinedTextField(
                        value = apellido,
                        onValueChange = {
                            apellido = it
                            onUpdateCampo("apellido", it)
                        },
                        label = { Text("Apellido") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (showErrorApellido) {
                        Text(
                            text = "Por favor, ingrese el Apellido",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    OutlinedTextField(
                        value = correoElectronico,
                        onValueChange = {
                            correoElectronico = it
                            onUpdateCampo("correoElectronico", it)
                        },
                        label = { Text("Correo Electrónico") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (showErrorCorreo) {
                        Text(
                            text = "Por favor, ingrese el Correo Electrónico",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    } else if (showErrorCorreoFaltaArroba) {
                        Text(
                            text = "El correo debe incluir '@'",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    OutlinedTextField(
                        value = direccion,
                        onValueChange = {
                            direccion = it
                            onUpdateCampo("direccion", it)
                        },
                        label = { Text("Dirección") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (showErrorDireccion) {
                        Text(
                            text = "Por favor, ingrese el Dirección",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    OutlinedTextField(
                        value = telefono,
                        onValueChange = {
                            // Permitir signos y dígitos
                            val permitidos = listOf('+', '-', '(', ')', ' ')
                            val filtro = it.filter { c -> c.isDigit() || permitidos.contains(c) }

                            // Verificar si hay un '+' al inicio
                            val tieneSignoPlus = filtro.startsWith("+")
                            val soloNumeros = filtro.filter { c -> c.isDigit() }

                            // Limitar a 15 dígitos
                            val numericoLimitado = if (soloNumeros.length > 15) soloNumeros.substring(0, 15) else soloNumeros

                            // Reconstruir resultado
                            val resultado = if (tieneSignoPlus) {
                                "+$numericoLimitado"
                            } else {
                                numericoLimitado
                            }

                            telefono = resultado
                            onUpdateCampo("telefono", resultado)
                        },
                        label = { Text("Teléfono") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                    )
                    if (showErrorTelefono) {
                        Text(
                            text = "Por favor, ingrese un número de teléfono",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    // Dropdown
                    TipoVinculoDropdown(
                        opciones = listOf(
                            "PROPIETARIO" to "propietario",
                            "REPRESENTANTE" to "representante"
                        ),
                        tipoVinculoSeleccionado = tipoVinculo,
                        onTipoVinculoSeleccionado = {
                            tipoVinculo = it
                            showErrorTipoVinculo = false
                            onUpdateCampo("tipoVinculo", it)
                        }
                    )
                    if (showErrorTipoVinculo) {
                        Text(
                            text = "Debe seleccionar un tipo",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    //
                    Spacer(modifier = Modifier.height(10.dp))
                    //
                    Text("Tipo Documento")
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (tipoDocumento == "dui"),
                            onClick = {
                                tipoDocumento = "dui"
                                onUpdateCampo("tipoDocumento", "dui")
                                numeroDocumento = "" // limpio el campo
                                onUpdateCampo("numeroDocumento", "")
                            }
                        )
                        Text("DUI")
                        Spacer(modifier = Modifier.width(16.dp))
                        RadioButton(
                            selected = (tipoDocumento == "pasaporte"),
                            onClick = {
                                tipoDocumento = "pasaporte"
                                onUpdateCampo("tipoDocumento", "pasaporte")
                                numeroDocumento = "" // limpio el campo
                                onUpdateCampo("numeroDocumento", "")
                            }
                        )
                        Text("Pasaporte")
                    }
                    if (showErrorTipoDocumento) {
                        Text(
                            text = "Debe seleccionar un tipo de documento",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                        )
                    }
                    OutlinedTextField(
                        value = numeroDocumento,
                        onValueChange = {
                            val nuevoValor = if (tipoDocumento == "dui") {
                                val soloNumeros = it.filter { c -> c.isDigit() }
                                if (soloNumeros.length <= 8) {
                                    soloNumeros
                                } else {
                                    val firstPart = soloNumeros.substring(0, 8)
                                    val lastDigit = if (soloNumeros.length > 8) soloNumeros.substring(8, 9) else ""
                                    "$firstPart-$lastDigit"
                                }
                            } else {
                                it.filter { c -> c.isDigit() }.take(20)
                            }
                            // validacion de nuevo valor
                            numeroDocumento = nuevoValor
                            onUpdateCampo("numeroDocumento", nuevoValor)
                            // Opcional: quitar error si ya llenó
                            if (nuevoValor.trim().isNotEmpty()) {
                                showErrorNumeroDocumento = false
                            }
                            //
                        },
                        label = { Text("Número Documento") },
                        placeholder = {
                            if (tipoDocumento == "dui") Text("ej: 00000000-0")
                            else Text("ej: 00000000000000000000")
                        },
                        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (showErrorNumeroDocumento) {
                        Text(
                            text = "Por favor, ingrese el Número de Documento",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                        )
                    }
                    //
                    Spacer(modifier = Modifier.height(8.dp))
                    // Luegos, en la integración a tus dropdowns:
                    // Dropdown para departamento
                    DepartamentoDropdown(
                        departamentos = departamentos,
                        departamentoIdSeleccionado = departamentoId,
                        onDepartamentoSeleccionado = { id ->
                            departamentoId = id
                            showErrorDepartamento = false
                            municipioId = null // Reseteo los dependientes
                            distritoId = null
                        }
                    )
                    if (showErrorDepartamento) {
                        Text(
                            text = "Debe seleccionar un departamento",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    // Dropdown para municipio, filtrado
                    MunicipioDropdown(
                        municipios = municipiosFiltrados,
                        municipioIdSeleccionado = municipioId,
                        onMunicipioSeleccionado = { id ->
                            municipioId = id
                            showErrorMunicipio = false
                            distritoId = null // Reseteo distritos
                        }
                    )
                    if (showErrorMunicipio) {
                        Text(
                            text = "Debe seleccionar un municipio",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    // Dropdown para distrito, filtrado
                    DistritoDropdown(
                        distritos = distritosFiltrados,
                        distritoIdSeleccionado = distritoId,
                        onDistritoSeleccionado = { id ->
                            distritoId = id
                            showErrorDistrito = false
                        }
                    )
                    if (showErrorDistrito) {
                        Text(
                            text = "Debe seleccionar un distrito",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            onUpdateCampo("password", it)
                        },
                        label = { Text("Contraseña") },
                        modifier = Modifier.fillMaxWidth(),
                        visualTransformation = PasswordVisualTransformation()
                    )
                    if (showErrorPassword) {
                        Text(
                            text = "Por favor, ingrese la contraseña",
                            color = Color.Red,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = {
                            confirmPassword = it
                        },
                        label = { Text("Confirmar Contraseña") },
                        modifier = Modifier.fillMaxWidth(),
                        visualTransformation = PasswordVisualTransformation()
                        )
                        if (showErrorConfirmPassword) {
                            Text(
                                text = "Por favor, confirme la contraseña",
                                color = Color.Red,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                // Espacio adicional al final para asegurar que se vean los errores
                Spacer(modifier = Modifier.height(16.dp))
// Si quieres agregar campos de fecha, generalmente en UI no se ingresan manualmente.
// Pero si deseas incluirlos, usa algo similar a esto:
// Por ejemplo, para createdAt y updatedAt, que suelen ser null en creación inicial.
// Si quieres, los puedes dejar en null en la creación y gestionar en backend o en lógica adicional.
        },

        confirmButton = {
            // Accedemos al contexto dentro de este scope @Composable
            val context = LocalContext.current

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                // Botón de cancelar
                TextButton(
                    onClick = { onDismiss() }
                ) {
                    Text("Cancelar")
                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        // Validaciones en orden
                        if (nombre.trim().isEmpty()) {
                            showErrorNombre = true
                            return@Button
                        } else {
                            showErrorNombre = false
                        }

                        if (apellido.trim().isEmpty()) {
                            showErrorApellido = true
                            return@Button
                        } else {
                            showErrorApellido = false
                        }

                        if (correoElectronico.trim().isEmpty()) {
                            showErrorCorreo = true
                            showErrorCorreoFaltaArroba = false
                            return@Button
                        } else if (!correoElectronico.contains("@")) {
                            showErrorCorreo = false
                            showErrorCorreoFaltaArroba = true
                            return@Button
                        } else {
                            showErrorCorreo = false
                            showErrorCorreoFaltaArroba = false
                        }

                        // Dirección y teléfono
                        if (direccion.trim().isEmpty()) {
                            showErrorDireccion = true
                            return@Button
                        } else {
                            showErrorDireccion = false
                        }

                        if (telefono.trim().isEmpty()) {
                            showErrorTelefono = true
                            return@Button
                        } else {
                            showErrorTelefono = false
                        }

                        // Validación de selección de tipoVinculo
                        if (tipoVinculo.isBlank()) {
                            showErrorTipoVinculo = true
                            return@Button
                        } else {
                            showErrorTipoVinculo = false
                        }

                        // Validación de tipoDocumento
                        if (tipoDocumento.isBlank()) {
                            showErrorTipoDocumento = true
                            return@Button
                        } else {
                            showErrorTipoDocumento = false
                        }

                        // Validación de número de documento para ambos casos
                        if (numeroDocumento.trim().isEmpty()) {
                            showErrorNumeroDocumento = true
                            return@Button
                        } else {
                            showErrorNumeroDocumento = false
                        }

                        // Validar departamento, municipio, distrito
                        if (departamentoId == null) {
                            showErrorDepartamento = true
                            return@Button
                        } else {
                            showErrorDepartamento = false
                        }

                        if (municipioId == null) {
                            showErrorMunicipio = true
                            return@Button
                        } else {
                            showErrorMunicipio = false
                        }

                        if (distritoId == null) {
                            showErrorDistrito = true
                            return@Button
                        } else {
                            showErrorDistrito = false
                        }
                        if (password.trim().isEmpty()) {
                            showErrorPassword = true
                            return@Button
                        } else {
                            showErrorPassword = false
                        }
                        if (confirmPassword.trim().isEmpty()) {
                            showErrorConfirmPassword = true
                            return@Button
                        } else {
                            showErrorConfirmPassword = false
                        }

                        if (password != confirmPassword) {
                            Toast.makeText(
                                context,
                                "Las contraseñas no coinciden",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@Button
                        }
                        // Crear usuario
                        val usuario = UsuariosExternos(
                            tipoVinculo = tipoVinculo,
                            nombre = nombre,
                            apellido = apellido,
                            tipoDocumento = tipoDocumento,
                            numeroDocumento = numeroDocumento,
                            correoElectronico = correoElectronico,
                            telefono = telefono,
                            direccion = direccion,
                            password = password,
                            departamentoId = departamentoId,
                            municipioId = municipioId,
                            distritoId = distritoId,
                            estado = 1,
                            createdAt = Date(),
                            updatedAt = Date()
                        )

                        onGuardar(usuario)
                    }
                ) {
                    Text("Guardar")
                }
            }
        }
    )
}