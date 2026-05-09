package com.example.castsdk.data.local // Certifique-se de que o package bate com suas pastas

import androidx.room.*

@Dao
interface CrashDao {
    // Agora usando o nome correto: CrashReportEntity
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: CrashReportEntity)

    // Ajustado para filtrar apenas os que o status é 'PENDING'
    @Query("SELECT * FROM crash_reports WHERE status = 'PENDING'")
    suspend fun getAllPending(): List<CrashReportEntity>

    // Caso precise atualizar o status de PENDING para SENT
    @Update
    suspend fun update(entity: CrashReportEntity)

    @Delete
    suspend fun delete(entity: CrashReportEntity)
}