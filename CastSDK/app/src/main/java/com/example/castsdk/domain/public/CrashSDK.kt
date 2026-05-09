package com.example.crash_monitoring_sdk

import android.content.Context
import com.example.castsdk.domain.di.sdkModule // Importe o módulo que criamos
import com.example.crash_monitoring_sdk.data.repository.CrashRepositoryImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.context.startKoin

// Adicionamos o KoinComponent para o SDK conseguir "puxar" as injeções
object CrashSDK : KoinComponent {

    // O Koin descobre sozinho como criar o repositório graças ao SdkModule!
    private val repository: CrashRepositoryImpl by inject()

    fun init(context: Context, apiKey: String) {
        // Inicializa o Koin
        startKoin {
            androidContext(context)
            modules(sdkModule)
        }

        // Lógica de ENVIAR NA PRÓXIMA SESSÃO
        CoroutineScope(Dispatchers.IO).launch {
            repository.syncReports(apiKey)
        }
    }

    fun sendTestReport(json: String) {
        CoroutineScope(Dispatchers.IO).launch {
            repository.handleReport("CHAVE_DA_CAST_2026", json)
        }
    }
}