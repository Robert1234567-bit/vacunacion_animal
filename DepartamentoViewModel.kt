package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vacunacion_animal_app.repository.DepartamentoRepository
import com.vacunacion_animal_app.data.Departamento
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log


class DepartamentoViewModel(private val repository: DepartamentoRepository) : ViewModel() {
    // Estado que mantiene la lista de departamentos
    private val _departamentos = MutableStateFlow<List<Departamento>>(emptyList())
    val departamentos: StateFlow<List<Departamento>> = _departamentos.asStateFlow()

    init {
        cargarDepartamentos()
    }

    private fun cargarDepartamentos() {
        viewModelScope.launch {
            val lista = repository.obtenerTodosDepartamentos()
            _departamentos.value = lista
            // Agrega este Log
            Log.d("DepartamentosVM", "Cantidad de departamentos cargados: ${lista.size}")
        }
    }

    // Opcional: agregar método para refrescar si se modifican los datos
    fun refresh() {
        cargarDepartamentos()
    }
}
