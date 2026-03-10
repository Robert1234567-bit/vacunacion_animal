package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.vacunacion_animal_app.repository.UserRepository

class UsuarioViewModel(private val userRepository: UserRepository) : ViewModel() {

    private val _loginEstado = MutableStateFlow<Boolean?>(null)
    val loginEstado: StateFlow<Boolean?> = _loginEstado

    suspend fun registrarUsuario(nombre: String, contrasena: String): Boolean {
        return userRepository.registrarUsuario(nombre, contrasena)
    }

    fun verificarLogin(nombre: String, contrasena: String) {
        viewModelScope.launch {
            val valido = userRepository.verificarAcceso(nombre, contrasena)
            _loginEstado.value = valido
        }
    }

    suspend fun obtenerUsuario(nombre: String) = userRepository.obtenerUsuarioPorNombre(nombre)
}
