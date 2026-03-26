package com.gymforu.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.gymforu.app.data.local.UserPreferences
import com.gymforu.app.databinding.ActivityMainBinding
import com.gymforu.app.util.AppTheme
import com.gymforu.app.util.ThemeManager
import com.gymforu.app.di.UserPreferencesEntryPoint
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    @Inject lateinit var userPrefs: UserPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        // 1. Get theme before super.onCreate to apply the correct Style
        val theme = runBlocking {
            val entryPoint = EntryPointAccessors.fromApplication(
                applicationContext, UserPreferencesEntryPoint::class.java
            )
            val savedValue = entryPoint.userPrefs().appTheme.first()
            AppTheme.values().find { it.value == savedValue } ?: AppTheme.SYSTEM
        }
        setTheme(ThemeManager.getThemeResId(theme))
        ThemeManager.applyTheme(theme)

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHost = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHost.navController
        binding.bottomNav.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, dest, _ ->
            binding.bottomNav.visibility = when (dest.id) {
                R.id.scannerFragment -> android.view.View.GONE
                else -> android.view.View.VISIBLE
            }
        }
    }

    fun recreateWithTheme() { recreate() }
}
