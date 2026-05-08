package com.example.crash_monitoring_sdk.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// 1. Definimos a entidade que o banco vai usar e a versão
@Database(entities = [CrashEntity::class], version = 1, exportSchema = false)
abstract class CrashDatabase : RoomDatabase() {

    // 2. O Room usa esta função para ligar os comandos SQL (DAO) ao banco
    abstract fun crashDao(): CrashDao

    companion object {
        @Volatile
        private var INSTANCE: CrashDatabase? = null

        // 3. Padrão Singleton para garantir que só exista uma instância do banco aberta
        fun getDatabase(context: Context): CrashDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CrashDatabase::class.java,
                    "cast_monitoring_db" // Nome do ficheiro que será criado no telemóvel
                )
                    // Caso queira que o banco apague os dados se mudar a versão sem migração:
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}