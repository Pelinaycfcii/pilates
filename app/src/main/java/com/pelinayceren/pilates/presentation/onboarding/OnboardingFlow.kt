package com.pelinayceren.pilates.presentation.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun OnboardingFlow(
    onFinished: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel<OnboardingViewModel>()
)
{
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    BackHandler(enabled = uiState.pageIndex > 0) {
        viewModel.goToPreviousPage()
    }
    AnimatedContent(
        targetState = uiState.pageIndex, //Syafa numarası değişince animasyon oynasın
        transitionSpec = {
            if(targetState > initialState){
                slideInHorizontally { fullWidth -> fullWidth } togetherWith
                        slideOutHorizontally { fullWidth -> -fullWidth }
            } else {
                // Geri dönüyoruz: yeni sayfa soldan girer, eskisi sağa çıkar
                slideInHorizontally { fullWidth -> -fullWidth } togetherWith
                        slideOutHorizontally { fullWidth -> fullWidth }
            }
        },
        label = "onboarding_pages"
        )
    {
        page ->
        // "page", o an gösterilecek sayfanın numarası
        when (page) {

            // ---- Sayfa 0: Karşılama ----
            0 -> OnboardingScreen(
                // "Get Started"a basılınca bir sonraki sayfaya geç
                onGetStarted = viewModel::goToNextPage
            )

            // ---- Sayfa 1: Ad Soyad ----
            1 -> NameScreen(
                // Gösterilecek bilgiler: ViewModel'den
                firstName = uiState.firstName,
                lastName = uiState.lastName,
                isContinueEnabled = uiState.isNameValid,

                // Kullanıcı yazınca: ViewModel'e haber ver
                onFirstNameChange = viewModel::onFirstNameChange,
                onLastNameChange = viewModel::onLastNameChange,

                // Sayfa geçişleri
                onBack = viewModel::goToPreviousPage,
                onContinue = viewModel::goToNextPage
            )

            // ---- Sayfa 2: Boy ve Doğum Yılı ----
            2 -> HeightScreen(
                // Gösterilecek bilgiler: ViewModel'den
                firstName = uiState.firstName,       // başlıkta "Nice to meet you, Elif!"
                heightCm = uiState.heightCm,
                birthdayYearText = uiState.birthdayYearText,
                showBirthYearError = uiState.showBirthYearError,
                isContinueEnabled = uiState.isBirthYearValid,


                onHeightChange = viewModel::onHeightChange,
                onBirthYearChange = viewModel::onBirthYearChange,


                onBack = viewModel::goToPreviousPage,

                onContinue = onFinished
            )
        }
    }

    }

