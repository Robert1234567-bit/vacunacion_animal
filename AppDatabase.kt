package com.vacunacion_animal_app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [Usuario::class, User::class, Departamento::class, Municipio::class, Distrito::class, Establecimiento::class, UsuariosExternos::class, Animales::class, Vacuna::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class AppDataBase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao

    abstract fun usersDao(): UsersDao
    abstract fun departamentoDao(): DepartamentoDao
    abstract fun municipioDao(): MunicipioDao
    abstract fun distritoDao(): DistritoDao
    abstract fun establecimientoDao(): EstablecimientoDao
    abstract fun usuariosExternosDao(): UsuariosExternosDao
    abstract fun animalesDao(): AnimalesDao
    abstract fun vacunaDao(): VacunaDao


    companion object {
        @Volatile private var INSTANCE: AppDataBase? = null

        fun getDatabase(context: Context): AppDataBase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    "vacunacion_db"
                )
                    //.fallbackToDestructiveMigration() // Añádelo aquí
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Aquí necesitas acceder a DAO o repository para cargar los datos
                            // Pero en este contexto no tienes acceso directo a DAO o repository
                            // La mejor opción: inicializar y llamar desde la actividad principal
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


