package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete

@Dao
interface AnimalesDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnimales(animales: Animales)

    @Update
    suspend fun updateAnimales(animales: Animales)

    @Delete
    suspend fun deleteAnimales(animales: Animales)

    @Query("SELECT * FROM animales WHERE id = :id")
    suspend fun getAnimalesById(id: Long): Animales?

    @Query("SELECT * FROM animales")
    suspend fun getAllAnimales(): List<Animales>

    @Query("SELECT * FROM animales WHERE usuario_externo_id = :userExternoId")
    suspend fun getAnimalesPorUsuario(userExternoId: Long): List<Animales>
}
