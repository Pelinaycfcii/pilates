package com.pelinayceren.pilates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pelinayceren.pilates.preentation.onboarding.OnboardingScreen
import com.pelinayceren.pilates.ui.theme.CoreCalmTheme
//import com.pelinayceren.pilates.ui.Onboarding.OnboardingScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoreCalmTheme {
                OnboardingScreen(onGetStarted = {})
            }
        }
    }
}
