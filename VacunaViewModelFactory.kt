package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vacunacion_animal_app.repository.VacunaRepository
import com.vacunacion_animal_app.viewmodel.VacunaViewModel

class VacunaViewModelFactory(
    private val repository: VacunaRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(VacunaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return VacunaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

