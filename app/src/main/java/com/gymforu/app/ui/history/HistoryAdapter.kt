package com.gymforu.app.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gymforu.app.data.model.StepEntry
import com.gymforu.app.databinding.ItemHistoryBinding
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class HistoryAdapter : ListAdapter<StepEntry, HistoryAdapter.VH>(DIFF) {

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<StepEntry>() {
            override fun areItemsTheSame(a: StepEntry, b: StepEntry) = a.date == b.date
            override fun areContentsTheSame(a: StepEntry, b: StepEntry) = a == b
        }
        private const val GOAL = 10_000
    }

    inner class VH(private val b: ItemHistoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(entry: StepEntry) {
            val date = LocalDate.parse(entry.date)
            b.tvDay.text = date.dayOfMonth.toString()
            b.tvMonth.text = date.format(DateTimeFormatter.ofPattern("MMM"))
            b.tvSteps.text = "%,d steps".format(entry.steps)
            b.tvMeta.text = "%.2f km · %d kcal".format(entry.distanceKm, entry.caloriesBurned.toInt())
            if (entry.steps >= GOAL) {
                b.chipGoal.visibility = android.view.View.VISIBLE
                b.chipGoal.text = "Goal ✓"
            } else {
                b.chipGoal.visibility = android.view.View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
        ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))
}
