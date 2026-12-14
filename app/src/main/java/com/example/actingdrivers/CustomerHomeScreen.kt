
package com.example.actingdrivers

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CustomerHomeScreen(
    onLoginClick: () -> Unit,
    onDriverRegisterClick: () -> Unit
) {
    var location by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            "ACTING DRIVERS",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF356AE6)
        )

        Spacer(Modifier.height(25.dp))

        Text(
            "Your journey,\nour driver.",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(10.dp))

        Text("Book a trusted acting driver for your car.")

        Spacer(Modifier.height(25.dp))

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Enter your location") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = onLoginClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Find a Driver")
        }

        Spacer(Modifier.height(15.dp))

        OutlinedButton(
            onClick = onDriverRegisterClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Join as a Driver")
        }

        Spacer(Modifier.height(30.dp))

        Text(
            "Our Services",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        ServiceItem("🚗  Acting Driver", "Driver for your own car")
        ServiceItem("🛣️  Outstation Driver", "Driver for long-distance trips")
        ServiceItem("⏰  Hourly Driver", "Book by the hour")
    }
}

@Composable
fun ServiceItem(title: String, subtitle: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Color.Gray)
        }
    }
}
