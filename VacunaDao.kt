package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete

@Dao
interface VacunaDao {
    @Insert
    suspend fun insert(vacuna: Vacuna): Long

    @Update
    suspend fun update(vacuna: Vacuna)

    @Delete
    suspend fun delete(vacuna: Vacuna)

    @Query("SELECT * FROM vacunas WHERE id = :id")
    suspend fun getVacunaById(id: Long): Vacuna?

    @Query("SELECT * FROM vacunas")
    suspend fun getAllVacunas(): List<Vacuna>
}
