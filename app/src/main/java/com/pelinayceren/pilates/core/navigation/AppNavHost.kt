package com.pelinayceren.pilates.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.pelinayceren.pilates.presentation.affirmations.DailyAffirmationsScreen
import com.pelinayceren.pilates.presentation.affirmations.DailyAffirmationsViewModel
import com.pelinayceren.pilates.presentation.common.DiscoverScreen
import com.pelinayceren.pilates.presentation.common.ProfileScreen
import com.pelinayceren.pilates.presentation.common.ProgressScreen
import com.pelinayceren.pilates.presentation.home.HomeScreen
import com.pelinayceren.pilates.presentation.affirmation.DailyAffirmationsScreen
import com.pelinayceren.pilates.presentation.common.DiscoverScreen
import com.pelinayceren.pilates.presentation.common.ProfileScreen
import com.pelinayceren.pilates.presentation.common.ProgressScreen
import com.pelinayceren.pilates.presentation.home.HomeScreen
import com.pelinayceren.pilates.presentation.onboarding.OnboardingFlow


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val affirmationsViewModel: DailyAffirmationsViewModel = viewModel()

    // Alt menüde sadece bu 4 sekme görünecek
    val topLevelRoutes = listOf(
        PilatesRoutes.HOME,
        PilatesRoutes.DISCOVER,
        PilatesRoutes.PROGRESS,
        PilatesRoutes.PROFILE
    )

    val showBottomBar = currentRoute in topLevelRoutes.map { it.title }


    val isOnboarding = currentRoute == PilatesRoutes.ONBOARDING.title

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
                                    // ← DEĞİŞTİ: Başlangıç ekranı artık onboarding ve bitince
                                    // geçmişten siliniyor. Bu yüzden HOME'a göre ayarlıyoruz.
                                    popUpTo(PilatesRoutes.HOME.title) {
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
            startDestination = PilatesRoutes.ONBOARDING,        // ← DEĞİŞTİ: uygulama onboarding ile başlar
            modifier = if (isOnboarding) Modifier else Modifier.padding(contentPadding)   // ← DEĞİŞTİ
        )
    }
}

@Composable
fun AppNavHostContent(
    navController: NavHostController,
    startDestination: PilatesRoutes,
    affirmationsViewModel: DailyAffirmationsViewModel,
    modifier: Modifier = Modifier
) {
    val affirmationsUiState by affirmationsViewModel.uiState.collectAsState()

    NavHost(
        navController = navController,
        startDestination = startDestination.title,
        modifier = modifier
    ) {
        // ?: null gelirse ekran çökmesin diye

        composable(route = PilatesRoutes.ONBOARDING.title) {
            OnboardingFlow(

                onFinished = {
                    navController.navigate(PilatesRoutes.HOME.title) {

                        popUpTo(PilatesRoutes.ONBOARDING.title) { inclusive = true }
                    }
                }
            )
        }

        composable(route = PilatesRoutes.HOME.title) {
            HomeScreen(
                todayAffirmation = affirmationsUiState.dailyAffirmation?.quote
                    ?: "Aldığım her nefeste bedenim daha da güçleniyor.",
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
                onClose = { navController.popBackStack() },
                viewModel = affirmationsViewModel
                onClose = { navController.popBackStack() }
            )
        }
    }
}