package com.vacunacion_animal_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "establecimiento")
data class Establecimiento(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val direccion_id: Long,
    val sibasi_id: Long,
    val distrito_id: Long,
    val code_estab: String,
    val nomb_estab: String,
    val tele_estab: String?,
    val direccion_estab: String,
    val lati_estab: Double?,
    val long_estab: Double?,
    val fini_estab: String,
    val ffin_estab: String?,
    val comen_estab: String?,
    val esta_estab: Boolean,
    val created_at: String?,
    val updated_at: String?
)
