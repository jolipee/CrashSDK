package com.example.castsdk

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.crash_monitoring_sdk.CrashSDK
import com.example.crash_monitoring_sdk.R
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        CrashSDK.init(this, "CHAVE_DA_CAST_2026")

        val btnTest = findViewById<Button>(R.id.btn_crash_test)

        btnTest.setOnClickListener {
            val testReport = "{\"eventType\": \"CRASH\", \"message\": \"Teste de persistência local\"}"

            lifecycleScope.launch {
                CrashSDK.sendTestReport(testReport)
            }
        }
    }
}