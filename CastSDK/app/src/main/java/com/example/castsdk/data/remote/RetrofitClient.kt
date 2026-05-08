package com.example.crash_monitoring_sdk.data.remote


import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit


object RetrofitClient {
    private const val BASE_URL = "https://api.castgroup.com.br/"

    // Configuração do JSON para ignorar campos desconhecidos (evita erros se a API mudar)
    private val json = Json { ignoreUnknownKeys = true }

    val service: CrashApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(CrashApiService::class.java)
    }
}