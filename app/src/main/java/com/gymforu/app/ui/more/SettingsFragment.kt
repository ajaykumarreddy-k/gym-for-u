package com.gymforu.app.ui.more
 
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.gymforu.app.MainActivity
import com.gymforu.app.R
import com.gymforu.app.databinding.FragmentSettingsBinding
import com.gymforu.app.util.AppTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
 
@AndroidEntryPoint
class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SettingsViewModel by viewModels()
 
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }
 
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupThemePicker()
        setupGeminiKey()
        setupProfile()
    }

 
    private fun setupThemePicker() {
        viewLifecycleOwner.lifecycleScope.launch {
            val currentTheme = viewModel.appTheme.first()
            binding.rgTheme.check(when (currentTheme) {
                "light"  -> R.id.rb_light
                "dark"   -> R.id.rb_dark
                "amoled" -> R.id.rb_amoled
                else     -> R.id.rb_system
            })
 
            binding.rgTheme.setOnCheckedChangeListener { _, checkedId ->
                val theme = when (checkedId) {
                    R.id.rb_light  -> AppTheme.LIGHT
                    R.id.rb_dark   -> AppTheme.DARK
                    R.id.rb_amoled -> AppTheme.AMOLED
                    else           -> AppTheme.SYSTEM
                }
                viewModel.saveTheme(theme.value)
                // Apply immediately — recreate activity with new theme
                (requireActivity() as MainActivity).recreateWithTheme()
            }
        }
    }
 
    private fun setupProfile() {
        viewLifecycleOwner.lifecycleScope.launch {
            binding.etAge.setText(viewModel.age.first().toString())
            binding.etHeight.setText(viewModel.heightCm.first().toString())
            if (viewModel.gender.first() == "male") binding.rbMale.isChecked = true 
            else binding.rbFemale.isChecked = true
        }

        binding.btnSaveProfile.setOnClickListener {
            val age = binding.etAge.text.toString().toIntOrNull() ?: 25
            val height = binding.etHeight.text.toString().toIntOrNull() ?: 170
            val gender = if (binding.rbMale.isChecked) "male" else "female"
            viewModel.saveProfile(age, height, gender)
            android.widget.Toast.makeText(requireContext(), "Profile updated", android.widget.Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupGeminiKey() {
        viewLifecycleOwner.lifecycleScope.launch {
            binding.etGeminiKey.setText(viewModel.geminiKey.first() ?: "")
        }
        binding.btnSaveKey.setOnClickListener {
            val key = binding.etGeminiKey.text.toString().trim()
            if (key.isNotEmpty()) {
                viewModel.saveGeminiKey(key)
                android.widget.Toast.makeText(requireContext(), "Key saved", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
