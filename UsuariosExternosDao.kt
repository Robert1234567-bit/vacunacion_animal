package com.vacunacion_animal_app.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Insert
import kotlinx.coroutines.flow.Flow

@Dao
interface UsuariosExternosDao {

    @Query("SELECT * FROM usuarios_externos")
    fun getAllUsuariosExternos(): Flow<List<UsuariosExternos>>

    @Insert
    suspend fun insertUsuario(usuario: UsuariosExternos)

    // Opcional: buscar por nombre o correo
    @Query("SELECT * FROM usuarios_externos WHERE nombre LIKE '%' || :buscar || '%' OR correo_electronico LIKE '%' || :buscar || '%'")
    fun searchUsuarios(buscar: String): Flow<List<UsuariosExternos>>

}
