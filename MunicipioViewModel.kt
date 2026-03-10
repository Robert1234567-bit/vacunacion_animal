package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vacunacion_animal_app.repository.MunicipioRepository
import com.vacunacion_animal_app.data.Municipio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log



class MunicipioViewModel(private val repository: MunicipioRepository) : ViewModel() {
    // Estado que mantiene la lista de municipios
    private val _municipios = MutableStateFlow<List<Municipio>>(emptyList())
    val municipios: StateFlow<List<Municipio>> = _municipios.asStateFlow()

    init {
        cargarMunicipios()
    }

    private fun cargarMunicipios() {
        viewModelScope.launch {
            val lista = repository.obtenerTodosMunicipios()
            _municipios.value = lista
            // Agrega este Log
            Log.d("MunicipiosVM", "Cantidad de Municipios cargados: ${lista.size}")
        }
    }

    // Opcional: agregar método para refrescar si se modifican los datos
    fun refresh() {
        cargarMunicipios()
    }
}
