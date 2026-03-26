package com.gymforu.app.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.map
import com.gymforu.app.data.local.UserPreferences
import com.gymforu.app.data.repository.FoodRepository
import com.gymforu.app.data.repository.StepsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.combine
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repo: StepsRepository,
    private val foodRepo: FoodRepository,
    private val userPrefs: UserPreferences
) : ViewModel() {

    // Today's entries
    val todaySteps = repo.getForDate(LocalDate.now().toString()).asLiveData()
    val todayFood = foodRepo.getEntriesForDate(LocalDate.now().toString()).asLiveData()

    val todayIntake = todayFood.map { list -> list.sumOf { it.calories }.toInt() }
    val todayMacros = todayFood.map { list ->
        Triple(
            list.sumOf { it.protein }.toInt(),
            list.sumOf { it.carbs }.toInt(),
            list.sumOf { it.fat }.toInt()
        )
    }

    private val userStatsFlow = combine(
        userPrefs.weightKg,
        userPrefs.age,
        userPrefs.heightCm,
        userPrefs.gender
    ) { weight, age, height, gender ->
        UserStats(weight, age, height, gender)
    }

    // Weekly stats with accurate personalized BMR calculations
    val weeklyStats = combine(
        repo.getAllByDateDesc(),
        foodRepo.getEntriesInRange(
            LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).toString(),
            LocalDate.now().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).toString()
        ),
        userStatsFlow
    ) { stepEntries, foodEntries, userStats ->
        val totalBurnedFromSteps = stepEntries.sumOf { it.caloriesBurned }
        val totalIntake = foodEntries.sumOf { it.calories }
        
        // Mifflin-St Jeor BMR formula
        val bmr = (10.0 * userStats.weight) + (6.25 * userStats.height.toDouble()) - (5.0 * userStats.age.toDouble()) + (if (userStats.gender == "male") 5.0 else -161.0)
        val tdee = bmr * 1.2
        val weeklyTDEE = tdee * 7
        
        // Use 7 days for estimate to show week-long projection
        val weeklyIntakeEstimate = totalIntake
        val weeklyStepsBurnEstimate = totalBurnedFromSteps
        val weeklyExpenditureEstimate = weeklyTDEE + weeklyStepsBurnEstimate
        
        val deficit = weeklyExpenditureEstimate - weeklyIntakeEstimate
        val weightDeltaKg = if (totalIntake > 0) deficit / 7700.0 else 0.0
        
        WeeklyStats(
            avgDailyCalsBurned = totalBurnedFromSteps / 7.0, // simplified for week view
            totalCalsBurned = totalBurnedFromSteps,
            estimatedWeightDeltaKg = weightDeltaKg,
            bmr = bmr,
            tdee = tdee
        )
    }.asLiveData()
}

data class UserStats(
    val weight: Double,
    val age: Int,
    val height: Int,
    val gender: String
)

data class WeeklyStats(
    val avgDailyCalsBurned: Double,
    val totalCalsBurned: Double,
    val estimatedWeightDeltaKg: Double,
    val bmr: Double,
    val tdee: Double
)
