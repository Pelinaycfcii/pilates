package com.pelinayceren.pilates.presentation.onboarding
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class OnboardingViewModel {
    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> =_uiState.asStateFlow()


    fun onFirstNameChange(value: String) {
        _uiState.update { it.copy(firstName = value) }
    }
    fun onLastNameChange(value: String){
        _uiState.update { it.copy(lastName = value) }
    }
    fun onHeightChange(value: Int){
        _uiState.update { it.copy(heightCm = value.coerceIn(140,120)) }
    }
    fun onBirthYearChange(value: String){
        if (value.length<= 4  && value.all{it.isDigit()}){
            _uiState.update { it.copy(birthdayYearText = value) }
        }
    }
}