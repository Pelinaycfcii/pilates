package com.pelinayceren.pilates.presentation.onboarding

import java.util.Calendar


private val currentYear = Calendar.getInstance().get(Calendar.YEAR)


data class OnboardingUiState(
    val firstName: String = "",
    val lastName: String = "",
    val heightCm: Int = 165,
    val birthdayYearText: String = "",
) {
    val isNameValid: Boolean
        get() = firstName.isNotBlank()
    val birthYear: Int?
        get() = birthdayYearText.toIntOrNull()
    val isBirthYearValid: Boolean
        get() {
            val year = birthYear ?: return false
            return year in (currentYear - 100)..(currentYear - 13)
        }

    val showBirthYearError: Boolean
        get() = birthdayYearText.length == 4 && !isBirthYearValid

}

