package com.vacunacion_animal_app.repository

import com.vacunacion_animal_app.data.Animales
import com.vacunacion_animal_app.data.AnimalesDao
import kotlinx.coroutines.flow.Flow

class AnimalesRepository(private val animalesDao: AnimalesDao) {

    suspend fun addAnimales(animales: Animales) {
        animalesDao.insertAnimales(animales)
    }

    suspend fun updateAnimales(animales: Animales) {
        animalesDao.updateAnimales(animales)
    }

    suspend fun deleteAnimales(animales: Animales) {
        animalesDao.deleteAnimales(animales)
    }

    suspend fun getAnimalesById(id: Long): Animales? {
        return animalesDao.getAnimalesById(id)
    }

    suspend fun getAllAnimales(): List<Animales> {
        return animalesDao.getAllAnimales()
    }

    suspend fun getAnimalesPorUsuario(userExternoId: Long): List<Animales> {
        return animalesDao.getAnimalesPorUsuario(userExternoId)
    }
}
