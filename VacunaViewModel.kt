package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.vacunacion_animal_app.data.Vacuna
import com.vacunacion_animal_app.repository.VacunaRepository

class VacunaViewModel(private val repository: VacunaRepository) : ViewModel() {

    private val _vacunas = MutableStateFlow<List<Vacuna>>(emptyList())
    val vacunas: StateFlow<List<Vacuna>> = _vacunas

    fun loadVacunas() {
        viewModelScope.launch {
            _vacunas.value = repository.getAllVacunas()
        }
    }

    fun addVacuna(vacuna: Vacuna) {
        viewModelScope.launch {
            repository.insertVacuna(vacuna)
            loadVacunas()
        }
    }

    fun updateVacuna(vacuna: Vacuna) {
        viewModelScope.launch {
            repository.updateVacuna(vacuna)
            loadVacunas()
        }
    }

    fun deleteVacuna(vacuna: Vacuna) {
        viewModelScope.launch {
            repository.deleteVacuna(vacuna)
            loadVacunas()
        }
    }
}
