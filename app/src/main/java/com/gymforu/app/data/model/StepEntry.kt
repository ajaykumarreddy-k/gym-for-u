package com.gymforu.app.data.model
 
import androidx.room.Entity
import androidx.room.PrimaryKey
 
@Entity(tableName = "steps")
data class StepEntry(
    @PrimaryKey val date: String, // YYYY-MM-DD
    val steps: Int,
    val distanceKm: Double,
    val caloriesBurned: Double,
    val foodCalories: Int = 0
)

fun stepsToKm(steps: Int): Double = steps * 0.000762 // approx stride length
fun stepsToCalories(steps: Int, weightKg: Double): Double = steps * 0.04 * (weightKg / 70.0)
