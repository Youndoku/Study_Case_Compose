package com.example.studycasecompose

import ads_mobile_sdk.h4
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun RegistrationScreen() {
    var firstName = ""
    var lastName = ""
    var username = ""
    var email = ""
    var password = ""
    var identityField1 = ""
    var identityField2 = ""
    var identityField3 = ""

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Register", style = MaterialTheme.typography.headlineMedium)

            // First Name
            TextField(
                value = firstName,
                onValueChange = { firstName = it },
                label = { Text("First Name") },
                modifier = Modifier.fillMaxWidth()
            )

            // Last Name
            TextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth()
            )

            // Username
            TextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username") },
                modifier = Modifier.fillMaxWidth()
            )

            // Email
            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            // Password
            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            // Identity Fields
            TextField(
                value = identityField1,
                onValueChange = { identityField1 = it },
                label = { Text("Address") },
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = identityField2,
                onValueChange = { identityField2 = it },
                label = { Text("Phone Number") },
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = identityField3,
                onValueChange = { identityField3 = it },
                label = { Text("School") },
                modifier = Modifier.fillMaxWidth()
            )

            // Save Button
            Button(
                onClick = { /* Handle save logic */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen()
}
