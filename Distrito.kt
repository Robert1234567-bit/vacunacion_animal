package com.vacunacion_animal_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "distrito")
data class Distrito(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val municipio_id: Long,
    val code_dist: String,
    val nomb_dist: String,
    val fini_dist: String,
    val ffin_dist: String?,
    val comen_dist: String?,
    val esta_dist: Boolean,
    val created_at: String?,
    val updated_at: String?
)
