package com.truecoachcompanion.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.truecoachcompanion.R
import com.truecoachcompanion.data.model.WorkoutWithExercises
import com.truecoachcompanion.databinding.ItemWorkoutBinding
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class WorkoutAdapter(
    private val onCopyClick: (WorkoutWithExercises) -> Unit
) : ListAdapter<WorkoutWithExercises, WorkoutAdapter.WorkoutViewHolder>(WorkoutDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WorkoutViewHolder(binding, onCopyClick)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class WorkoutViewHolder(
        private val binding: ItemWorkoutBinding,
        private val onCopyClick: (WorkoutWithExercises) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(workout: WorkoutWithExercises) {
            binding.workoutNameText.text = workout.workout.name

            val date = Instant.ofEpochMilli(workout.workout.date)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
            val formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy")
            binding.workoutDateText.text = date.format(formatter)

            val exerciseCount = workout.exercises.size
            binding.exerciseCountText.text = binding.root.context.getString(
                R.string.exercises_count,
                exerciseCount
            )

            binding.copyButton.setOnClickListener {
                onCopyClick(workout)
            }
        }
    }

    class WorkoutDiffCallback : DiffUtil.ItemCallback<WorkoutWithExercises>() {
        override fun areItemsTheSame(
            oldItem: WorkoutWithExercises,
            newItem: WorkoutWithExercises
        ): Boolean {
            return oldItem.workout.id == newItem.workout.id
        }

        override fun areContentsTheSame(
            oldItem: WorkoutWithExercises,
            newItem: WorkoutWithExercises
        ): Boolean {
            return oldItem == newItem
        }
    }
}
