package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface EstablecimientoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg establecimientos: Establecimiento)

    @Query("SELECT * FROM establecimiento")
    suspend fun getAll(): List<Establecimiento>

    @Query("SELECT COUNT(*) FROM establecimiento")
    suspend fun count(): Int
}
