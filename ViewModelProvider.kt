package com.vacunacion_animal_app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.vacunacion_animal_app.data.AppDataBase
import com.vacunacion_animal_app.repository.UserRepository

class ViewModelProvider(private val database: AppDataBase) {
    fun provideUsuarioViewModel(): UsuarioViewModel {
        val repo = UserRepository(database.usuarioDao())
        return UsuarioViewModel(repo)
    }
}
