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
            0 -> HeightScreen(
                firstName = uiState.firstName,
                heightCm = uiState.heightCm,
                birthDateMillis = uiState.birthDateMillis,
                isContinueEnabled = uiState.isBirthDateValid,
                onHeightChange = viewModel::onHeightChange,
                onBirthDateSelected = viewModel::onBirthDateSelected,
                onBack = viewModel::goToPreviousPage,   // ilk sayfa: bir şey yapmaz
                onContinue = viewModel::goToNextPage
            )

            // ---- Sayfa 1: Kilo ----
            1 -> WeightScreen(
                weightKg = uiState.weightKg,
                goalWeightKg = uiState.goalWeightKg,
                isContinueEnabled = uiState.isWeightValid,
                onWeightChange = viewModel::onWeightChange,
                onGoalWeightChange = viewModel::onGoalWeightChange,
                onBack = viewModel::goToPreviousPage,
                onContinue = viewModel::goToNextPage
            )

            // ---- Sayfa 2: Plan hazır (onboarding burada biter) ----
            2 -> PlanReadyScreen(
                firstName = uiState.firstName,
                weightKg = uiState.weightKg,
                goalWeightKg = uiState.goalWeightKg,
                goalDate = uiState.goalDate,
                onBack = viewModel::goToPreviousPage,
                // Önce DataStore'a "bitti" yaz, sonra Home'a geç
                onStart = { viewModel.completeOnboarding(onDone = onFinished) }
            )
        }
    }

    }

