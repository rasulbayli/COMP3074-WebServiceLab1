package com.example.webservicecontacts.ui

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun ContactApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "contacts",
        modifier = Modifier.fillMaxSize(),
    ) {
        composable("contacts") {
            ContactListScreen { userId -> navController.navigate("details/$userId") }
        }
        composable(
            route = "details/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.IntType }),
        ) { entry ->
            ContactDetailsScreen(
                userId = entry.arguments?.getInt("userId"),
                onBack = { navController.popBackStack() },
            )
        }
    }
}
