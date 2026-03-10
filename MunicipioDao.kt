package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MunicipioDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg municipios: Municipio)

    @Query("SELECT * FROM municipio")
    suspend fun getAll(): List<Municipio>

    @Query("SELECT COUNT(*) FROM municipio")
    suspend fun count(): Int
}
