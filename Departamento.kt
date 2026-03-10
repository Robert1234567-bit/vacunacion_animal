package com.vacunacion_animal_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "departamento")
data class Departamento(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val code_depar: String,
    val nomb_depar: String,
    val fini_depar: String,
    val ffin_depar: String?,
    val comen_depar: String?,
    val esta_depar: Boolean,
    val created_at: String?,
    val updated_at: String?
)