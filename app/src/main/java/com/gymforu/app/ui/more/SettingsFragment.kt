package com.gymforu.app.ui.more
 
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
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
 
@AndroidEntryPoint
class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SettingsViewModel by viewModels()

    private var selectedGoal = "Maintain"
 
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
                (requireActivity() as MainActivity).recreateWithTheme()
            }
        }
    }
 
    private fun getPrimaryColor(): Int {
        val typedValue = android.util.TypedValue()
        requireContext().theme.resolveAttribute(com.google.android.material.R.attr.colorPrimary, typedValue, true)
        return typedValue.data
    }

    private fun getPrimaryContainerColor(): Int {
        val typedValue = android.util.TypedValue()
        requireContext().theme.resolveAttribute(com.google.android.material.R.attr.colorPrimaryContainer, typedValue, true)
        return typedValue.data
    }

    private fun getOutlineColor(): Int {
        val typedValue = android.util.TypedValue()
        requireContext().theme.resolveAttribute(com.google.android.material.R.attr.colorOutline, typedValue, true)
        return typedValue.data
    }
 
    private fun selectGoal(goal: String) {
        selectedGoal = goal
        val primary = getPrimaryColor()
        val outline = getOutlineColor()
        val primaryContainer = getPrimaryContainerColor()
        
        binding.cardGoalDeficit.strokeColor = if (goal == "Lose") primary else outline
        binding.cardGoalDeficit.setCardBackgroundColor(if (goal == "Lose") primaryContainer else Color.TRANSPARENT)
        
        binding.cardGoalMaintain.strokeColor = if (goal == "Maintain") primary else outline
        binding.cardGoalMaintain.setCardBackgroundColor(if (goal == "Maintain") primaryContainer else Color.TRANSPARENT)
        
        binding.cardGoalBulk.strokeColor = if (goal == "Bulk") primary else outline
        binding.cardGoalBulk.setCardBackgroundColor(if (goal == "Bulk") primaryContainer else Color.TRANSPARENT)
    }

    private fun setupProfile() {
        val activities = arrayOf("Sedentary", "Lightly Active", "Moderately Active", "Very Active", "Extra Active")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, activities)
        binding.acvActivity.setAdapter(adapter)

        viewLifecycleOwner.lifecycleScope.launch {
            binding.etAge.setText(viewModel.age.first().toString())
            binding.etHeight.setText(viewModel.heightCm.first().toString())
            binding.etWeight.setText(viewModel.weightKg.first().toString())
            binding.acvActivity.setText(viewModel.activityLevel.first(), false)
            if (viewModel.gender.first() == "male") binding.rbMale.isChecked = true 
            else binding.rbFemale.isChecked = true

            selectGoal(viewModel.goal.first())
        }

        binding.cardGoalDeficit.setOnClickListener { selectGoal("Lose") }
        binding.cardGoalMaintain.setOnClickListener { selectGoal("Maintain") }
        binding.cardGoalBulk.setOnClickListener { selectGoal("Bulk") }

        binding.btnSaveProfile.setOnClickListener {
            val age = binding.etAge.text.toString().toIntOrNull() ?: 25
            val height = binding.etHeight.text.toString().toIntOrNull() ?: 170
            val weight = binding.etWeight.text.toString().toDoubleOrNull() ?: 70.0
            val activity = binding.acvActivity.text.toString().takeIf { it.isNotEmpty() } ?: "Sedentary"
            val gender = if (binding.rbMale.isChecked) "male" else "female"
            
            viewModel.saveProfile(age, height, gender, weight, activity, selectedGoal)

            // Calculate and show results immediately
            viewLifecycleOwner.lifecycleScope.launch {
                val stats = viewModel.profileStats.first()
                binding.cardTargetResult.visibility = View.VISIBLE
                binding.tvDailyTarget.text = "${stats.targetCals.toInt()} kcal"
                binding.tvBmrLine.text = "BMR: ${stats.bmr.toInt()} kcal / day"
                binding.tvTdeeLine.text = "TDEE: ${stats.tdee.toInt()} kcal / day"
                
                binding.tvGoalBadge.text = when (stats.goal) {
                    "Lose" -> "Deficit"
                    "Bulk" -> "Surplus"
                    else -> "Maintain"
                }

                val targetDelta = stats.targetCals - stats.tdee
                val weightDeltaPerWeek = (targetDelta * 7) / 7700.0
                
                binding.tvWeeklyEst.text = if (targetDelta < 0) {
                    "Est. weight loss: %.2f kg/week".format(-weightDeltaPerWeek)
                } else if (targetDelta > 0) {
                    "Est. weight gain: %.2f kg/week".format(weightDeltaPerWeek)
                } else {
                    "Est. weight maintain"
                }
            }

            android.widget.Toast.makeText(requireContext(), "Profile updated", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
 
    private fun setupGeminiKey() {
        viewLifecycleOwner.lifecycleScope.launch {
            binding.etApiKey.setText(viewModel.geminiKey.first() ?: "")
        }
        binding.btnSaveApiKey.setOnClickListener {
            val key = binding.etApiKey.text.toString().trim()
            if (key.isNotEmpty()) {
                viewModel.saveGeminiKey(key)
                android.widget.Toast.makeText(requireContext(), "Key saved", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
 
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
