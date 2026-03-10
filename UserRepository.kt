package com.vacunacion_animal_app.repository

import com.vacunacion_animal_app.data.Usuario
import com.vacunacion_animal_app.data.UsuarioDao

class UserRepository(private val usuarioDao: UsuarioDao) {

    private fun sha256(input: String): String {
        val md = java.security.MessageDigest.getInstance("SHA-256")
        val digest = md.digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { "%02x".format(it) }
    }

    suspend fun registrarUsuario(nombre: String, contrasena: String): Boolean {
        val usuarioExistente = usuarioDao.obtenerUsuarioPorNombre(nombre)
        val contrasenaHasheada = sha256(contrasena)
        return if (usuarioExistente == null) {
            usuarioDao.insertarUsuario(Usuario(nombreUsuario = nombre, contrasena = contrasenaHasheada))
            true // éxito
        } else {
            false // ya existe
        }
    }

    suspend fun verificarAcceso(nombre: String, contrasena: String): Boolean {
        val usuario = usuarioDao.obtenerUsuarioPorNombre(nombre) ?: return false
        val contrasenaHasheada = sha256(contrasena)
        return usuario.contrasena == contrasenaHasheada
    }

    suspend fun obtenerUsuarioPorNombre(nombre: String): Usuario? {
        return usuarioDao.obtenerUsuarioPorNombre(nombre)
    }
}


