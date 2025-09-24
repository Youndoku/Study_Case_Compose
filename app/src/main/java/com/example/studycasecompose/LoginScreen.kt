package com.example.studycasecompose

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen() {
    var username = ""
    var password = ""

    // Sample NIM and Name
    val nim = "23515040xxxx"
    val name = "Sahrur Ramadhan"

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // NIM and Name at the top
            Text("Name : $name", style = MaterialTheme.typography.bodyLarge)
            Text("NIM  : $nim", style = MaterialTheme.typography.bodyLarge)


            Spacer(modifier = Modifier.height(20.dp)) // Spacer between the NIM/Name and login fields

            // Username Field
            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth()
            )

            // Password Field
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            // Login Button
            Button(
                onClick = { /* Handle login logic */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }

            // Register Button (Daftar)
            TextButton(
                onClick = { /* Handle registration logic */ },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Daftar")
            }

            // Forgot Password Link (Optional)
            TextButton(
                onClick = { /* Handle forgot password logic */ },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Forgot Password?")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}
