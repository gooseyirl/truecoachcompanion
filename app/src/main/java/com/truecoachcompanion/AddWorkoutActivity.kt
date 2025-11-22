package com.truecoachcompanion

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.truecoachcompanion.data.model.Workout
import com.truecoachcompanion.data.model.WorkoutExercise
import com.truecoachcompanion.databinding.ActivityAddWorkoutBinding
import com.truecoachcompanion.ui.adapter.ExerciseInput
import com.truecoachcompanion.ui.adapter.ExerciseInputAdapter
import com.truecoachcompanion.ui.viewmodel.WorkoutViewModel
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class AddWorkoutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddWorkoutBinding
    private val viewModel: WorkoutViewModel by viewModels()
    private lateinit var exerciseAdapter: ExerciseInputAdapter
    private var selectedDate: LocalDate = LocalDate.now()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddWorkoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        setupExerciseList()
        setupButtons()
        updateSelectedDateText()
    }

    private fun setupExerciseList() {
        exerciseAdapter = ExerciseInputAdapter(
            mutableListOf(),
            onDeleteClick = { position ->
                exerciseAdapter.removeExercise(position)
            }
        )
        binding.exercisesRecyclerView.adapter = exerciseAdapter

        exerciseAdapter.addExercise()
    }

    private fun setupButtons() {
        binding.selectDateButton.setOnClickListener {
            showDatePicker()
        }

        binding.copyFromLastWeekButton.setOnClickListener {
            copyFromLastWeek()
        }

        binding.addExerciseButton.setOnClickListener {
            exerciseAdapter.addExercise()
        }

        binding.saveWorkoutButton.setOnClickListener {
            saveWorkout()
        }
    }

    private fun showDatePicker() {
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                selectedDate = LocalDate.of(year, month + 1, dayOfMonth)
                updateSelectedDateText()
            },
            selectedDate.year,
            selectedDate.monthValue - 1,
            selectedDate.dayOfMonth
        )
        datePickerDialog.show()
    }

    private fun updateSelectedDateText() {
        val formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy")
        binding.selectedDateText.text = getString(R.string.selected_date, selectedDate.format(formatter))
    }

    private fun copyFromLastWeek() {
        lifecycleScope.launch {
            val lastWeekWorkout = viewModel.getWorkoutFromLastWeek(selectedDate)
            if (lastWeekWorkout != null) {
                binding.workoutNameInput.setText(lastWeekWorkout.workout.name)

                exerciseAdapter.clearAll()

                lastWeekWorkout.exercises.sortedBy { it.orderIndex }.forEach { exercise ->
                    exerciseAdapter.addExercise(
                        ExerciseInput(
                            name = exercise.exerciseName,
                            sets = exercise.sets.toString(),
                            reps = exercise.reps.toString(),
                            weight = exercise.weight.toString()
                        )
                    )
                }

                Toast.makeText(
                    this@AddWorkoutActivity,
                    R.string.copied_from_last_week,
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this@AddWorkoutActivity,
                    R.string.no_workout_last_week,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun saveWorkout() {
        val workoutName = binding.workoutNameInput.text.toString().trim()

        if (workoutName.isEmpty()) {
            Toast.makeText(this, R.string.please_fill_all_fields, Toast.LENGTH_SHORT).show()
            return
        }

        val exercises = exerciseAdapter.getExercises()

        if (exercises.isEmpty()) {
            Toast.makeText(this, R.string.please_add_exercises, Toast.LENGTH_SHORT).show()
            return
        }

        val workoutExercises = mutableListOf<WorkoutExercise>()

        for ((index, exercise) in exercises.withIndex()) {
            if (exercise.name.isEmpty() || exercise.sets.isEmpty() ||
                exercise.reps.isEmpty() || exercise.weight.isEmpty()) {
                Toast.makeText(this, R.string.please_fill_all_fields, Toast.LENGTH_SHORT).show()
                return
            }

            try {
                val workoutExercise = WorkoutExercise(
                    workoutId = 0,
                    exerciseName = exercise.name,
                    sets = exercise.sets.toInt(),
                    reps = exercise.reps.toInt(),
                    weight = exercise.weight.toFloat(),
                    orderIndex = index
                )
                workoutExercises.add(workoutExercise)
            } catch (e: NumberFormatException) {
                Toast.makeText(this, R.string.please_fill_all_fields, Toast.LENGTH_SHORT).show()
                return
            }
        }

        val workout = Workout(
            date = selectedDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(),
            name = workoutName
        )

        viewModel.insertWorkout(workout, workoutExercises)
        Toast.makeText(this, R.string.workout_saved, Toast.LENGTH_SHORT).show()
        finish()
    }
}
