package com.pelinayceren.pilates.presentation.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pelinayceren.pilates.data.auth.AuthRepository
import com.pelinayceren.pilates.data.preferences.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    authRepository: AuthRepository,                          // ad için (sadece başlangıçta okuyoruz)
    private val userPreferences: UserPreferencesRepository   // "onboarding bitti" bilgisini yazmak için
) : ViewModel() {

    // Başlangıç değeri: adı Firebase profilinden al.
    // "Ceren Yılmaz" → "Ceren" (ekranlarda sadece ilk ad görünüyor)
    private val _uiState = MutableStateFlow(
        OnboardingUiState(
            firstName = authRepository.currentUser?.displayName
                .orEmpty()
                .substringBefore(" ")
        )
    )
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    // ---- Boy ve doğum tarihi ----

    fun onHeightChange(value: Int) {
        _uiState.update { it.copy(heightCm = value.coerceIn(140, 210)) }
    }

    fun onBirthDateSelected(millis: Long?) {
        _uiState.update { it.copy(birthDateMillis = millis) }
    }

    // ---- Kilo ----

    fun onWeightChange(value: Float) {
        val rounded = (value * 10).roundToInt() / 10f
        _uiState.update { it.copy(weightKg = rounded.coerceIn(35f, 200f)) }
    }

    fun onGoalWeightChange(value: Float) {
        val rounded = (value * 10).roundToInt() / 10f
        _uiState.update { it.copy(goalWeightKg = rounded.coerceIn(35f, 200f)) }
    }

    // ---- Sayfa geçişleri ----

    fun goToPreviousPage() {
        if (_uiState.value.pageIndex > 0) {
            _uiState.update { it.copy(pageIndex = it.pageIndex - 1) }
        }
    }

    fun goToNextPage() {
        _uiState.update { it.copy(pageIndex = it.pageIndex + 1) }
    }


    fun completeOnboarding(onDone: () -> Unit) {
        viewModelScope.launch {
            userPreferences.setOnboardingCompleted(true)
            onDone()
        }
    }
}