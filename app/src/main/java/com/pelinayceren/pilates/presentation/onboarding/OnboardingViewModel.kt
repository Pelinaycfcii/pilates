package com.pelinayceren.pilates.presentation.onboarding

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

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
        _uiState.update { it.copy(heightCm = value.coerceIn(140, 120)) }
    }

    fun onBirthYearChange(value: String) {
        if (value.length <= 4 && value.all { it.isDigit() }) {
            _uiState.update { it.copy(birthdayYearText = value) }
        }
    }

    fun goToPreviousPage() {
        if (_uiState.value.pageIndex > 0) {
            _uiState.update { it.copy(pageIndex = it.pageIndex - 1) }
        }
    }
        fun goToNextPage() {
            _uiState.update { it.copy(pageIndex = it.pageIndex + 1) }
        }
    }