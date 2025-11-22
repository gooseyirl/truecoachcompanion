package com.truecoachcompanion.data.dao

import androidx.room.*
import com.truecoachcompanion.data.model.Workout
import com.truecoachcompanion.data.model.WorkoutExercise
import com.truecoachcompanion.data.model.WorkoutWithExercises
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    @Insert
    suspend fun insertWorkout(workout: Workout): Long

    @Insert
    suspend fun insertExercises(exercises: List<WorkoutExercise>)

    @Transaction
    @Query("SELECT * FROM workouts ORDER BY date DESC")
    fun getAllWorkoutsWithExercises(): Flow<List<WorkoutWithExercises>>

    @Transaction
    @Query("SELECT * FROM workouts WHERE id = :workoutId")
    suspend fun getWorkoutWithExercises(workoutId: Long): WorkoutWithExercises?

    @Transaction
    @Query("SELECT * FROM workouts WHERE date = :date LIMIT 1")
    suspend fun getWorkoutByDate(date: Long): WorkoutWithExercises?

    @Query("SELECT * FROM workouts WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    suspend fun getWorkoutsBetweenDates(startDate: Long, endDate: Long): List<Workout>

    @Delete
    suspend fun deleteWorkout(workout: Workout)

    @Query("DELETE FROM workout_exercises WHERE workoutId = :workoutId")
    suspend fun deleteExercisesForWorkout(workoutId: Long)

    @Transaction
    suspend fun deleteWorkoutWithExercises(workout: Workout) {
        deleteExercisesForWorkout(workout.id)
        deleteWorkout(workout)
    }
}
