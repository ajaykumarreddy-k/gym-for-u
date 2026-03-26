package com.gymforu.app.ui.dashboard
 
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.map
import com.gymforu.app.data.local.UserPreferences
import com.gymforu.app.data.repository.FoodRepository
import com.gymforu.app.data.repository.StepsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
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
 
    val todayMacros = todayFood.map { list ->
        Triple(
            list.sumOf { it.protein }.toInt(),
            list.sumOf { it.carbs }.toInt(),
            list.sumOf { it.fat }.toInt()
        )
    }
 
    private val userStatsFlow = combine(
        combine(userPrefs.weightKg, userPrefs.age, userPrefs.heightCm, userPrefs.gender) { w, a, h, g ->
            UserStatsPartial(w, a, h, g)
        },
        combine(userPrefs.activityLevel, userPrefs.goal) { act, gl -> Pair(act, gl) }
    ) { p, actGoal ->
        UserStats(p.weight, p.age, p.height, p.gender, actGoal.first, actGoal.second)
    }

    // New state to provide intake vs target
    val todayProgress = combine(
        foodRepo.getEntriesForDate(LocalDate.now().toString()).map { list -> list.sumOf { it.calories }.toInt() },
        userStatsFlow.map { stats ->
            val bmr = (10.0 * stats.weight) + (6.25 * stats.height.toDouble()) - (5.0 * stats.age.toDouble()) + (if (stats.gender == "male") 5.0 else -161.0)
            val multiplier = when (stats.activity) {
                "Lightly Active" -> 1.375
                "Moderately Active" -> 1.55
                "Very Active" -> 1.725
                "Extra Active" -> 1.9
                else -> 1.2
            }
            val tdee = bmr * multiplier
            val target = when (stats.goal) {
                "Lose" -> tdee - 500
                "Bulk" -> tdee + 300
                else -> tdee
            }
            target.toInt()
        }
    ) { intake, target ->
        Pair(intake, target)
    }.asLiveData()
 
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
        
        val multiplier = when (userStats.activity) {
            "Lightly Active" -> 1.375
            "Moderately Active" -> 1.55
            "Very Active" -> 1.725
            "Extra Active" -> 1.9
            else -> 1.2
        }
        val tdee = bmr * multiplier
        val weeklyTDEE = tdee * 7
        
        // Calculate days passed in current week (Monday = 1, Sunday = 7)
        val daysPassed = LocalDate.now().dayOfWeek.value.toDouble()
        
        // Project the rest of the week using average
        val projectedWeeklyIntake = (totalIntake / daysPassed) * 7.0
        val projectedWeeklyStepsBurn = (totalBurnedFromSteps / daysPassed) * 7.0
        
        val weeklyExpenditureEstimate = weeklyTDEE + projectedWeeklyStepsBurn
        val deficit = weeklyExpenditureEstimate - projectedWeeklyIntake
        
        // If no intake logged, don't show an unrealistic estimated delta
        val weightDeltaKg = if (totalIntake > 0) deficit / 7700.0 else null
        
        WeeklyStats(
            avgDailyIntake = if (daysPassed > 0) (totalIntake / daysPassed).toInt() else 0,
            totalCalsBurned = totalBurnedFromSteps,
            estimatedWeightDeltaKg = weightDeltaKg,
            bmr = bmr,
            tdee = tdee
        )
    }.asLiveData()
}
 
data class UserStatsPartial(
    val weight: Double,
    val age: Int,
    val height: Int,
    val gender: String
)

data class UserStats(
    val weight: Double,
    val age: Int,
    val height: Int,
    val gender: String,
    val activity: String,
    val goal: String
)
 
data class WeeklyStats(
    val avgDailyIntake: Int,
    val totalCalsBurned: Double,
    val estimatedWeightDeltaKg: Double?,
    val bmr: Double,
    val tdee: Double
)
