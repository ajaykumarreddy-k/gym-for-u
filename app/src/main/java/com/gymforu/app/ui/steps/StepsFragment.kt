package com.gymforu.app.ui.steps

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.github.mikephil.charting.components.LimitLine
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.snackbar.Snackbar
import com.gymforu.app.R
import com.gymforu.app.databinding.FragmentStepsBinding
import dagger.hilt.android.AndroidEntryPoint
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit
 
@AndroidEntryPoint
class StepsFragment : Fragment() {
    private var _binding: FragmentStepsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: StepsViewModel by viewModels()
    private var weekOffset = 0 // 0 = this week, -1 = last week, etc.
 
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStepsBinding.inflate(inflater, container, false)
        return binding.root
    }
 
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupChart()
        setupChipPresets()
        setupWeekNav()
        observeViewModel()
 
        binding.btnLogSteps.setOnClickListener {
            val steps = binding.etSteps.text.toString().toIntOrNull()
            if (steps == null || steps <= 0) {
                showSnack("Enter a valid step count")
                return@setOnClickListener
            }
            viewModel.logSteps(steps)
        }
    }
 
    private fun setupChart() {
        val chart = binding.chartSteps
        val textColor = requireContext().resolveColor(com.google.android.material.R.attr.colorOnSurface)
        val outlineColor = requireContext().resolveColor(com.google.android.material.R.attr.colorOutline)
 
        chart.apply {
            setDrawGridBackground(false)
            setDrawBorders(false)
            description.isEnabled = false
            legend.isEnabled = false
            setScaleEnabled(false)
            setPinchZoom(false)
            setTouchEnabled(false)
            extraBottomOffset = 8f
 
            // X axis
            xAxis.apply {
                setDrawGridLines(false)
                setDrawAxisLine(false)
                this.textColor = outlineColor
                this.textSize = 11f
                granularity = 1f
                position = com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM
                valueFormatter = IndexAxisValueFormatter(
                    listOf("M", "T", "W", "T", "F", "S", "S"))
            }
 
            // Left Y axis
            axisLeft.apply {
                setDrawGridLines(true)
                gridColor = outlineColor and 0x33FFFFFF.toInt()
                setDrawAxisLine(false)
                this.textColor = outlineColor
                this.textSize = 10f
                axisMinimum = 0f
                setLabelCount(4, true)
            }
            axisRight.isEnabled = false
        }
    }
 
    private fun updateChart(weekData: List<StepDayEntry>) {
        val chart = binding.chartSteps
        val primaryColor  = requireContext().resolveColor(com.google.android.material.R.attr.colorPrimary)
        val goalReachedColor = resources.getColor(R.color.steps_bar_goal, requireContext().theme)
        val goalLineColor   = resources.getColor(R.color.steps_goal_line, requireContext().theme)
        val goalSteps = viewModel.dailyGoal
 
        // Each day has 2 bars side-by-side (grouped)
        val actualEntries  = ArrayList<BarEntry>()
        val goalEntries    = ArrayList<BarEntry>()
 
        weekData.forEachIndexed { i, day ->
            actualEntries.add(BarEntry(i.toFloat(), day.steps.toFloat()))
            goalEntries.add(BarEntry(i.toFloat(), goalSteps.toFloat()))
        }
 
        val actualDataSet = BarDataSet(actualEntries, "Steps").apply {
            colors = weekData.mapIndexed { _, day ->
                if (day.steps >= goalSteps) goalReachedColor else primaryColor
            }
            setDrawValues(false)
        }
 
        val goalDataSet = BarDataSet(goalEntries, "Goal").apply {
            color = android.graphics.Color.argb(40, 255, 255, 255)
            setDrawValues(false)
        }
 
        val groupedData = BarData(actualDataSet, goalDataSet).apply {
            barWidth = 0.35f
        }
 
        chart.data = groupedData
        chart.groupBars(0f, 0.1f, 0.05f)
        chart.xAxis.axisMinimum = 0f
        chart.xAxis.axisMaximum = groupedData.getGroupWidth(0.1f, 0.05f) * 7
 
        // Pink goal line
        chart.axisLeft.removeAllLimitLines()
        val ll = LimitLine(goalSteps.toFloat(), "${goalSteps/1000}k").apply {
            lineColor = goalLineColor
            lineWidth = 1.5f
            this.textColor = goalLineColor
            this.textSize = 10f
            enableDashedLine(12f, 6f, 0f)
            labelPosition = LimitLine.LimitLabelPosition.RIGHT_TOP
        }
        chart.axisLeft.addLimitLine(ll)
        chart.invalidate()
    }
 
    private fun setupWeekNav() {
        binding.btnPrevWeek.setOnClickListener { weekOffset--; loadWeek() }
        binding.btnNextWeek.setOnClickListener {
            if (weekOffset < 0) { weekOffset++; loadWeek() }
        }
        binding.btnDatePick.setOnClickListener {
            val picker = MaterialDatePicker.Builder.datePicker()
                .setTitleText("Jump to week")
                .build()
            picker.addOnPositiveButtonClickListener { millis ->
                val picked = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate()
                val today = LocalDate.now()
                weekOffset = ChronoUnit.WEEKS.between(today, picked).toInt()
                loadWeek()
            }
            picker.show(parentFragmentManager, "DATE_PICKER")
        }
    }
 
    private fun loadWeek() {
        binding.tvWeekLabel.text = if (weekOffset == 0) "This week" else "${-weekOffset}w ago"
        viewModel.loadWeek(weekOffset)
    }
 
    private fun setupChipPresets() {
        binding.chip2k.setOnClickListener { binding.etSteps.setText("2000") }
        binding.chip5k.setOnClickListener { binding.etSteps.setText("5000") }
        binding.chip7500.setOnClickListener { binding.etSteps.setText("7500") }
        binding.chip10k.setOnClickListener { binding.etSteps.setText("10000") }
    }
 
    private fun observeViewModel() {
        viewModel.weekData.observe(viewLifecycleOwner) { data ->
            updateChart(data)
            val avg = data.map { it.steps }.average().toInt()
            binding.tvAvgSteps.text = "%,d".format(avg)
            val daysHit = data.count { it.steps >= viewModel.dailyGoal }
            val total   = data.sumOf { it.steps }
            binding.tvGoalSummary.text =
                "You hit your goal on $daysHit days, and took a total of %,d steps".format(total)
        }
 
        viewModel.todayEntry.observe(viewLifecycleOwner) { e ->
            binding.tvStepsToday.text = "%,d".format(e?.steps ?: 0)
            binding.tvDistance.text = "%.2f km".format(e?.distanceKm ?: 0.0)
            binding.tvStepCalories.text = "${(e?.caloriesBurned ?: 0.0).toInt()} kcal"
        }
 
        viewModel.logResult.observe(viewLifecycleOwner) { msg ->
            msg?.let { showSnack(it); viewModel.clearLogResult() }
        }
    }
 
    private fun showSnack(msg: String) {
        Snackbar.make(binding.root, msg, Snackbar.LENGTH_SHORT)
            .setAnchorView(requireActivity().findViewById(R.id.bottom_nav))
            .setBackgroundTint(requireContext().resolveColor(
                com.google.android.material.R.attr.colorPrimaryContainer))
            .setTextColor(requireContext().resolveColor(
                com.google.android.material.R.attr.colorOnPrimaryContainer))
            .show()
    }
 
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
 
fun Context.resolveColor(attr: Int): Int {
    val ta = obtainStyledAttributes(intArrayOf(attr))
    val color = ta.getColor(0, 0)
    ta.recycle()
    return color
}
