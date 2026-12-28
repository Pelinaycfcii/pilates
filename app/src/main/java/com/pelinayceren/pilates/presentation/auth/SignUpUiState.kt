package com.pelinayceren.pilates.presentation.auth

import android.util.Patterns
import androidx.annotation.StringRes
import com.pelinayceren.pilates.R

data class SignUpUiState(
    // ---- Saklanan alanlar ----
    val firstName: String = "",
    val lastName: String = "",                  // isteğe bağlı
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val isLoading: Boolean = false,
    @StringRes val errorMessage: Int? = null,   // Firebase'den gelen hata (ör. "bu e-posta kullanımda")
    val isSignedUp: Boolean = false
) {
    // ---- Hesaplanan alanlar: geçerli mi? ----

    val isFirstNameValid: Boolean
        get() = firstName.isNotBlank()

    val isEmailValid: Boolean
        get() = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()

    val isPasswordValid: Boolean
        get() = password.length >= 8

    val doPasswordsMatch: Boolean
        get() = password == confirmPassword

    // ---- Hesaplanan alanlar: kutunun altındaki kırmızı yazılar ----
    // Kutu BOŞSA hata göstermiyoruz. Kullanıcı daha yazmaya başlamadan
    // her yerin kıpkırmızı olması hoş değil.

    val emailError: Int?
        get() = if (email.isNotBlank() && !isEmailValid) R.string.error_invalid_email else null

    val passwordError: Int?
        get() = if (password.isNotEmpty() && !isPasswordValid) R.string.password_hint else null

    val confirmPasswordError: Int?
        get() = if (confirmPassword.isNotEmpty() && !doPasswordsMatch) R.string.error_passwords_dont_match else null

    // ---- Buton ne zaman aktif? Her şey geçerliyse ve beklemiyorsak ----

    val isSignUpEnabled: Boolean
        get() = isFirstNameValid &&
                isEmailValid &&
                isPasswordValid &&
                confirmPassword.isNotEmpty() &&
                doPasswordsMatch &&
                !isLoading
}

