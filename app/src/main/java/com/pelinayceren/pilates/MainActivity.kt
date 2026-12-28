package com.pelinayceren.pilates

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pelinayceren.pilates.core.navigation.AppNavHost
import com.pelinayceren.pilates.core.theme.CoreCalmTheme
import com.pelinayceren.pilates.presentation.auth.SignInRoute
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoreCalmTheme {
               // AppNavHost()
                SignInRoute(
                    onBack = { Log.d("AuthTest", "Geri basıldı") },
                    onSignedIn = { Log.d("AuthTest", "GİRİŞ BAŞARILI 🎉") },
                    onSignUpClick = { Log.d("AuthTest", "Sign up basıldı") }
                )
            }
        }
    }
}