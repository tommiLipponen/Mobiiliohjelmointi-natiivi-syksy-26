package com.example.scaffold.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// NavHost määrittelee sovelluksen kolme navigoitavaa näkymää
@Composable
fun ScaffoldApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable(route = "home") {
            MainScreen(navController)
        }
        composable(route = "info") {
            InfoScreen(navController)
        }
        composable(route = "settings") {
            SettingsScreen(navController)
        }
    }
}
