package com.pelinayceren.pilates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.pelinayceren.pilates.presentation.onboarding.NameScreen
import com.pelinayceren.pilates.presentation.onboarding.OnboardingScreen
import com.pelinayceren.pilates.ui.theme.CoreCalmTheme

//import com.pelinayceren.pilates.ui.Onboarding.OnboardingScreen
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            CoreCalmTheme {
                // Hangi ekrandayız? 0 = karşılama, 1 = ad soyad
                var step by rememberSaveable { mutableIntStateOf(0) }

                when (step) {
                    0 -> OnboardingScreen(
                        onGetStarted = { step = 1 }          // butona basınca 1. ekrana geç
                    )

                    1 -> NameScreen(
                        onBack = { step = 0 },               // geri okuna basınca karşılamaya dön
                        onContinue = { firstName, lastName ->
                            // şimdilik bir şey yapmıyoruz, 3. ekran henüz yok
                        }
                    )
                }
            }


        }
    }
}

