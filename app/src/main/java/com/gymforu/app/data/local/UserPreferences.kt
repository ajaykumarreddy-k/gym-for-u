package com.gymforu.app.data.local
 
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
 
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")
 
@Singleton
class UserPreferences @Inject constructor(@ApplicationContext context: Context) {
    private val dataStore = context.dataStore
 
    val APP_THEME_KEY = stringPreferencesKey("app_theme")
    val WEIGHT_KG_KEY = doublePreferencesKey("weight_kg")
    val GEMINI_KEY = stringPreferencesKey("gemini_key")
    val AGE_KEY = intPreferencesKey("age")
    val HEIGHT_CM_KEY = intPreferencesKey("height_cm")
    val GENDER_KEY = stringPreferencesKey("gender")
    val ACTIVITY_KEY = stringPreferencesKey("activity")
    val GOAL_KEY = stringPreferencesKey("goal")
 
    val appTheme: Flow<String> = dataStore.data.map { it[APP_THEME_KEY] ?: "system" }
    val weightKg: Flow<Double> = dataStore.data.map { it[WEIGHT_KG_KEY] ?: 70.0 }
    val geminiKey: Flow<String?> = dataStore.data.map { it[GEMINI_KEY] }
    val age: Flow<Int> = dataStore.data.map { it[AGE_KEY] ?: 25 }
    val heightCm: Flow<Int> = dataStore.data.map { it[HEIGHT_CM_KEY] ?: 170 }
    val gender: Flow<String> = dataStore.data.map { it[GENDER_KEY] ?: "male" }
    val activityLevel: Flow<String> = dataStore.data.map { it[ACTIVITY_KEY] ?: "Sedentary" }
    val goal: Flow<String> = dataStore.data.map { it[GOAL_KEY] ?: "Maintain" }
 
    suspend fun saveTheme(theme: String) {
        dataStore.edit { it[APP_THEME_KEY] = theme }
    }
 
    suspend fun saveWeight(weight: Double) {
        dataStore.edit { it[WEIGHT_KG_KEY] = weight }
    }

    suspend fun saveGeminiKey(key: String) {
        dataStore.edit { it[GEMINI_KEY] = key }
    }

    suspend fun saveProfile(age: Int, height: Int, gender: String, weight: Double, activity: String, goal: String) {
        dataStore.edit {
            it[AGE_KEY] = age
            it[HEIGHT_CM_KEY] = height
            it[GENDER_KEY] = gender
            it[WEIGHT_KG_KEY] = weight
            it[ACTIVITY_KEY] = activity
            it[GOAL_KEY] = goal
        }
    }
}
