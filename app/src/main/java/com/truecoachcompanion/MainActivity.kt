package com.truecoachcompanion

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.truecoachcompanion.databinding.ActivityMainBinding
import com.truecoachcompanion.ui.adapter.WorkoutAdapter
import com.truecoachcompanion.ui.viewmodel.WorkoutViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: WorkoutViewModel by viewModels()
    private lateinit var adapter: WorkoutAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        setupRecyclerView()
        setupFab()
        observeWorkouts()
    }

    private fun setupRecyclerView() {
        adapter = WorkoutAdapter { workout ->
            copyWorkoutToClipboard(workout)
        }
        binding.workoutsRecyclerView.adapter = adapter
    }

    private fun setupFab() {
        binding.fabAddWorkout.setOnClickListener {
            val intent = Intent(this, AddWorkoutActivity::class.java)
            startActivity(intent)
        }
    }

    private fun observeWorkouts() {
        viewModel.allWorkouts.observe(this) { workouts ->
            if (workouts.isEmpty()) {
                binding.emptyStateText.visibility = View.VISIBLE
                binding.workoutsRecyclerView.visibility = View.GONE
            } else {
                binding.emptyStateText.visibility = View.GONE
                binding.workoutsRecyclerView.visibility = View.VISIBLE
                adapter.submitList(workouts)
            }
        }
    }

    private fun copyWorkoutToClipboard(workout: com.truecoachcompanion.data.model.WorkoutWithExercises) {
        val formattedText = viewModel.formatWorkoutForClipboard(workout)
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText("Workout", formattedText)
        clipboard.setPrimaryClip(clip)

        Toast.makeText(this, R.string.copied_to_clipboard, Toast.LENGTH_SHORT).show()
    }
}
