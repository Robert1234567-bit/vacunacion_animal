package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.vacunacion_animal_app.data.Animales
import com.vacunacion_animal_app.repository.AnimalesRepository


class AnimalesViewModel(private val repository: AnimalesRepository) : ViewModel() {

    private val _animalesList = MutableStateFlow<List<Animales>>(emptyList())
    val animalesList: StateFlow<List<Animales>> = _animalesList

    // Nuevo metodo para cargar animales por usuario ocupando coroutines
    fun loadAnimales(userExternoId: Long) {
        viewModelScope.launch {
            val lista = repository.getAnimalesPorUsuario(userExternoId)
            _animalesList.value = lista
        }
    }

    fun addAnimales(animales: Animales, userExternoId: Long) = viewModelScope.launch {
        repository.addAnimales(animales)
        loadAnimales(userExternoId)
    }

    fun updateAnimales(animales: Animales) = viewModelScope.launch {
        repository.updateAnimales(animales)
        // puedes recargar si quieres, por ejemplo:
        // loadAnimales(userExternoId)
    }

    fun deleteAnimales(animales: Animales, userExternoId: Long) = viewModelScope.launch {
        repository.deleteAnimales(animales)
        loadAnimales(userExternoId)
    }
}