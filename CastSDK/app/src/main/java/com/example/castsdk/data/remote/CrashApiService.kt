package com.example.crash_monitoring_sdk.data.remote

import retrofit2.Response
import retrofit2.http.*

interface CrashApiService {
    @POST("v1/report") // Endpoint fictício para a IA da CAST [cite: 12, 70]
    suspend fun sendReport(
        @Header("X-Api-Key") apiKey: String, // Chave de autenticação [cite: 25, 77]
        @Body payload: String
    ): Response<Unit>
}