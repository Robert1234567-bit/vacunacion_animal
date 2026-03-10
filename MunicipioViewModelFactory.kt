package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vacunacion_animal_app.repository.MunicipioRepository

class MunicipioViewModelFactory (
    private val repository: MunicipioRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MunicipioViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MunicipioViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}


/*
class MunicipioViewModelFactory {
}
 */