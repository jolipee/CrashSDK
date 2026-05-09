package com.example.castsdk.domain.di // Ajuste o package se precisar

import com.example.crash_monitoring_sdk.data.local.CrashDatabase
import com.example.crash_monitoring_sdk.data.remote.RetrofitClient
import com.example.crash_monitoring_sdk.data.repository.CrashRepositoryImpl
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val sdkModule = module {
    // 1. Provê o Banco de Dados (Room)
    single { CrashDatabase.getDatabase(androidContext()) }

    // 2. Provê o DAO (pega do banco de dados)
    single { get<CrashDatabase>().crashDao() }

    // 3. Provê o ApiService (pega direto do seu RetrofitClient)
    single { RetrofitClient.service }

    // 4. Provê o Repositório (O Koin injeta o ApiService e o Dao automaticamente aqui)
    single { CrashRepositoryImpl(get(), get()) }
}