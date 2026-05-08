package com.example.crash_monitoring_sdk.data.local

import androidx.room.*

@Dao
interface CrashDao {
    @Insert
    suspend fun insert(entity: CrashEntity)

    @Query("SELECT * FROM crash_reports")
    suspend fun getAllPending(): List<CrashEntity>

    @Delete
    suspend fun delete(entity: CrashEntity)
}