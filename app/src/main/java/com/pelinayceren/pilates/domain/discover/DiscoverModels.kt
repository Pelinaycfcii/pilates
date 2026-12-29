package com.pelinayceren.pilates.domain.discover

import kotlinx.coroutines.flow.Flow

enum class CompletionStatus {
    NOT_STARTED,
    IN_PROGRESS,
    COMPLETED
}

enum class FitnessLevel(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

data class ExerciseItem(
    val id: String,
    val name: String,
    val durationSec: Int,
    val repetition: Int? = null,
    val videoUrl: String = "",
    val photoUrl: String = "",
    val status: CompletionStatus = CompletionStatus.NOT_STARTED
)

data class ProgramItem(
    val id: String,
    val name: String,
    val totalTimeMin: Int,
    val totalExercisesCount: Int,
    val level: FitnessLevel = FitnessLevel.BEGINNER,
    val category: String = "Wall Pilates",
    val status: CompletionStatus = CompletionStatus.NOT_STARTED,
    val photoUrl: String = "",
    val exercises: List<ExerciseItem> = emptyList()
)

interface DiscoverRepository {
    fun observePrograms(): Flow<List<ProgramItem>>
    fun observeQuickWorkouts(): Flow<List<ProgramItem>>
    suspend fun updateExerciseStatus(
        programId: String,
        exerciseId: String,
        status: CompletionStatus
    )
}