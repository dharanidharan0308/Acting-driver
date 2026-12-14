package com.example.actingdrivers

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Driver(
    val name: String,
    val experience: String,
    val area: String,
    val phone: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ActingDriversApp()
            }
        }
    }
}

@Composable
fun ActingDriversApp() {
    val drivers = remember {
        listOf(
            Driver("Arun Kumar", "5 years", "Erode", "Contact after booking"),
            Driver("Suresh", "3 years", "Perundurai", "Contact after booking"),
            Driver("Karthik", "7 years", "Gobichettipalayam", "Contact after booking")
        )
    }

    var selectedTab by remember { mutableStateOf("Customer") }
    var customerName by remember { mutableStateOf("") }
    var bookingMessage by remember { mutableStateOf("") }
    var driverName by remember { mutableStateOf("") }
    var driverPhone by remember { mutableStateOf("") }
    var driverArea by remember { mutableStateOf("") }
    var driverExperience by remember { mutableStateOf("") }
    var driverRegistered by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Acting Drivers", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                "Find a driver when you need one.",
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = selectedTab == "Customer",
                    onClick = { selectedTab = "Customer" },
                    label = { Text("Customer") }
                )
                FilterChip(
                    selected = selectedTab == "Driver",
                    onClick = { selectedTab = "Driver" },
                    label = { Text("Driver") }
                )
            }
            Spacer(Modifier.height(16.dp))

            if (selectedTab == "Customer") {
                CustomerScreen(
                    customerName = customerName,
                    onCustomerNameChange = { customerName = it },
                    drivers = drivers,
                    bookingMessage = bookingMessage,
                    onBook = { driver ->
                        bookingMessage = "Booking request sent to ${driver.name}. This is a demo."
                    }
                )
            } else {
                DriverScreen(
                    name = driverName,
                    onNameChange = { driverName = it },
                    phone = driverPhone,
                    onPhoneChange = { driverPhone = it },
                    area = driverArea,
                    onAreaChange = { driverArea = it },
                    experience = driverExperience,
                    onExperienceChange = { driverExperience = it },
                    registered = driverRegistered,
                    onRegister = { driverRegistered = true }
                )
            }
        }
    }
}

@Composable
fun CustomerScreen(
    customerName: String,
    onCustomerNameChange: (String) -> Unit,
    drivers: List<Driver>,
    bookingMessage: String,
    onBook: (Driver) -> Unit
) {
    OutlinedTextField(
        value = customerName,
        onValueChange = onCustomerNameChange,
        label = { Text("Your name") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
    Spacer(Modifier.height(12.dp))
    Text("Available demo drivers", style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(8.dp))

    LazyColumn(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(drivers) { driver ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(driver.name, style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold)
                    Text("Experience: ${driver.experience}")
                    Text("Area: ${driver.area}")
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { onBook(driver) },
                        enabled = customerName.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Request booking")
                    }
                }
            }
        }
    }

    if (bookingMessage.isNotBlank()) {
        Spacer(Modifier.height(8.dp))
        Text(bookingMessage, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun DriverScreen(
    name: String,
    onNameChange: (String) -> Unit,
    phone: String,
    onPhoneChange: (String) -> Unit,
    area: String,
    onAreaChange: (String) -> Unit,
    experience: String,
    onExperienceChange: (String) -> Unit,
    registered: Boolean,
    onRegister: () -> Unit
) {
    Text("Driver registration (demo)", style = MaterialTheme.typography.titleMedium)
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(name, onNameChange, label = { Text("Full name") },
        modifier = Modifier.fillMaxWidth(), singleLine = true)
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(phone, onPhoneChange, label = { Text("Phone number") },
        modifier = Modifier.fillMaxWidth(), singleLine = true)
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(area, onAreaChange, label = { Text("Your area / city") },
        modifier = Modifier.fillMaxWidth(), singleLine = true)
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(experience, onExperienceChange, label = { Text("Driving experience") },
        modifier = Modifier.fillMaxWidth(), singleLine = true)
    Spacer(Modifier.height(12.dp))
    Button(
        onClick = onRegister,
        enabled = name.isNotBlank() && phone.isNotBlank() &&
            area.isNotBlank() && experience.isNotBlank(),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Register as driver")
    }
    if (registered) {
        Spacer(Modifier.height(8.dp))
        Text("Demo registration completed. Data is not saved to a server.",
            color = MaterialTheme.colorScheme.primary)
    }
}
