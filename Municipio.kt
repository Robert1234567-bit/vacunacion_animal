package com.vacunacion_animal_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "municipio")
data class Municipio(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val departamento_id: Long,
    val code_munic: String,
    val nomb_munic: String,
    val fini_munic: String,
    val ffin_munic: String?,
    val comen_munic: String?,
    val esta_munic: Boolean,
    val created_at: String?,
    val updated_at: String?
)