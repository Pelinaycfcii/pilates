package com.pelinayceren.pilates.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pelinayceren.pilates.core.constants.StringConstants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.LocalDate
import java.time.LocalTime
import javax.inject.Inject

data class WeekDayItem(
    val dayName: String,
    val dayNumber: String,
    val isCompleted: Boolean,
    val isToday: Boolean
)

data class TargetAreaItem(
    val title: String,
    val countText: String,
    val badgeText: String
)

data class HomeUiState(
    val greeting: String = "",
    val userName: String = "",
    val currentDayText: String = "",
    val streakBadgeText: String = "5 gün",
    val weekDays: List<WeekDayItem> = emptyList(),
    val featuredWorkoutTitle: String = "Duvar Pilatesi – Merkez Şekillendirme",
    val featuredWorkoutTags: List<String> = listOf("12 dk", "Başlangıç", "Karın & Kalça"),
    val planProgressFraction: Float = 0.18f,
    val planProgressPercentText: String = "%18",
    val planProgressSummary: String = "5/28 gün tamamlandı",
    val targetAreas: List<TargetAreaItem> = emptyList(),
    val selectedTargetAreaTitle: String? = null,
    val isLoading: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val clock: Clock
) : ViewModel() {

    private val _uiState = MutableStateFlow(createInitialState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        fetch()
    }

    private fun fetch() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            delay(2000L)
            val name = StringConstants.greetingName
            _uiState.update { it.copy(userName = name, isLoading = false) }
        }
    }

    private fun createInitialState(): HomeUiState {
        val today = LocalDate.now(clock)
        val completedDays = setOf("Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz")
        val rawDays = listOf(
            "Pzt" to "1",
            "Sal" to "2",
            "Çar" to "3",
            "Per" to "4",
            "Cum" to "5",
            "Cmt" to "6",
            "Paz" to "7"
        )
        val days = rawDays.map { (name, number) ->
            WeekDayItem(
                dayName = name,
                dayNumber = number,
                isCompleted = name in completedDays,
                isToday = name == "Cum"
            )
        }

        val areas = listOf(
            TargetAreaItem(title = "Karın", countText = "12 antrenman", badgeText = "Merkez"),
            TargetAreaItem(title = "Kalça", countText = "9 antrenman", badgeText = "Form"),
            TargetAreaItem(title = "Bacak", countText = "8 antrenman", badgeText = "Güç")
        )

        return HomeUiState(
            greeting = resolveTimeGreeting(LocalTime.now(clock).hour),
            currentDayText = today.toString(),
            weekDays = days,
            targetAreas = areas
        )
    }

    fun selectTargetArea(title: String) {
        _uiState.update { state ->
            val nextSelection = if (state.selectedTargetAreaTitle == title) null else title
            state.copy(selectedTargetAreaTitle = nextSelection)
        }
    }

    private fun resolveTimeGreeting(hour: Int): String = when (hour) {
        in 5..11 -> "Günaydın"
        in 12..16 -> "İyi günler"
        in 17..21 -> "İyi akşamlar"
        else -> "İyi geceler"
    }
}