package com.example.castsdk.data.local // Ajuste o package conforme sua pasta

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crash_reports")
data class CrashReportEntity( // Mudamos de CrashEntity para CrashReportEntity
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jsonPayload: String, 
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "PENDING" // Adicionado para a task "Adicionar status (PENDING/SENT)"
)