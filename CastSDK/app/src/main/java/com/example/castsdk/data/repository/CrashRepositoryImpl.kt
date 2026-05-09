package com.example.crash_monitoring_sdk.data.repository

import com.example.crash_monitoring_sdk.data.local.*
import com.example.crash_monitoring_sdk.data.remote.CrashApiService

class CrashRepositoryImpl(
    private val apiService: CrashApiService,
    private val crashDao: CrashDao
) {
    suspend fun handleReport(apiKey: String, json: String) {
        try {
            val response = apiService.sendReport(apiKey, json)
            if (!response.isSuccessful) {
                saveOffline(json)
            }
        } catch (e: Exception) {
            saveOffline(json)
        }
    }

    private suspend fun saveOffline(json: String) {
        // Atualizado: Usando CrashReportEntity e incluindo o status inicial
        crashDao.insert(CrashReportEntity(jsonPayload = json, status = "PENDING"))
    }

    suspend fun syncReports(apiKey: String) {
        val pending = crashDao.getAllPending()
        pending.forEach { entity ->
            try {
                val response = apiService.sendReport(apiKey, entity.jsonPayload)
                if (response.isSuccessful) {
                    // Opcional: Em vez de deletar, você pode usar o crashDao.update com status "SENT"
                    crashDao.delete(entity) 
                }
            } catch (e: Exception) {
                // Mantém como PENDING no Room
            }
        }
    }
}