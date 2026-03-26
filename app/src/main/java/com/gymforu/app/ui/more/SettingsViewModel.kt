package com.gymforu.app.ui.more
 
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gymforu.app.data.local.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject
 
@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userPrefs: UserPreferences
) : ViewModel() {
 
    val appTheme: Flow<String> = userPrefs.appTheme
    val geminiKey: Flow<String?> = userPrefs.geminiKey
    val weightKg: Flow<Double> = userPrefs.weightKg
    val age: Flow<Int> = userPrefs.age
    val heightCm: Flow<Int> = userPrefs.heightCm
    val gender: Flow<String> = userPrefs.gender
    val activityLevel: Flow<String> = userPrefs.activityLevel
    val goal: Flow<String> = userPrefs.goal
 
    val profileStats = combine(
        combine(weightKg, age, heightCm, gender) { w, a, h, g ->
            val bmr = (10.0 * w) + (6.25 * h.toDouble()) - (5.0 * a.toDouble()) + (if (g == "male") 5.0 else -161.0)
            bmr
        },
        combine(activityLevel, goal) { act, gl -> Pair(act, gl) }
    ) { bmr, actGoal ->
        val multiplier = when (actGoal.first) {
            "Lightly Active" -> 1.375
            "Moderately Active" -> 1.55
            "Very Active" -> 1.725
            "Extra Active" -> 1.9
            else -> 1.2
        }
        val tdee = bmr * multiplier
        val target = when (actGoal.second) {
            "Lose" -> tdee - 500
            "Bulk" -> tdee + 300
            else -> tdee
        }
        SettingsStats(bmr, tdee, target, actGoal.second)
    }

    fun saveTheme(theme: String) {
        viewModelScope.launch {
            userPrefs.saveTheme(theme)
        }
    }
 
    fun saveGeminiKey(key: String) {
        viewModelScope.launch {
            userPrefs.saveGeminiKey(key)
        }
    }
 
    fun saveProfile(age: Int, height: Int, gender: String, weight: Double, activity: String, goal: String) {
        viewModelScope.launch {
            userPrefs.saveProfile(age, height, gender, weight, activity, goal)
        }
    }
}

data class SettingsStats(
    val bmr: Double,
    val tdee: Double,
    val targetCals: Double,
    val goal: String
)
