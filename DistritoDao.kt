package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DistritoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg distritos: Distrito)

    @Query("SELECT * FROM distrito")
    suspend fun getAll(): List<Distrito>

    @Query("SELECT COUNT(*) FROM distrito")
    suspend fun count(): Int
}