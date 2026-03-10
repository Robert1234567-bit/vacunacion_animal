package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vacunacion_animal_app.repository.UsuariosExternosRepository

class UsuariosExternosViewModelFactory(
    private val repository: UsuariosExternosRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UsuariosExternosViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return UsuariosExternosViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
