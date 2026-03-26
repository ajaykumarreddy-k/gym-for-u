package com.gymforu.app.util
 
import androidx.appcompat.app.AppCompatDelegate
import com.gymforu.app.R
 
enum class AppTheme(val value: String) {
    LIGHT("light"),
    DARK("dark"),
    AMOLED("amoled"),
    SYSTEM("system")
}
 
object ThemeManager {
 
    fun applyTheme(theme: AppTheme) {
        when (theme) {
            AppTheme.LIGHT  -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_NO)
            AppTheme.DARK,
            AppTheme.AMOLED -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_YES)
            AppTheme.SYSTEM -> AppCompatDelegate.setDefaultNightMode(
                AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
        }
    }
 
    // AMOLED needs Activity recreation with explicit theme override
    fun getThemeResId(theme: AppTheme): Int = when (theme) {
        AppTheme.LIGHT  -> R.style.Theme_GymForU
        AppTheme.DARK   -> R.style.Theme_GymForU_Dark
        AppTheme.AMOLED -> R.style.Theme_GymForU_AMOLED
        AppTheme.SYSTEM -> R.style.Theme_GymForU
    }
}
