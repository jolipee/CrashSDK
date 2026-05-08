package com.example.crash_monitoring_sdk

import android.content.Context
import com.example.crash_monitoring_sdk.data.local.CrashDatabase
import com.example.crash_monitoring_sdk.data.remote.RetrofitClient
import com.example.crash_monitoring_sdk.data.repository.CrashRepositoryImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object CrashSDK {

    fun sendTestReport(json: String) {
        // Usamos o repository para decidir se envia via Retrofit ou salva no Room [cite: 56, 161]
        CoroutineScope(Dispatchers.IO).launch {
            repository?.handleReport("CHAVE_DA_CAST_2026", json)
        }
    }

    private var repository: CrashRepositoryImpl? = null

    fun init(context: Context, apiKey: String) {
        // Inicializa o banco de dados local (Room) [cite: 91]
        val database = CrashDatabase.getDatabase(context)
        val dao = database.crashDao()

        // Inicializa o serviço de rede (Retrofit) [cite: 92]
        val apiService = RetrofitClient.service

        // Instancia o repositório que controla a lógica de envio [cite: 55, 89]
        repository = CrashRepositoryImpl(apiService, dao)

        // Lógica de ENVIAR NA PRÓXIMA SESSÃO
        // Sempre que o SDK inicia, ele verifica o Room e tenta reenviar o que ficou pendente
        CoroutineScope(Dispatchers.IO).launch {
            repository?.syncReports(apiKey)
        }
    }
}