package com.example.crash_monitoring_sdk.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CrashReportEntity::class], version = 1, exportSchema = false)
abstract class CrashDatabase : RoomDatabase() {

    abstract fun crashDao(): CrashDao

    companion object {
        @Volatile
        private var INSTANCE: CrashDatabase? = null

        fun getDatabase(context: Context): CrashDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CrashDatabase::class.java,
                    "cast_monitoring_db"
                )
                    
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}