package com.vacunacion_animal_app.repository

import com.vacunacion_animal_app.data.Departamento
import com.vacunacion_animal_app.data.DepartamentoDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class DepartamentoRepository(private val departamentoDao: DepartamentoDao) {

    suspend fun insertarDepartamento(departamento: Departamento) {
        departamentoDao.insertAll(departamento)
    }

    suspend fun obtenerTodosDepartamentos(): List<Departamento> {
        return departamentoDao.getAll()
    }

    // Función para poblar datos iniciales solo si está vacío
    fun cargarDatosInicialesDepar() {
        CoroutineScope(Dispatchers.IO).launch {
            // Verifica si ya hay datos en la tabla
            val conteo = departamentoDao.count()
            if (conteo == 0) {
                // Solo cargar si no hay datos
                val departamentos = listOf(
                    Departamento(0, "01", "Ahuachapán", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "02", "Santa Ana", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "03", "Sonsonate", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "04", "La Libertad", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "05", "San Salvador", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "06", "Chalatenango", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "07", "Cuscatlán", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "08", "Cabañas", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "09", "La Paz", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-10-07 19:23:48"),
                    Departamento(0, "10", "San Vicente", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "11", "Usulután", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "12", "San Miguel", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "13", "Morazán", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    Departamento(0, "14", "La Unión", "2024-01-01", null, null, true, "2024-07-19 20:21:53", "2024-07-19 20:21:53"),
                    // Agrega más departamentos aquí...
                )
                departamentoDao.insertAll(*departamentos.toTypedArray())
            }
        }
    }
}
