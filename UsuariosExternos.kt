package com.vacunacion_animal_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import java.util.Date

@Entity(tableName = "usuarios_externos")
data class UsuariosExternos(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    // otros campos
    @ColumnInfo(name = "tipo_vinculo") val tipoVinculo: String? = null,
    val nombre: String,
    val apellido: String,
    @ColumnInfo(name = "tipo_documento") val tipoDocumento: String? = null,
    @ColumnInfo(name = "numero_documento") val numeroDocumento: String? = null,
    val direccion: String? = null,
    val telefono: String,
    @ColumnInfo(name = "correo_electronico") val correoElectronico: String,
    val password: String,
    @ColumnInfo(name = "departamento_id") val departamentoId: Long? = null,
    @ColumnInfo(name = "municipio_id") val municipioId: Long? = null,
    @ColumnInfo(name = "distrito_id") val distritoId: Long? = null,
    val estado: Int = 1,
    @ColumnInfo(name = "created_at") val createdAt: Date? = null,
    @ColumnInfo(name = "updated_at") val updatedAt: Date? = null
)
