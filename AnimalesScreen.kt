package com.vacunacion_animal_app.views

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.vacunacion_animal_app.data.Sexo
import com.vacunacion_animal_app.data.TipoAnimal
import com.vacunacion_animal_app.repository.AnimalesRepository
import com.vacunacion_animal_app.viewmodel.AnimalesViewModel
import com.vacunacion_animal_app.viewmodel.AnimalesViewModelFactory
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.runtime.collectAsState
import com.vacunacion_animal_app.data.Animales
import com.vacunacion_animal_app.data.TipoVacuna
import com.vacunacion_animal_app.data.Vacuna
import com.vacunacion_animal_app.data.Vacunacion
import com.vacunacion_animal_app.data.VacunadoAnteriormente
import com.vacunacion_animal_app.repository.VacunaRepository
import com.vacunacion_animal_app.viewmodel.VacunaViewModel
import com.vacunacion_animal_app.viewmodel.VacunaViewModelFactory
import android.app.DatePickerDialog
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material.icons.filled.ArrowDropDown

import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.window.DialogProperties

import java.util.Calendar
import java.util.Date


@Composable
fun AnimalesScreen(
    userExternoId: Long,
    repository: AnimalesRepository,
    vacunaRepository: VacunaRepository
) {
    val factory = remember { AnimalesViewModelFactory(repository) }
    val viewModel: AnimalesViewModel = viewModel(factory = factory)

    val vacunaFactory = remember { VacunaViewModelFactory(vacunaRepository) }
    val viewModelVacuna: VacunaViewModel = viewModel(factory = vacunaFactory)


    var showDialog by rememberSaveable { mutableStateOf(false) }
    var nombreAnimal by remember { mutableStateOf("") }
    var sexoSeleccionado by remember { mutableStateOf(Sexo.M) }
    var tipoAnimalSeleccionado by remember { mutableStateOf(TipoAnimal.perro) }
    var estadoAnimal by remember { mutableStateOf("activo") }

    LaunchedEffect(userExternoId) {
        viewModel.loadAnimales(userExternoId)
    }

    //val animales by viewModel.animalesList.observeAsState(emptyList())
    val animales by viewModel.animalesList.collectAsState()


    //SHOW ALERTS
    var showErrorAlert by remember { mutableStateOf(false) }
    var showErrorPorNombre by remember { mutableStateOf(false) }

    // Filtrar
    var buscarPor by remember { mutableStateOf("") }
    val animalesfiltrados = animales.filter {

        it.nombreAnimal.contains(buscarPor, ignoreCase = true)

    }

    //posicion del menu desplegable de cada columna
    val windowInfo = LocalWindowInfo.current
    val containerSize = windowInfo.containerSize
    val density = LocalDensity.current
    // Calcula widthDp y heightDp solo si containerSize no es null
    val widthDp: Float = containerSize.width.let { px ->
        with(density) { (px * 0.9f) }
    } //?: 0f // valor por defecto si es null

    val heightDp: Float = containerSize.height.let { px ->
        with(density) { (px * 0.2f) }
    } //?: 0f

    // Puedes convertirlos a Dp cuando los usemos en los modifiers
    val widthDpAsDp = widthDp.dp
    val heightDpAsDp = heightDp.dp





    // Estado que controla si se muestra el diálogo de vacuna
    var showVacunaDialog by rememberSaveable { mutableStateOf(false) }

// Variables para el ID del animal y usuario, que usarás en el formulario
    var selectedAnimalId by rememberSaveable { mutableStateOf<Long?>(null) }
    var selectedUserId by rememberSaveable { mutableStateOf<Long?>(null) }



    if (showVacunaDialog && selectedAnimalId != null && selectedUserId != null) {
        VacunaDialog(
            animalId = selectedAnimalId!!,
            userId = selectedUserId!!,
            onDismiss = { showVacunaDialog = false },
            onSave = { vacuna ->
                viewModelVacuna.addVacuna(vacuna)
            }
        )
    }

    // Organizamos todo en un Column
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // Fila con botón agregar y, opcional, busca
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Botón Agregar Animal
            Button(
                onClick = { showDialog = true },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Agregar Animal")
            }

            // Si deseas, puedes agregar una barra de búsqueda aquí
             OutlinedTextField(
                 value = buscarPor,
                 onValueChange = { buscarPor = it },
                 label = { Text("Buscar") },
                 modifier = Modifier.weight(1f)
             )
        }

        // Aquí agregas un espacio
        Spacer(modifier = Modifier.height(16.dp))
    /// ACA EMPIEZA TABLA DONDE SE MUESTRAN LAS MASCOTAS AGREGADAS///
    // Encabezado de tabla
        HorizontalDivider(color = Color.Black)
        Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            //.padding(8.dp),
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

            Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) { Text("Nombre") }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                    .background(Color.Black)
            )
            Spacer(modifier = Modifier.width(2.dp))

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) { Text("Sexo") }

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                    .background(Color.Black)
            )
            Spacer(modifier = Modifier.width(2.dp))

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) { Text("Tipo") }
            // Añadido Estado

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                    .background(Color.Black)
            )
            Spacer(modifier = Modifier.width(2.dp))

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) { Text("Estado") }
            // Añadido Acciones

            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                    .background(Color.Black)
            )
            Spacer(modifier = Modifier.width(2.dp))

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) { Text("Acciones") }

            Spacer(modifier = Modifier.width(2.dp))
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                    .background(Color.Black)
            )
    }

    // Divider
        HorizontalDivider(color = Color.Black)

        // Lista de animales
        LazyColumn {
            // Dentro del LazyColumn, en items { animal ->
            items(animalesfiltrados) { animal ->
                var expanded by remember { mutableStateOf(false) }

                Column {
                ///////////////////////////////////////////////////////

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
                        Box(modifier = Modifier.weight(2f), contentAlignment = Alignment.Center) {
                            Text(text = animal.nombreAnimal)
                        }
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)

                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            val sexoDescripcion = if (animal.sexo.name == "M") "Macho" else "Hembra"
                            Text(text = sexoDescripcion)
                        }
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)

                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Text(text = animal.tipoAnimal.name)
                        }
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)

                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Text(text = animal.estadoAnimal)
                        }
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)

                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                            Button(
                                onClick = { expanded = !expanded }
                            ) {
                                Text("Opciones") // botón que muestra más botones
                            }
                        }
                        Spacer(modifier = Modifier.width(2.dp))
                        Box(
                            modifier = Modifier
                                .width(1.dp)
                                .fillMaxHeight() // Se ajusta a la altura del Row, que es IntrinsicSize.Min
                                .background(Color.Black)
                        )
                    }


                    // Cuando se expanda
                    if (expanded) {
                        // Box Externo
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White)
                                .border(BorderStroke(1.dp, Color.DarkGray))
                                .padding(2.dp),
                            contentAlignment = Alignment.Center
                        ) {


                            // Box Interno (Surface)
                            Surface(
                                modifier = Modifier
                                    // Agregamos un padding vertical para separar del borde superior
                                    .padding(vertical = 4.dp)
                                    .width(widthDpAsDp),
                                shape = RoundedCornerShape(8.dp),
                                color = Color.LightGray,
                                border = BorderStroke(1.dp, Color.Black)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(8.dp),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    // Dentro de tu fila de 'Opciones', en el botón 'Vacunar'
                                    Button(
                                        onClick = {
                                            // Antes de abrir, asignas los IDs correspondientes
                                            selectedAnimalId = animal.id // por ejemplo, el ID del animal
                                            selectedUserId = userExternoId // si tienes variable del usuario
                                            showVacunaDialog = true
                                        }
                                    ) {
                                        Text("Vacunar")
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(onClick = { /* Acción */ }) {
                                        Text("Cartilla")
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(onClick = { /* Acción */ }) {
                                        Text("Editar")
                                    }
                                }
                            }
                            // Puedes agregar también un Spacer abajo si quieres más separación
                            // Spacer(modifier = Modifier.height(4.dp))
                        }
                    }
                    // Solo dibuja la línea en la NO expansión
                    if (!expanded) {
                        HorizontalDivider(color = Color.Black)
                    }
                }
            }
        }
    }


    if (showErrorAlert) {
        AlertDialog(
            onDismissRequest = { showErrorAlert = false },
            confirmButton = {
                Button(onClick = { showErrorAlert = false }) {
                    Text("Aceptar")
                }
            },
            text = { Text("Por favor, ingrese el nombre.") }
        )
    }


    /// ACA EMPIEZA EL DIALOG PARA AGREGAR MASCOTAS ///

    // Dialog para agregar animal con tamaño controlado
    if (showDialog) {
        Dialog(
            onDismissRequest = { showDialog = false },
            properties = DialogProperties(dismissOnClickOutside = false) // <-- aquí
            ) {
            Surface(
                modifier = Modifier
                    .width(300.dp) // o la anchura que desees
                    .wrapContentHeight(),
                shape = MaterialTheme.shapes.medium,
                tonalElevation = 8.dp // opción para sombra si quieres
            ) {
                // contenido del diálogo
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    //Text(text = "Nuevo Animal", style = MaterialTheme.typography.h6)
                    Text(text = "Nuevo Animal", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    // Aquí viene tu contenido del diálogo
                    Column {
                        OutlinedTextField(
                            value = nombreAnimal,
                            onValueChange = {
                                nombreAnimal = it
                                if (it.trim().isNotEmpty()) {
                                    showErrorPorNombre = false
                                }
                            },
                            label = { Text("Nombre") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (showErrorPorNombre) {
                            Text(
                                text = "Por favor, ingrese el nombre.",
                                color = Color.Red,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                            )
                        }
                        // Selector de sexo
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top=8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = sexoSeleccionado == Sexo.M,
                                onClick = { sexoSeleccionado = Sexo.M }
                            )
                            Text("Macho")
                            Spacer(modifier = Modifier.width(16.dp))
                            RadioButton(
                                selected = sexoSeleccionado == Sexo.F,
                                onClick = { sexoSeleccionado = Sexo.F }
                            )
                            Text("Hembra")
                        }
                        // Selector de tipo de animal
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top=8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = tipoAnimalSeleccionado == TipoAnimal.perro,
                                onClick = { tipoAnimalSeleccionado = TipoAnimal.perro }
                            )
                            Text("Perro")
                            Spacer(modifier = Modifier.width(16.dp))
                            RadioButton(
                                selected = tipoAnimalSeleccionado == TipoAnimal.gato,
                                onClick = { tipoAnimalSeleccionado = TipoAnimal.gato }
                            )
                            Text("Gato")
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        OutlinedButton(onClick = { showDialog = false }) {
                            Text("Cancelar")
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick =
                                {
                                    if (nombreAnimal.trim().isEmpty()) {
                                        showErrorPorNombre = true // Mostrar mensaje de error debajo del TextField
                                    } else {
                                    // Proceder a guardar
                                    viewModel.addAnimales(
                                        Animales(
                                            nombreAnimal = nombreAnimal,
                                            sexo = sexoSeleccionado,
                                            tipoAnimal = tipoAnimalSeleccionado,
                                            estadoAnimal = "activo",
                                            createdAt = Date(),
                                            updatedAt = Date(),
                                            usuarioExternoId = userExternoId,
                                            idPropietario = null
                                        ),
                                        userExternoId
                                    )
                                    showDialog = false
                                    // Limpieza
                                    nombreAnimal = ""
                                    sexoSeleccionado = Sexo.M
                                    tipoAnimalSeleccionado = TipoAnimal.perro
                                    estadoAnimal = "activo"
                                }
                            }
                        ) {
                            Text("Guardar")
                        }
                    }
                }
            }
        }
    }
}








