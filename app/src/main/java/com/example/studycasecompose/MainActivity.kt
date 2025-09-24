package com.example.studycasecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.example.studycasecompose.ui.theme.StudyCaseComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudyCaseComposeTheme {
                // Memilih halaman yang akan ditampilkan
                RegistrationScreen() // Ganti dengan LoginScreen() untuk menampilkan halaman login
            }
        }
    }
}
