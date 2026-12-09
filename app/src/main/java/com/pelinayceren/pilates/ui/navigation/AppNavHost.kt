// app/src/main/java/com/pelinayceren/pilates/ui/navigation/AppNavHost.kt
package com.pelinayceren.pilates.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = PilatesRoutes.HOME
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(PilatesRoutes.HOME) { HomeScreen() }
        composable(PilatesRoutes.DISCOVER) { DiscoverScreen() }
        composable(PilatesRoutes.PROGRESS) { ProgressScreen() }
        composable(PilatesRoutes.PROFILE) { ProfileScreen() }
    }
}

