package com.truecoachcompanion.ui.adapter

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.truecoachcompanion.databinding.ItemExerciseInputBinding

data class ExerciseInput(
    var name: String = "",
    var sets: String = "",
    var reps: String = "",
    var weight: String = ""
)

class ExerciseInputAdapter(
    private val exercises: MutableList<ExerciseInput> = mutableListOf(),
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<ExerciseInputAdapter.ExerciseViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val binding = ItemExerciseInputBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ExerciseViewHolder(binding, onDeleteClick)
    }

    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        holder.bind(exercises[position], position)
    }

    override fun getItemCount(): Int = exercises.size

    fun addExercise(exercise: ExerciseInput = ExerciseInput()) {
        exercises.add(exercise)
        notifyItemInserted(exercises.size - 1)
    }

    fun removeExercise(position: Int) {
        exercises.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position, exercises.size)
    }

    fun getExercises(): List<ExerciseInput> = exercises

    fun clearAll() {
        val size = exercises.size
        exercises.clear()
        notifyItemRangeRemoved(0, size)
    }

    class ExerciseViewHolder(
        private val binding: ItemExerciseInputBinding,
        private val onDeleteClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private var currentPosition: Int = -1

        fun bind(exercise: ExerciseInput, position: Int) {
            currentPosition = position

            binding.exerciseNameInput.setText(exercise.name)
            binding.setsInput.setText(exercise.sets)
            binding.repsInput.setText(exercise.reps)
            binding.weightInput.setText(exercise.weight)

            binding.exerciseNameInput.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    exercise.name = s?.toString() ?: ""
                }
            })

            binding.setsInput.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    exercise.sets = s?.toString() ?: ""
                }
            })

            binding.repsInput.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    exercise.reps = s?.toString() ?: ""
                }
            })

            binding.weightInput.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    exercise.weight = s?.toString() ?: ""
                }
            })

            binding.deleteExerciseButton.setOnClickListener {
                onDeleteClick(currentPosition)
            }
        }
    }
}
