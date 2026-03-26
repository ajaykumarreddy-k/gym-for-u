package com.gymforu.app.ui.more
 
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gymforu.app.data.local.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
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

    fun saveWeight(weight: Double) {
        viewModelScope.launch {
            userPrefs.saveWeight(weight)
        }
    }

    fun saveProfile(age: Int, height: Int, gender: String) {
        viewModelScope.launch {
            userPrefs.saveProfile(age, height, gender)
        }
    }
}
