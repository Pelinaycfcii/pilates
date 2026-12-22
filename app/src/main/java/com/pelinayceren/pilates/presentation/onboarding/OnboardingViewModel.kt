package com.pelinayceren.pilates.presentation.onboarding

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import kotlin.collections.copy
import kotlin.math.roundToInt

@HiltViewModel
class OnboardingViewModel @Inject constructor(): ViewModel() {
    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()


    fun onFirstNameChange(value: String) {
        _uiState.update { it.copy(firstName = value) }
    }

    fun onLastNameChange(value: String) {
        _uiState.update { it.copy(lastName = value) }
    }

    fun onHeightChange(value: Int) {
        _uiState.update { it.copy(heightCm = value.coerceIn(140, 210)) }
    }

    fun onBirthDateSelected(millis: Long?) {
        _uiState.update { it.copy(birthDateMillis = millis) }
    }



    fun goToPreviousPage() {
        if (_uiState.value.pageIndex > 0) {
            _uiState.update { it.copy(pageIndex = it.pageIndex - 1) }
        }
    }

    fun goToNextPage() {
        _uiState.update { it.copy(pageIndex = it.pageIndex + 1) }
    }

    fun onWeightChange(value: Float) {
        val rounded = (value * 10).roundToInt() / 10f
        _uiState.update { it.copy(weightKg = rounded.coerceIn(35f, 200f)) }
    }

    fun onGoalWeightChange(value: Float) {
        val rounded = (value * 10).roundToInt() / 10f
        _uiState.update { it.copy(goalWeightKg = rounded.coerceIn(35f, 200f)) }
    }
}
