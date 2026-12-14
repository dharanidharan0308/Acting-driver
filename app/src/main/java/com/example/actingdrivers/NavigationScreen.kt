package com.example.actingdrivers

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            CustomerHomeScreen(
                onLoginClick = {
                    navController.navigate("login")
                },
                onDriverRegisterClick = {
                    navController.navigate("register")
                }
            )
        }

        composable("login") {
            LoginScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable("register") {
            DriverRegistrationScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
