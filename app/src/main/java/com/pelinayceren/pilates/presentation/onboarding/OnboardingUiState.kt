package com.pelinayceren.pilates.presentation.onboarding

import java.time.LocalDate
import java.util.Calendar

import kotlin.math.abs
import kotlin.math.ceil
import java.time.Instant
import java.time.Period
import java.time.ZoneOffset


private val currentYear = Calendar.getInstance().get(Calendar.YEAR)


data class OnboardingUiState(
    val pageIndex: Int = 0,
    val firstName: String = "",
    val lastName: String = "",
    val heightCm: Int = 165,
    val birthdayYearText: String = "",
    val weightKg: Float = 60f,
    val goalWeightKg: Float = 55f,
    val birthDateMillis: Long? = null,

    ) {
    val isNameValid: Boolean
        get() = firstName.isNotBlank()
    /*val birthYear: Int?
        get() = birthdayYearText.toIntOrNull()*/

   /* val isBirthYearValid: Boolean
        get() {
            val year = birthYear ?: return false
            return year in (currentYear - 100)..(currentYear - 13)
        }


    val showBirthYearError: Boolean
        get() = birthdayYearText.length == 4 && !isBirthYearValid*/
    /** Seçilen doğum tarihi (seçilmediyse null). */
    val birthDate: LocalDate?
        get() = birthDateMillis?.let {
            Instant.ofEpochMilli(it).atZone(ZoneOffset.UTC).toLocalDate()
        }

    /** Kullanıcının yaşı (tarih seçilmediyse null). */
    val age: Int?
        get() = birthDate?.let { Period.between(it, LocalDate.now()).years }

    /** Boy ekranındaki Continue butonu aktif olsun mu? (13–100 yaş arası) */
    val isBirthDateValid: Boolean
        get() = age?.let { it in 13..100 } ?: false
    val isWeightValid: Boolean
        get() = weightKg != goalWeightKg
    val weightDifferenceKg: Float
        get() = abs(weightKg - goalWeightKg)
    val weeksToGoal: Int
        get() = ceil(weightDifferenceKg / 0.5f).toInt().coerceAtLeast(1)
    val goalDate: LocalDate
        get() = LocalDate.now().plusWeeks(weeksToGoal.toLong())

}





