package com.example.catatanku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.catatanku.ui.CatatanScreen
import com.example.catatanku.ui.theme.CatatanKuliahTheme // <-- Ini yang benar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatatanKuliahTheme { // <-- Ini juga
                // Langsung panggil CatatanScreen
                CatatanScreen()
            }
        }
    }
}