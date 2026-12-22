package com.pelinayceren.pilates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pelinayceren.pilates.core.CoreCalmTheme
import com.pelinayceren.pilates.core.navigation.AppNavHost
import com.pelinayceren.pilates.presentation.onboarding.OnboardingFlow
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoreCalmTheme {
                AppNavHost()
                //OnboardingFlow(onFinished = { })
            }
        }
    }
}


