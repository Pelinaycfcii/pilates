package com.pelinayceren.pilates.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.pelinayceren.pilates.presentation.home.HomeScreen
import com.pelinayceren.pilates.presentation.affirmation.DailyAffirmationsScreen
import com.pelinayceren.pilates.ui.navigation.DiscoverScreen
import com.pelinayceren.pilates.ui.navigation.ProfileScreen
import com.pelinayceren.pilates.ui.navigation.ProgressScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Alt menüde sadece bu 4 sekme görünecek
    val topLevelRoutes = listOf(
        PilatesRoutes.HOME,
        PilatesRoutes.DISCOVER,
        PilatesRoutes.PROGRESS,
        PilatesRoutes.PROFILE
    )
    // Günlük Olumlamalar açıkken alt menüyü gizle
    val showBottomBar = currentRoute in topLevelRoutes.map { it.title }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                    topLevelRoutes.forEach { destination ->
                        val selected = currentRoute == destination.title
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.title) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    painter = painterResource(destination.icon),
                                    contentDescription = destination.title
                                )
                            },
                            label = { Text(destination.title) }
                        )
                    }
                }
            }
        }
    ) { contentPadding ->
        AppNavHostContent(
            navController = navController,
            startDestination = PilatesRoutes.HOME,
            modifier = Modifier.padding(contentPadding)
        )
    }
}

@Composable
fun AppNavHostContent(
    navController: NavHostController,
    startDestination: PilatesRoutes,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.title,
        modifier = modifier
    ) {
        composable(route = PilatesRoutes.HOME.title) {
            HomeScreen(
                onAffirmationClick = {
                    navController.navigate(PilatesRoutes.DAILY_AFFIRMATIONS.title) {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(route = PilatesRoutes.DISCOVER.title) { DiscoverScreen() }
        composable(route = PilatesRoutes.PROGRESS.title) { ProgressScreen() }
        composable(route = PilatesRoutes.PROFILE.title) { ProfileScreen() }
        composable(route = PilatesRoutes.DAILY_AFFIRMATIONS.title) {
            DailyAffirmationsScreen(
                onClose = { navController.popBackStack() }
            )
        }
    }
}