// File: screens/DetailScreen.kt
package com.example.studycasecompose.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.studycasecompose.Routes

// Tambahkan parameter nim dan nama di sini
@Composable
fun DetailScreen(navController: NavController, nim: String, nama: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Halaman Detail", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        // Tampilkan data dinamis yang diterima melalui parameter
        Text(text = "NIM: $nim", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Nama: $nama", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { navController.navigate(Routes.Daftar.route) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("KEMBALI KE DAFTAR")
        }
    }
}
