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
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.pelinayceren.pilates.presentation.affirmations.DailyAffirmationsScreen
import com.pelinayceren.pilates.presentation.affirmations.DailyAffirmationsViewModel
import com.pelinayceren.pilates.presentation.auth.SignInRoute
import com.pelinayceren.pilates.presentation.auth.SignUpRoute
import com.pelinayceren.pilates.presentation.common.DiscoverScreen
import com.pelinayceren.pilates.presentation.common.ProgressScreen
import com.pelinayceren.pilates.presentation.home.HomeScreen
import com.pelinayceren.pilates.presentation.onboarding.OnboardingFlow
import com.pelinayceren.pilates.presentation.profile.ProfileScreen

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

    val showBottomBar = currentRoute in topLevelRoutes.map { it.title }

    // Bu ekranlarda kenar boşluğu olmasın (ekranın tamamını kaplasınlar)
    val fullScreenRoutes = setOf(
        PilatesRoutes.ONBOARDING.title,
        //PilatesRoutes.WORKOUT_PLAYER.title,
        PilatesRoutes.SIGN_IN.title,
        PilatesRoutes.SIGN_UP.title
    )
    val isFullScreen = currentRoute in fullScreenRoutes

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
                                    // Başlangıç ekranı onboarding/giriş ve bitince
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
            affirmationsViewModel = hiltViewModel(),
            navController = navController,
            startDestination = PilatesRoutes.SIGN_IN,   // TEST: 9.2'de ONBOARDING'e geri alınacak
            modifier = if (isFullScreen) Modifier else Modifier.padding(contentPadding)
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
                // ?: null gelirse ekran çökmesin diye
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
            )
        }

        // ---- Giriş ----
        composable(route = PilatesRoutes.SIGN_IN.title) {
            SignInRoute(
                onBack = { navController.popBackStack() },
                onSignedIn = {
                    // Giriş başarılı → Home. Geçmişi tamamen temizle,
                    // böylece geri tuşuyla giriş ekranına dönülemez.
                    navController.navigate(PilatesRoutes.HOME.title) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                },
                onSignUpClick = {
                    navController.navigate(PilatesRoutes.SIGN_UP.title)
                }
            )
        }

        // ---- Kayıt ----
        composable(route = PilatesRoutes.SIGN_UP.title) {
            SignUpRoute(
                onBack = { navController.popBackStack() },
                onSignedUp = {
                    // Kayıt başarılı → şimdilik onboarding'e (9.2'de Boy ekranına bağlayacağız)
                    navController.navigate(PilatesRoutes.ONBOARDING.title) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                },
                // "Already have an account? Log in" → bir önceki ekran Sign In, oraya dön
                onLogInClick = { navController.popBackStack() }
            )
        }
    }
}