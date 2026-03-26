package com.gymforu.app.ui.dashboard
 
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.gymforu.app.R
import com.gymforu.app.databinding.FragmentDashboardBinding
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.abs
 
import androidx.activity.result.contract.ActivityResultContracts
 
@AndroidEntryPoint
class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()
    private val clockHandler = Handler(Looper.getMainLooper())
    private val clockRunnable = object : Runnable {
        override fun run() {
            updateClock()
            clockHandler.postDelayed(this, 1000)
        }
    }
 
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }
 
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        clockHandler.post(clockRunnable)
 
        viewModel.todaySteps.observe(viewLifecycleOwner) { entry ->
            binding.tvStepsToday.text = "%,d steps".format(entry?.steps ?: 0)
            binding.tvDistanceToday.text = "%.2f km".format(entry?.distanceKm ?: 0.0)
            binding.tvCaloriesToday.text = "${(entry?.caloriesBurned ?: 0.0).toInt()} kcal"
        }
 
        viewModel.todayProgress.observe(viewLifecycleOwner) { (intake, target) ->
            binding.tvIntakeToday.text = "$intake / $target kcal"
            
            val progress = if (target > 0) ((intake.toDouble() / target.toDouble()) * 100).toInt().coerceIn(0, 100) else 0
            binding.progressIntake.progress = progress
            
            // Color changes logic
            if (intake >= target) {
                binding.progressIntake.setIndicatorColor(android.graphics.Color.parseColor("#B3261E"))
                binding.tvIntakeToday.setTextColor(android.graphics.Color.parseColor("#B3261E"))
            } else if (intake >= target - 200) {
                binding.progressIntake.setIndicatorColor(android.graphics.Color.parseColor("#F9A825")) // Orange
                val typedValue = android.util.TypedValue()
                requireContext().theme.resolveAttribute(com.google.android.material.R.attr.colorPrimary, typedValue, true)
                binding.tvIntakeToday.setTextColor(typedValue.data)
            } else {
                val typedValue = android.util.TypedValue()
                requireContext().theme.resolveAttribute(com.google.android.material.R.attr.colorPrimary, typedValue, true)
                binding.progressIntake.setIndicatorColor(typedValue.data)
                binding.tvIntakeToday.setTextColor(typedValue.data)
            }
        }
 
        viewModel.todayMacros.observe(viewLifecycleOwner) { (p, c, f) ->
            binding.tvP.text = "P ${p}g"
            binding.tvC.text = "C ${c}g"
            binding.tvF.text = "F ${f}g"
        }
 
        viewModel.weeklyStats.observe(viewLifecycleOwner) { stats ->
            binding.tvAvgCals.text = "${stats.avgDailyIntake} kcal"
            binding.tvTotalCals.text = "${stats.totalCalsBurned.toInt()} kcal"
 
            val delta = stats.estimatedWeightDeltaKg
            if (delta == null) {
                binding.tvWeightDelta.text = "-- kg"
                binding.tvWeightLabel.text = "Log food to see estimate"
            } else {
                val sign = if (delta > 0) "▼ " else if (delta < 0) "▲ " else "= "
                binding.tvWeightDelta.text = "$sign%.2f kg".format(abs(delta))
                binding.tvWeightLabel.text = when {
                    delta > 0.1  -> "Est. weight loss this week"
                    delta < -0.1 -> "Est. weight gain this week"
                    else         -> "Est. maintenance this week"
                }
            }
        }
 
        binding.btnGoSteps.setOnClickListener {
            findNavController().navigate(R.id.stepsFragment)
        }
        binding.btnGoScanner.setOnClickListener {
            findNavController().navigate(R.id.scannerFragment)
        }
        binding.btnAiFood.setOnClickListener {
            val args = Bundle().apply { putBoolean("photo_mode", true) }
            findNavController().navigate(R.id.scannerFragment, args)
        }

        // Intake card click → go to History
        binding.cardIntake.setOnClickListener {
            requireActivity().findViewById<com.google.android.material.bottomnavigation.BottomNavigationView>(
                R.id.bottom_nav
            )?.selectedItemId = R.id.historyFragment
        }
        }
 
    private fun updateClock() {
        val now = Date()
        binding.tvClock.text = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now)
        binding.tvDate.text = SimpleDateFormat("EEEE, d MMMM yyyy", Locale.getDefault()).format(now)
    }
 
    override fun onDestroyView() {
        super.onDestroyView()
        clockHandler.removeCallbacks(clockRunnable)
        _binding = null
    }
}
