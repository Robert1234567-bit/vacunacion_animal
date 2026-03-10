package com.vacunacion_animal_app.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

//Animales Enums
enum class Sexo {
    M, F
}

enum class TipoAnimal {
    perro, gato
}

// Después, la clase principal
@Entity(tableName = "animales")
data class Animales(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "nombre_animal") val nombreAnimal: String,
    val sexo: Sexo,
    @ColumnInfo(name = "tipo_animal") val tipoAnimal: TipoAnimal,
    @ColumnInfo(name = "id_propietario") val idPropietario: Long?,
    @ColumnInfo(name = "estado_animal") val estadoAnimal: String,
    @ColumnInfo(name = "created_at") val createdAt: Date? = null,
    @ColumnInfo(name = "updated_at") val updatedAt: Date? = null,
    @ColumnInfo(name = "usuario_externo_id") val usuarioExternoId: Long?
)