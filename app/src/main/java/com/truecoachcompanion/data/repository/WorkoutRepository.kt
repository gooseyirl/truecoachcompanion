package com.truecoachcompanion.data.repository

import com.truecoachcompanion.data.dao.WorkoutDao
import com.truecoachcompanion.data.model.Workout
import com.truecoachcompanion.data.model.WorkoutExercise
import com.truecoachcompanion.data.model.WorkoutWithExercises
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import java.time.ZoneId

class WorkoutRepository(private val workoutDao: WorkoutDao) {

    fun getAllWorkouts(): Flow<List<WorkoutWithExercises>> {
        return workoutDao.getAllWorkoutsWithExercises()
    }

    suspend fun getWorkoutById(workoutId: Long): WorkoutWithExercises? {
        return workoutDao.getWorkoutWithExercises(workoutId)
    }

    suspend fun getWorkoutByDate(date: LocalDate): WorkoutWithExercises? {
        val epochMillis = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
        return workoutDao.getWorkoutByDate(epochMillis)
    }

    suspend fun insertWorkoutWithExercises(workout: Workout, exercises: List<WorkoutExercise>) {
        val workoutId = workoutDao.insertWorkout(workout)
        val exercisesWithWorkoutId = exercises.map { it.copy(workoutId = workoutId) }
        workoutDao.insertExercises(exercisesWithWorkoutId)
    }

    suspend fun deleteWorkout(workout: Workout) {
        workoutDao.deleteWorkoutWithExercises(workout)
    }

    suspend fun getWorkoutFromLastWeek(currentDate: LocalDate): WorkoutWithExercises? {
        val lastWeekDate = currentDate.minusWeeks(1)
        return getWorkoutByDate(lastWeekDate)
    }

    suspend fun copyWorkoutToNewDate(originalWorkout: WorkoutWithExercises, newDate: LocalDate) {
        val newWorkout = originalWorkout.workout.copy(
            id = 0,
            date = newDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(),
            createdAt = System.currentTimeMillis()
        )
        val newExercises = originalWorkout.exercises.map { it.copy(id = 0, workoutId = 0) }
        insertWorkoutWithExercises(newWorkout, newExercises)
    }
}
