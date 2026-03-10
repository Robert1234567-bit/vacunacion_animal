package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface UsersDao {

    // Insertar un usuario
    @Insert
    suspend fun insertUser(user: User): Long

    // Actualizar un usuario existente
    @Update
    suspend fun updateUser(user: User): Int

    // Obtener un usuario por ID
    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Long): User?

    // Obtener todos los usuarios
    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>

    // Otros métodos útiles: eliminar, buscar por email, etc.
    @Query("DELETE FROM users WHERE id = :id")
    suspend fun deleteUserById(id: Long): Int

}

