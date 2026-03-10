package com.vacunacion_animal_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import java.util.Date


// Vacuna Enums
enum class Vacunacion {
    sí, no, pendiente
}

enum class VacunadoAnteriormente {
    sí, no
}

enum class TipoVacuna {
    campaña, programa_regular
}
@Entity(tableName = "vacunas")
data class Vacuna(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "usuario_externo_id") val usuarioExternoId: Long?,
    @ColumnInfo(name = "id_animal") val idAnimal: Long,
    val vacunacion: Vacunacion,                            // enum: 'sí', 'no', 'Pendiente'
    val fecha_vacunacion: String,                           // puedes usar String o Date
    @ColumnInfo(name = "id_propietario") val idPropietario: Long?,
    @ColumnInfo(name = "edad_animal") val edadAnimal: String?,
    val vacunadoAnteriormente: VacunadoAnteriormente,    // enum: 'si', 'no'
    val tipo_vac: TipoVacuna,                              // enum: 'campaña', 'programa regular'
    @ColumnInfo(name = "created_at") val createdAt: Date? = null,
    @ColumnInfo(name = "updated_at") val updatedAt: Date? = null,
    )