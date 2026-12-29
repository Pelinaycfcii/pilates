package com.pelinayceren.pilates.presentation.profile

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class ProfileUiState(
    val fullName: String = "",
    val isLoading: Boolean = false,
    //val memberSinceText: String = "Member since Nov 2026",
    val email: String = "",
    val currentWeightText: String = "58.4 kg",
    val goalWeightText: String = "55 kg",
    val heightText: String = "164 cm",
    val activePlanTitle: String = "",
    val activePlanSubtitle: String = "Beginner • 5x per week",
    val planProgressText: String = "5/28 days",
    val planProgressFraction: Float = 5f / 28f,
    val premiumBannerTitle: String = "Unlock all programs",
    val premiumBannerSubtitle: String = "Try Premium free for 7 days",
    val remindersScheduleText: String = "Mon-Fri, 08:00",
    val voiceGuidanceEnabled: Boolean = true,
    val restDurationText: String = "20 sec",
    val countdownBeforeExerciseText: String = "10 sec",
    val unitsText: String = "kg, cm",
    val languageText: String = "Türkçe",
    val healthSyncEnabled: Boolean = false,
    val errorMessage: String? = null,
    val versionText: String = "v1.0.0"
)

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun toggleVoiceGuidance(enabled: Boolean) {
        _uiState.update { it.copy(voiceGuidanceEnabled = enabled) }
    }

    fun toggleHealthSync(enabled: Boolean) {
        _uiState.update { it.copy(healthSyncEnabled = enabled) }
    }

    fun cycleRestDuration() {
        val options = listOf("15 sec", "20 sec", "30 sec", "45 sec")
        _uiState.update { state ->
            val next = options[(options.indexOf(state.restDurationText) + 1) % options.size]
            state.copy(restDurationText = next)
        }
    }

    fun cycleCountdown() {
        val options = listOf("5 sec", "10 sec", "15 sec")
        _uiState.update { state ->
            val next = options[(options.indexOf(state.countdownBeforeExerciseText) + 1) % options.size]
            state.copy(countdownBeforeExerciseText = next)
        }
    }

    fun toggleUnits() {
        _uiState.update { state ->
            val isMetric = state.unitsText.startsWith("kg")
            state.copy(
                unitsText = if (isMetric) "lb, ft" else "kg, cm",
                currentWeightText = if (isMetric) "128.7 lb" else "58.4 kg",
                goalWeightText = if (isMetric) "121.3 lb" else "55 kg",
                heightText = if (isMetric) "5'4\"" else "164 cm"
            )
        }
    }

    fun toggleLanguage() {
        _uiState.update { state ->
            val isTr = state.languageText == "Türkçe"
            state.copy(languageText = if (isTr) "English" else "Türkçe")
        }
    }
    fun updateProfile(
        fullName: String,
        currentWeight: String,
        goalWeight: String,
        height: String
    ) {
        _uiState.update { state ->
            state.copy(
                fullName = fullName.ifBlank { state.fullName },
                currentWeightText = currentWeight.ifBlank { state.currentWeightText },
                goalWeightText = goalWeight.ifBlank { state.goalWeightText },
                heightText = height.ifBlank { state.heightText }
            )
        }
    }

    fun selectPlan(
        title: String,
        subtitle: String,
        progressText: String,
        progressFraction: Float
    ) {
        _uiState.update { state ->
            state.copy(
                activePlanTitle = title,
                activePlanSubtitle = subtitle,
                planProgressText = progressText,
                planProgressFraction = progressFraction
            )
        }
    }

    fun updateReminderSchedule(schedule: String) {
        _uiState.update { state ->
            state.copy(remindersScheduleText = schedule)
        }
    }
}