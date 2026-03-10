package com.vacunacion_animal_app.repository

import com.vacunacion_animal_app.data.Municipio
import com.vacunacion_animal_app.data.MunicipioDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch



class MunicipioRepository(private val municipioDao: MunicipioDao) {

    suspend fun insertarMunicipios(vararg municipios: Municipio) {
        municipioDao.insertAll(*municipios)
    }

    suspend fun obtenerTodosMunicipios(): List<Municipio> {
        return municipioDao.getAll()
    }

    fun cargarDatosInicialesMuni() {
        CoroutineScope(Dispatchers.IO).launch {
            val conteo = municipioDao.count()
            if (conteo == 0) {
                val municipios = listOf(
                    // Aquí debes agregar los datos que quieres inicializar, por ejemplo:
                    Municipio(0, 1, "01", "Ahuachapán Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:14", "2024-07-19 20:22:14"),
                    Municipio(0, 1, "02", "Ahuachapán Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:15", "2024-07-19 20:22:15"),
                    Municipio(0, 1, "03", "Ahuachapán Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:16", "2024-07-19 20:22:16"),
                    Municipio(0, 2, "01", "Santa Ana Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:17", "2024-07-19 20:22:17"),
                    Municipio(0, 2, "02", "Santa Ana Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:18", "2024-07-19 20:22:18"),
                    Municipio(0, 2, "03", "Santa Ana Este", "2024-01-01", null, null, true, "2024-07-19 20:22:19", "2024-07-19 20:22:19"),
                    Municipio(0, 2, "04", "Santa Ana Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:20", "2024-07-19 20:22:20"),
                    Municipio(0, 3, "01", "Sonsonate Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:21", "2024-07-19 20:22:21"),
                    Municipio(0, 3, "02", "Sonsonate Este", "2024-01-01", null, null, true, "2024-07-19 20:22:22", "2024-07-19 20:22:22"),
                    Municipio(0, 3, "03", "Sonsonate Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:23", "2024-07-19 20:22:23"),
                    Municipio(0, 3, "04", "Sonsonate Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:24", "2024-07-19 20:22:24"),
                    Municipio(0, 4, "01", "La Libertad Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:25", "2024-07-19 20:22:25"),
                    Municipio(0, 4, "02", "La Libertad Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:26", "2024-07-19 20:22:26"),
                    Municipio(0, 4, "03", "La Libertad Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:27", "2024-07-19 20:22:27"),
                    Municipio(0, 4, "04", "La Libertad Este", "2024-01-01", null, null, true, "2024-07-19 20:22:28", "2024-07-19 20:22:28"),
                    Municipio(0, 4, "05", "La Libertad Costa", "2024-01-01", null, null, true, "2024-07-19 20:22:29", "2024-07-19 20:22:29"),
                    Municipio(0, 4, "06", "La Libertad Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:30", "2024-07-19 20:22:30"),
                    Municipio(0, 5, "01", "San Salvador Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:31", "2024-07-19 20:22:31"),
                    Municipio(0, 5, "02", "San Salvador Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:32", "2024-07-19 20:22:32"),
                    Municipio(0, 5, "03", "San Salvador Este", "2024-01-01", null, null, true, "2024-07-19 20:22:33", "2024-07-19 20:22:33"),
                    Municipio(0, 5, "04", "San Salvador Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:34", "2024-07-19 20:22:34"),
                    Municipio(0, 5, "05", "San Salvador Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:35", "2024-07-19 20:22:35"),
                    Municipio(0, 6, "01", "Chalatenango Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:36", "2024-07-19 20:22:36"),
                    Municipio(0, 6, "02", "Chalatenango Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:37", "2024-07-19 20:22:37"),
                    Municipio(0, 6, "03", "Chalatenango Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:38", "2024-07-19 20:22:38"),
                    Municipio(0, 7, "01", "Cuscatlán Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:39", "2024-07-19 20:22:39"),
                    Municipio(0, 7, "02", "Cuscatlán Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:40", "2024-07-19 20:22:40"),
                    Municipio(0, 8, "01", "Cabañas Este", "2024-01-01", null, null, true, "2024-07-19 20:22:41", "2024-07-19 20:22:41"),
                    Municipio(0, 8, "02", "Cabañas Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:42", "2024-07-19 20:22:42"),
                    Municipio(0, 9, "01", "La Paz Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:43", "2024-07-19 20:22:43"),
                    Municipio(0, 9, "02", "La Paz Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:44", "2024-07-19 20:22:44"),
                    Municipio(0, 9, "03", "La Paz Este", "2024-01-01", null, null, true, "2024-07-19 20:22:45", "2024-07-19 20:22:45"),
                    Municipio(0, 10, "01", "San Vicente Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:46", "2024-07-19 20:22:46"),
                    Municipio(0, 10, "02", "San Vicente Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:47", "2024-07-19 20:22:47"),
                    Municipio(0, 11, "01", "Usulután Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:48", "2024-07-19 20:22:48"),
                    Municipio(0, 11, "02", "Usulután Este", "2024-01-01", null, null, true, "2024-07-19 20:22:49", "2024-07-19 20:22:49"),
                    Municipio(0, 11, "03", "Usulután Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:50", "2024-07-19 20:22:50"),
                    Municipio(0, 12, "01", "San Miguel Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:51", "2024-07-19 20:22:51"),
                    Municipio(0, 12, "02", "San Miguel Centro", "2024-01-01", null, null, true, "2024-07-19 20:22:52", "2024-07-19 20:22:52"),
                    Municipio(0, 12, "03", "San Miguel Oeste", "2024-01-01", null, null, true, "2024-07-19 20:22:53", "2024-07-19 20:22:53"),
                    Municipio(0, 13, "01", "Morazán Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:54", "2024-07-19 20:22:54"),
                    Municipio(0, 13, "02", "Morazán Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:55", "2024-07-19 20:22:55"),
                    Municipio(0, 14, "01", "La Unión Norte", "2024-01-01", null, null, true, "2024-07-19 20:22:56", "2024-07-19 20:22:56"),
                    Municipio(0, 14, "02", "La Unión Sur", "2024-01-01", null, null, true, "2024-07-19 20:22:57", "2024-07-19 20:22:57")
                // Añade más municipios aquí según tu dump.
                )
                municipioDao.insertAll(*municipios.toTypedArray())
            }
        }
    }
}
