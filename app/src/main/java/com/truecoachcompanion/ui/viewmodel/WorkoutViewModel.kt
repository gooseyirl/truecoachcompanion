package com.truecoachcompanion.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.truecoachcompanion.data.database.AppDatabase
import com.truecoachcompanion.data.model.Workout
import com.truecoachcompanion.data.model.WorkoutExercise
import com.truecoachcompanion.data.model.WorkoutWithExercises
import com.truecoachcompanion.data.repository.WorkoutRepository
import kotlinx.coroutines.launch
import java.time.LocalDate

class WorkoutViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: WorkoutRepository
    val allWorkouts: LiveData<List<WorkoutWithExercises>>

    init {
        val workoutDao = AppDatabase.getDatabase(application).workoutDao()
        repository = WorkoutRepository(workoutDao)
        allWorkouts = repository.getAllWorkouts().asLiveData()
    }

    fun insertWorkout(workout: Workout, exercises: List<WorkoutExercise>) = viewModelScope.launch {
        repository.insertWorkoutWithExercises(workout, exercises)
    }

    fun deleteWorkout(workout: Workout) = viewModelScope.launch {
        repository.deleteWorkout(workout)
    }

    suspend fun getWorkoutById(workoutId: Long): WorkoutWithExercises? {
        return repository.getWorkoutById(workoutId)
    }

    suspend fun getWorkoutFromLastWeek(currentDate: LocalDate): WorkoutWithExercises? {
        return repository.getWorkoutFromLastWeek(currentDate)
    }

    fun copyWorkoutToNewDate(originalWorkout: WorkoutWithExercises, newDate: LocalDate) = viewModelScope.launch {
        repository.copyWorkoutToNewDate(originalWorkout, newDate)
    }

    fun formatWorkoutForClipboard(workout: WorkoutWithExercises): String {
        val stringBuilder = StringBuilder()
        stringBuilder.append("${workout.workout.name}\n\n")

        workout.exercises.sortedBy { it.orderIndex }.forEach { exercise ->
            stringBuilder.append("${exercise.exerciseName}\n")
            stringBuilder.append("${exercise.sets} sets x ${exercise.reps} reps @ ${exercise.weight}kg\n\n")
        }

        return stringBuilder.toString().trim()
    }
}
