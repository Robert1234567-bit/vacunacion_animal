package com.vacunacion_animal_app.repository

import com.vacunacion_animal_app.data.Vacuna
import com.vacunacion_animal_app.data.VacunaDao
import kotlinx.coroutines.flow.Flow

class VacunaRepository(private val vacunaDao: VacunaDao) {
    suspend fun insertVacuna(vacuna: Vacuna): Long = vacunaDao.insert(vacuna)
    suspend fun updateVacuna(vacuna: Vacuna) = vacunaDao.update(vacuna)
    suspend fun deleteVacuna(vacuna: Vacuna) = vacunaDao.delete(vacuna)
    suspend fun getVacunaById(id: Long): Vacuna? = vacunaDao.getVacunaById(id)
    suspend fun getAllVacunas(): List<Vacuna> = vacunaDao.getAllVacunas()
}