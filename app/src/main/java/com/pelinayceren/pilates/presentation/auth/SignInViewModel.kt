package com.pelinayceren.pilates.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pelinayceren.pilates.R
import com.pelinayceren.pilates.data.auth.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val authRepository: AuthRepository      // Hilt getirir
) : ViewModel() {

    private val _uiState = MutableStateFlow(SignInUiState())
    val uiState: StateFlow<SignInUiState> = _uiState.asStateFlow()

    // ---- Kullanıcı yazdıkça ----
    // Yeni bir şey yazınca eski mesajları temizliyoruz.

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, errorMessage = null, infoMessage = null) }
    }

    fun onPasswordChange(value: String) {
        _uiState.update { it.copy(password = value, errorMessage = null, infoMessage = null) }
    }

    // ---- "Log in" butonu ----

    fun signIn() {
        val state = _uiState.value
        if (!state.isLoginEnabled) return               // güvenlik: buton kapalıysa hiçbir şey yapma

        viewModelScope.launch {
            // 1) Yükleniyor durumunu aç
            _uiState.update { it.copy(isLoading = true, errorMessage = null, infoMessage = null) }

            // 2) Firebase'e sor (cevap gelene kadar burada bekler, uygulama donmaz)
            authRepository.signIn(state.email.trim(), state.password)
                // 3a) Başarılı
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false, isSignedIn = true) }
                }
                // 3b) Hata
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = error.toAuthErrorMessage())
                    }
                }
        }
    }

    // ---- "Forgot password?" ----

    fun sendPasswordReset() {
        val state = _uiState.value

        // E-posta yazılmamışsa önce onu iste
        if (!state.isEmailValid) {
            _uiState.update {
                it.copy(errorMessage = R.string.error_enter_email_first, infoMessage = null)
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, infoMessage = null) }

            authRepository.sendPasswordReset(state.email.trim())
                .onSuccess {
                    _uiState.update {
                        it.copy(isLoading = false, infoMessage = R.string.reset_email_sent)
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = error.toAuthErrorMessage())
                    }
                }
        }
    }
}