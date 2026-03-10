package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DepartamentoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg departamentos: Departamento)

    @Query("SELECT * FROM departamento")
    suspend fun getAll(): List<Departamento>

    @Query("SELECT COUNT(*) FROM departamento")
    suspend fun count(): Int
}