@Composable
fun VacunaDialog(
    animalId: Long,
    userId: Long,
    onDismiss: () -> Unit,
    onSave: (Vacuna) -> Unit = {}
) {
    // Estados para los campos
    var vacunacion by remember { mutableStateOf("sí") }
    var fechaVacuna by remember { mutableStateOf("") } //mi fecha de vacuna
    var vacunadoAnteriormente by remember { mutableStateOf("sí") }
    var tipoVacuna by remember { mutableStateOf(TipoVacuna.campaña) }

    // Variables de estado de vacunacion
    var expanded by remember { mutableStateOf(false) }
    val options = listOf("sí", "no", "pendiente")
    var seleccionTexto by remember { mutableStateOf("Seleccione una opción") } // Texto que muestra en el campo
    var seleccionOpcional by remember { mutableStateOf<String?>(null) }  // La opción seleccionada

    // Variables para vacunación anterior
    val vacExpanded = remember { mutableStateOf(false) }
    val vacOpciones = listOf("sí", "no")
    var vacSeleccionTexto by remember { mutableStateOf("Seleccione una opción") }
    var vacSeleccionOpcional by remember { mutableStateOf<String?>(null) }

    // Variables tipo de vacunación
    val vacTipoExpanded = remember { mutableStateOf(false) }
    val vacTipoOpciones = listOf("Campaña", "Programa Regular")
    var vacTipoSeleccionTexto by remember { mutableStateOf("Seleccione una opción") }
    var vacTipoSeleccionOpcional by remember { mutableStateOf<String?>(null) }


    // Declara la variable fuera del DatePicker
    var fechaMostrar by remember { mutableStateOf("") } // La que muestras, en dd/MM/yyyy
    var showDatePicker by remember { mutableStateOf(false) }


    //Edad animal
    var edadNumero by remember { mutableStateOf("") } // Estado para capturar la entrada de texto
    var unidadSeleccionada by remember { mutableStateOf("Seleccione una unidad") } // Estado para capturar la unidad seleccionada en el dropdown
    val opcionesUnidad = listOf("Días", "Meses", "Años") // Lista de opciones para el dropdown
    var unidadExpanded by remember { mutableStateOf(false) } // Estado para determinar si el menú del dropdown está expandido

    var edadAnimalInput by remember { mutableStateOf("") } // Edad concatenada que se guarda


    //Validaciones de cada campo
    var showErrorVacunacion by remember { mutableStateOf(false) } //vacunacion
    var showErrorFecha by remember { mutableStateOf(false) } // fecha vacunacion
    // Estados de error para cada campo
    var errorEdad by remember { mutableStateOf(false) } // digito
    var errorUnidad by remember { mutableStateOf(false) } // unidad

    var showErrorVacAnt by remember { mutableStateOf(false) }
    var showErrorTipoVac by remember { mutableStateOf(false) }

    val context = LocalContext.current

    AlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(dismissOnClickOutside = false),
        title = { Text(text = "Registrar Vacuna para el Animal") },
        confirmButton = {
            Button(
                onClick = {
                    // Validar Vacunación
                    if (seleccionOpcional == null || seleccionOpcional == "Seleccione una opción") {
                        showErrorVacunacion = true
                        return@Button // Detenemos el proceso aquí, solo muestra ese error
                    } else {
                        showErrorVacunacion = false
                    }

                    // Validar Fecha
                    if (fechaVacuna.trim().isEmpty()) {
                        showErrorFecha = true
                        return@Button
                    } else {
                        showErrorFecha = false
                    }

                    // Validar Edad
                    if (edadNumero.trim().isEmpty()) {
                        errorEdad = true
                        return@Button
                    } else {
                        errorEdad = false
                    }

                    if (unidadSeleccionada == "Seleccione una unidad") {
                        errorUnidad = true
                        return@Button
                    } else {
                        errorUnidad = false
                    }


                    // Validar Vacunado anteriormente
                    if (vacSeleccionOpcional == null || vacSeleccionOpcional == "Seleccione una opción") {
                        showErrorVacAnt = true
                        return@Button
                    } else {
                        showErrorVacAnt = false
                    }

                    if (vacTipoSeleccionOpcional == null || vacTipoSeleccionOpcional == "Seleccione una opción") {
                        // No ha seleccionado nada válido, mostrar alerta
                        showErrorTipoVac = true
                        return@Button
                    } else {
                        showErrorTipoVac = false
                    }



                        val nuevaVacuna = Vacuna(
                            usuarioExternoId = userId,
                            idAnimal = animalId,
                            vacunacion = Vacunacion.valueOf(vacunacion),
                            fecha_vacunacion = fechaVacuna,
                            vacunadoAnteriormente = VacunadoAnteriormente.valueOf(
                                vacunadoAnteriormente
                            ),
                            tipo_vac = tipoVacuna,
                            id = 0,
                            idPropietario = null,
                            edadAnimal = edadAnimalInput, // pasamos el valor
                            // idPropietario ya no se usa
                            createdAt = Date(),
                            updatedAt = Date()
                        )
                        onSave(nuevaVacuna)
                        onDismiss()
                    }

            ) {
                Text("Registrar Vacuna")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        },
        text = {
            Column(
                Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
            ) {
                // Estado vacunación

                // 1. Vacunación
                Box {
                    OutlinedTextField(
                        value = seleccionTexto,
                        onValueChange = {}, // lectura solamente
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("¿Vacunación?") },
                        trailingIcon = {
                            Icon(if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
                        }
                    )

                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable { expanded = true }
                    )

                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        options.forEach { option ->
                            DropdownMenuItem(
                                onClick = {
                                    seleccionTexto = option
                                    seleccionOpcional = option
                                    expanded = false
                                },
                                text = { Text(text = option) }
                            )
                        }
                    }

                }
                if (showErrorVacunacion) {
                    Text(
                        text = "Por favor, seleccione una opción válida",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }


                Spacer(modifier = Modifier.height(12.dp))

                // 2. Fecha con DatePicker
                Box {
                    OutlinedTextField(
                        value = fechaMostrar,
                        onValueChange = {},
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Fecha de Vacuna") },
                        trailingIcon = {
                            Icon(Icons.Default.DateRange, contentDescription = null)
                        }
                    )

                    // Área superpuesta para detectar clic
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable {
                                //Log.d("DatePicker", "Se hizo clic en el campo de fecha para abrir datepicker")
                                showDatePicker = true
                            }
                    )

                    // Mostrar DatePicker cuando cambie showDatePicker
                    if (showDatePicker) {
                        LaunchedEffect(Unit) {
                            val datePickerDialog = DatePickerDialog(
                                context,
                                { _, year, month, dayOfMonth ->
                                    // Formatear y guardar en YYYY-MM-DD
                                    fechaVacuna = "%04d-%02d-%02d".format(year, month + 1, dayOfMonth)
                                    // Formatear y mostrar en DD/MM/YYYY
                                    fechaMostrar = "%02d/%02d/%04d".format(dayOfMonth, month + 1, year)
                                    showDatePicker = false
                                },
                                Calendar.getInstance().get(Calendar.YEAR),
                                Calendar.getInstance().get(Calendar.MONTH),
                                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
                            )
                            datePickerDialog.setOnDismissListener { showDatePicker = false }
                            datePickerDialog.show()
                        }
                    }
                }
                if (showErrorFecha) {
                    Text(
                        text = "Por favor, ingrese la fecha",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 3. Aquí en fila los campos "Edad" y "Unidad"

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Columna para Edad
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        OutlinedTextField(
                            value = edadNumero,
                            onValueChange = { edadNumero = it },
                            label = { Text("Edad") },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                        )
                        if (errorEdad) {
                            Text(
                                text = "Por favor, ingrese la edad",
                                color = Color.Red,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                            )
                        }
                    }

                    // Columna para Unidad
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Box {
                            OutlinedTextField(
                                value = unidadSeleccionada,
                                onValueChange = {}, // solo lectura
                                readOnly = true,
                                label = { Text("Unidad") },
                                trailingIcon = {
                                    Icon(
                                        if (unidadExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.ArrowDropDown,
                                        contentDescription = null
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 56.dp)
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .clickable { unidadExpanded = true }
                            )
                            DropdownMenu(
                                expanded = unidadExpanded,
                                onDismissRequest = { unidadExpanded = false }
                            ) {
                                opcionesUnidad.forEach { opcion ->
                                    DropdownMenuItem(
                                        onClick = {
                                            unidadSeleccionada = opcion
                                            unidadExpanded = false
                                            edadAnimalInput = "$edadNumero $opcion"
                                        },
                                        text = { Text(text = opcion) }
                                    )
                                }
                            }
                        }
                        if (errorUnidad) {
                            Text(
                                text = "Por favor, seleccione una unidad",
                                color = Color.Red,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                // 4. Vacunado anteriormente
                Box {
                    OutlinedTextField(
                        value = vacSeleccionTexto,
                        onValueChange = {}, // solo lectura
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("¿Vacunado anteriormente?") },
                        trailingIcon = {
                            Icon(if (vacExpanded.value) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
                        }
                    )

                    // Detectar clic en toda el área para abrir el dropdown
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable { vacExpanded.value = true }
                    )

                    // La lista desplegable
                    DropdownMenu(
                        expanded = vacExpanded.value,
                        onDismissRequest = { vacExpanded.value = false }
                    ) {
                        vacOpciones.forEach { option ->
                            DropdownMenuItem(
                                onClick = {
                                    vacSeleccionTexto = option
                                    vacSeleccionOpcional = option
                                    vacExpanded.value = false
                                },
                                text = { Text(text = option) }
                            )
                        }
                    }
                }
                if (showErrorVacAnt) {
                    Text(
                        text = "Por favor, confirmar si ha sido vacunado anteriormente",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }


                Spacer(modifier = Modifier.height(12.dp))
                // Dropdown para tipo de vacuna
                Box {
                    OutlinedTextField(
                        value = vacTipoSeleccionTexto,
                        onValueChange = {}, // solo lectura
                        readOnly = true,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Tipo de Vacunación") },
                        trailingIcon = {
                            Icon(if (vacTipoExpanded.value) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown, contentDescription = null)
                        }
                    )

                    // Detectar clic en toda el área para abrir el dropdown
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .clickable { vacTipoExpanded.value = true }
                    )

                    // La lista desplegable
                    DropdownMenu(
                        expanded = vacTipoExpanded.value,
                        onDismissRequest = { vacTipoExpanded.value = false }
                    ) {
                        vacTipoOpciones.forEach { opcion ->
                            DropdownMenuItem(
                                onClick = {
                                    vacTipoSeleccionTexto = opcion
                                    vacTipoSeleccionOpcional = opcion
                                    vacTipoExpanded.value = false
                                },
                                text = { Text(text = opcion) }
                            )
                        }
                    }
                }
                // Alerta de error en rojo, justo debajo del campo
                if (showErrorTipoVac) {
                    Text(
                        text = "Por favor, seleccione un tipo de vacunación válido",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                    )
                }
            }
        }
    )
}
