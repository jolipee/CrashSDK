package com.example.crash_monitoring_sdk.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crash_reports")
data class CrashEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jsonPayload: String, // Aqui você salva o JSON da página 6 como String [cite: 16, 97]
    val timestamp: Long = System.currentTimeMillis()
)