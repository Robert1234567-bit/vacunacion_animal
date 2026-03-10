package com.vacunacion_animal_app.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.vacunacion_animal_app.data.UsuariosExternos
import com.vacunacion_animal_app.repository.UsuariosExternosRepository


class UsuariosExternosViewModel(private val repository: UsuariosExternosRepository) : ViewModel() {

    private val _usuarios = MutableStateFlow<List<UsuariosExternos>>(emptyList())
    val usuarios: StateFlow<List<UsuariosExternos>> = _usuarios.asStateFlow()

    init {
        cargarUsuarios()
    }

    private fun cargarUsuarios() {
        viewModelScope.launch {
            repository.todosUsuarios.collect { lista ->
                _usuarios.value = lista
            }
        }
    }

    fun agregarNuevoUsuario(usuario: UsuariosExternos) {
        viewModelScope.launch {
            repository.agregarUsuario(usuario)
        }
    }

    fun buscarUsuarios(texto: String) {
        viewModelScope.launch {
            repository.buscarUsuarios(texto).collect { lista ->
                _usuarios.value = lista
            }
        }
    }
}
