package com.pelinayceren.pilates.presentation.auth

import android.util.Patterns
import androidx.annotation.StringRes

data class SignInUiState(
    // ---- Saklanan alanlar ----
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    @StringRes val errorMessage: Int? = null,
    @StringRes val infoMessage: Int? = null,
    val isSignedIn: Boolean = false
) {
    // ---- Hesaplanan alanlar ----


    val isEmailValid: Boolean
        get() = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()


    val isLoginEnabled: Boolean
        get() = isEmailValid && password.isNotEmpty() && !isLoading
}

