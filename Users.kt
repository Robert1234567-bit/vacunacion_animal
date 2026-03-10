package com.vacunacion_animal_app.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Long,
    val name: String?,                    // nullable por DEFAULT NULL
    val email: String,
    @ColumnInfo(name = "email_verified_at") val emailVerifiedAt: String?, // puedes usar Date si prefieres
    val password: String,
    @ColumnInfo(name = "remember_token") val rememberToken: String?,
    @ColumnInfo(name = "created_at") val createdAt: Date? = null,
    @ColumnInfo(name = "updated_at") val updatedAt: Date? = null,
    @ColumnInfo(name = "tusuario_id") val tusuarioId: Long,
    @ColumnInfo(name = "empleado_id") val empleadoId: Long,
    @ColumnInfo(name = "fini_user") val finiUser: String?, // fechas como String o Date
    @ColumnInfo(name = "ffin_user") val ffinUser: String?,
    @ColumnInfo(name = "come_user") val comeUser: String?,
    @ColumnInfo(name = "esta_user") val estaUser: Int // tinyint(1), mejor como Int
)
