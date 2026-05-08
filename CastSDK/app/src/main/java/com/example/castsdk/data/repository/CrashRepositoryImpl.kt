package com.example.crash_monitoring_sdk.data.repository

import com.example.crash_monitoring_sdk.data.local.*
import com.example.crash_monitoring_sdk.data.remote.CrashApiService

class CrashRepositoryImpl(
    private val apiService: CrashApiService,
    private val crashDao: CrashDao
) {
    // Tenta enviar. Se falhar (sem internet), salva no Room [cite: 158, 190]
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
        crashDao.insert(CrashEntity(jsonPayload = json))
    }

    // Valida envio e retry automático na próxima sessão [cite: 36, 163]
    suspend fun syncReports(apiKey: String) {
        val pending = crashDao.getAllPending()
        pending.forEach { entity ->
            try {
                val response = apiService.sendReport(apiKey, entity.jsonPayload)
                if (response.isSuccessful) {
                    crashDao.delete(entity) // Se enviou, remove da fila offline [cite: 167]
                }
            } catch (e: Exception) {
                // Se falhar de novo, mantém no Room para a próxima tentativa
            }
        }
    }
}