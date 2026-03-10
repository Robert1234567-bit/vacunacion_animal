package com.vacunacion_animal_app.repository

import com.vacunacion_animal_app.data.UsuariosExternos
import com.vacunacion_animal_app.data.UsuariosExternosDao
import kotlinx.coroutines.flow.Flow

class UsuariosExternosRepository(private val dao: UsuariosExternosDao) {

    val todosUsuarios: Flow<List<UsuariosExternos>> = dao.getAllUsuariosExternos()

    suspend fun agregarUsuario(usuario: UsuariosExternos) {
        // Aquí puedes hacer el hashing antes de insertar
        val usuarioConHash = usuario.copy(password = sha256(usuario.password))
        dao.insertUsuario(usuarioConHash)
    }

    fun buscarUsuarios(nombreOCorreo: String): Flow<List<UsuariosExternos>> {
        return dao.searchUsuarios(nombreOCorreo)
    }

    // Agrega la función si no la tienes
    fun sha256(input: String): String {
        val md = java.security.MessageDigest.getInstance("SHA-256")
        val digest = md.digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }
}

