package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vacunacion_animal_app.repository.AnimalesRepository

class AnimalesViewModelFactory(
    private val repository: AnimalesRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST") // Añadir esto para limpiar advertencias
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimalesViewModel::class.java)) {
            return AnimalesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}