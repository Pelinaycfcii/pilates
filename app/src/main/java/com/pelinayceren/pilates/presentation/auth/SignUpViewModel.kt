package com.pelinayceren.pilates.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pelinayceren.pilates.data.auth.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignUpUiState())
    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()

    // ---- Kullanıcı yazdıkça ----

    fun onFirstNameChange(value: String) {
        _uiState.update { it.copy(firstName = value, errorMessage = null) }
    }

    fun onLastNameChange(value: String) {
        _uiState.update { it.copy(lastName = value, errorMessage = null) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, errorMessage = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, errorMessage = null) }
    }

    fun onConfirmPasswordChange(value: String) {
        _uiState.update { it.copy(confirmPassword = value, errorMessage = null) }
    }

    // ---- "Create account" butonu ----

    fun signUp() {
        val state = _uiState.value
        if (!state.isSignUpEnabled) return

        // "Ceren" + "Yılmaz" → "Ceren Yılmaz". Soyad boşsa sadece "Ceren".
        val fullName = listOf(state.firstName.trim(), state.lastName.trim())
            .filter { it.isNotEmpty() }
            .joinToString(" ")

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            authRepository.signUp(
                name = fullName,
                email = state.email.trim(),
                password = state.password
            )
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false, isSignedUp = true) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = error.toAuthErrorMessage())
                    }
                }
        }
    }
}