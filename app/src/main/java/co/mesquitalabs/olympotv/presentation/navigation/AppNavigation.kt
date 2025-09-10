package co.mesquitalabs.olympotv.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import co.mesquitalabs.olympotv.presentation.ui.HomeScreen
import co.mesquitalabs.olympotv.presentation.ui.Introduction

@Composable
fun AppNavigation(modifier: Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "introduction"
    ) {
        composable("introduction") {
            Introduction(
                onNavigateToHome = {
                    navController.navigate("home") {
                        // Remove a tela de welcome da pilha
                        // para que o usuário não volte pra ela
                        popUpTo("introduction") { inclusive = true }
                    }
               },
                modifier = modifier
            )
        }

        composable("home") {
            HomeScreen()
        }
    }
}
