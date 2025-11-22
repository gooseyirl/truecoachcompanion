package com.truecoachcompanion.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "workouts")
data class Workout(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val date: Long, // Store as epoch millis for simplicity
    val name: String,
    val createdAt: Long = System.currentTimeMillis()
)
