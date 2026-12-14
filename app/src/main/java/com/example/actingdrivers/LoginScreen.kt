
package com.example.actingdrivers

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onBackClick: () -> Unit
) {

    var userType by remember { mutableStateOf("Customer") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        TextButton(onClick = onBackClick) {
            Text("← Back to Home")
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "ACTING DRIVERS",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(30.dp))

        Text(
            "Welcome Back!",
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Login to continue")

        Spacer(Modifier.height(24.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            FilterChip(
                selected = userType == "Customer",
                onClick = { userType = "Customer" },
                label = { Text("Customer") }
            )

            FilterChip(
                selected = userType == "Driver",
                onClick = { userType = "Driver" },
                label = { Text("Driver") }
            )
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                message = if (
                    phone.isNotBlank() &&
                    password.isNotBlank()
                ) {
                    "$userType login demo. Firebase login is not connected."
                } else {
                    "Please enter phone and password."
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Login")
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = message,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
