package com.pelinayceren.pilates.data.discover

import com.pelinayceren.pilates.domain.discover.CompletionStatus
import com.pelinayceren.pilates.domain.discover.DiscoverRepository
import com.pelinayceren.pilates.domain.discover.ExerciseItem
import com.pelinayceren.pilates.domain.discover.FitnessLevel
import com.pelinayceren.pilates.domain.discover.ProgramItem
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

@Singleton
class FakeDiscoverRepository @Inject constructor() : DiscoverRepository {

    private val programsFlow = MutableStateFlow(
        listOf(
            ProgramItem(
                id = "1234",
                name = "Flat Belly in 28 Days",
                totalTimeMin = 15,
                totalExercisesCount = 12,
                level = FitnessLevel.BEGINNER,
                category = "Mat Pilates",
                status = CompletionStatus.IN_PROGRESS,
                exercises = listOf(
                    ExerciseItem(
                        id = "177",
                        name = "Wall Bridge",
                        durationSec = 30,
                        repetition = 12,
                        status = CompletionStatus.COMPLETED
                    )
                )
            ),
            ProgramItem(
                id = "5678",
                name = "Booty Lift",
                totalTimeMin = 12,
                totalExercisesCount = 10,
                level = FitnessLevel.BEGINNER,
                category = "Wall Pilates",
                status = CompletionStatus.NOT_STARTED
            ),
            ProgramItem(
                id = "9101",
                name = "21-Day Wall Pilates Challenge",
                totalTimeMin = 15,
                totalExercisesCount = 14,
                level = FitnessLevel.BEGINNER,
                category = "Wall Pilates",
                status = CompletionStatus.NOT_STARTED
            )
        )
    )

    private val quickWorkoutsFlow = MutableStateFlow(
        listOf(
            ProgramItem(
                id = "q_morning",
                name = "5 min Morning Wake Up",
                totalTimeMin = 5,
                totalExercisesCount = 5,
                level = FitnessLevel.BEGINNER,
                category = "Mat Pilates"
            ),
            ProgramItem(
                id = "q_core",
                name = "7 min Core Burn",
                totalTimeMin = 7,
                totalExercisesCount = 6,
                level = FitnessLevel.INTERMEDIATE,
                category = "Abs"
            ),
            ProgramItem(
                id = "q_stretch",
                name = "10 min Bedtime Stretch",
                totalTimeMin = 10,
                totalExercisesCount = 7,
                level = FitnessLevel.BEGINNER,
                category = "Mat Pilates"
            ),
            ProgramItem(
                id = "q_wall_abs",
                name = "8 min Wall Abs",
                totalTimeMin = 8,
                totalExercisesCount = 6,
                level = FitnessLevel.ADVANCED,
                category = "Wall Pilates"
            )
        )
    )

    override fun observePrograms(): Flow<List<ProgramItem>> = programsFlow

    override fun observeQuickWorkouts(): Flow<List<ProgramItem>> = quickWorkoutsFlow

    override suspend fun updateExerciseStatus(
        programId: String,
        exerciseId: String,
        status: CompletionStatus
    ) {
        programsFlow.update { currentList ->
            currentList.map { program ->
                if (program.id != programId) program
                else program.copy(
                    exercises = program.exercises.map { ex ->
                        if (ex.id == exerciseId) ex.copy(status = status) else ex
                    }
                )
            }
        }
    }
}