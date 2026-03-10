package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vacunacion_animal_app.repository.DistritoRepository
import com.vacunacion_animal_app.data.Distrito
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log


class DistritoViewModel(private val repository: DistritoRepository) : ViewModel() {
    // Estado que mantiene la lista de distritos
    private val _distritos = MutableStateFlow<List<Distrito>>(emptyList())
    val distritos: StateFlow<List<Distrito>> = _distritos.asStateFlow()

    init {
        cargarDistritos()
    }

    private fun cargarDistritos() {
        viewModelScope.launch {
            val lista = repository.obtenerTodosDistritos()
            _distritos.value = lista
            // Agrega este Log
            Log.d("DistritosVM", "Cantidad de distritos cargados: ${lista.size}")
        }
    }

    // Opcional: agregar método para refrescar si se modifican los datos
    fun refresh() {
        cargarDistritos()
    }

}