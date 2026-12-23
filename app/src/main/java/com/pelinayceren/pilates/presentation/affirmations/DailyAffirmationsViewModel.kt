package com.pelinayceren.pilates.presentation.affirmations

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.Clock
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject

data class AffirmationItem(
    val id: Int,
    val dateLabel: String,
    val quote: String
)

data class DailyAffirmationsUiState(
    val affirmations: List<AffirmationItem> = emptyList(),
    val currentPage: Int = 0,
    val isAutoPlay: Boolean = false,
    val favoriteIds: Set<Int> = emptySet()
) {
    val dailyAffirmation: AffirmationItem?
        get() = affirmations.getOrNull(currentPage)
}

@HiltViewModel
class DailyAffirmationsViewModel @Inject constructor(
    private val clock: Clock
) : ViewModel() {

    private val _uiState = MutableStateFlow(createInitialState())
    val uiState: StateFlow<DailyAffirmationsUiState> = _uiState.asStateFlow()

    private fun createInitialState(): DailyAffirmationsUiState {
        val today = LocalDate.now(clock)
        val todayLabel = today.format(
            DateTimeFormatter.ofPattern("d MMMM EEEE", Locale.forLanguageTag("tr"))
        )

        val items = listOf(
            AffirmationItem(
                id = 1,
                dateLabel = todayLabel,
                quote = "Sabırla hareket ediyorum. Gücüm her gün adım adım inşa oluyor."
            ),
            AffirmationItem(
                id = 2,
                dateLabel = todayLabel,
                quote = "Aldığım her nefeste bedenim daha da güçleniyor."
            ),
            AffirmationItem(
                id = 3,
                dateLabel = todayLabel,
                quote = "Kontrol, nefes ve denge bugün pratiğime rehberlik ediyor."
            ),
            AffirmationItem(
                id = 4,
                dateLabel = todayLabel,
                quote = "Kendi tempoma saygı duyuyor ve kendim için istikrarla buradayım."
            )
        )

        val daySeed = today.toEpochDay()
        val dailyStartIndex = if (items.isNotEmpty()) {
            Math.floorMod(daySeed, items.size.toLong()).toInt()
        } else {
            0
        }

        return DailyAffirmationsUiState(
            affirmations = items,
            currentPage = dailyStartIndex
        )
    }

    fun onPageChanged(page: Int) {
        _uiState.update { state ->
            if (page in state.affirmations.indices && state.currentPage != page) {
                state.copy(currentPage = page)
            } else {
                state
            }
        }
    }

    fun toggleFavorite(affirmationId: Int) {
        _uiState.update { state ->
            val updatedFavorites = if (affirmationId in state.favoriteIds) {
                state.favoriteIds - affirmationId
            } else {
                state.favoriteIds + affirmationId
            }
            state.copy(favoriteIds = updatedFavorites)
        }
    }

    fun toggleAutoPlay() {
        _uiState.update { it.copy(isAutoPlay = !it.isAutoPlay) }
    }
}