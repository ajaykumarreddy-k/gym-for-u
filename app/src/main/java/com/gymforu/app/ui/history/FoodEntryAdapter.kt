package com.gymforu.app.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.gymforu.app.R
import com.gymforu.app.data.model.FoodEntry
import com.gymforu.app.databinding.ItemFoodEntryBinding

class FoodEntryAdapter(
    private val onLongPress: (FoodEntry) -> Unit
) : ListAdapter<FoodEntry, FoodEntryAdapter.VH>(DIFF) {

    inner class VH(val b: ItemFoodEntryBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, t: Int) = VH(
        ItemFoodEntryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(h: VH, pos: Int) {
        val e = getItem(pos)
        h.b.apply {
            tvFoodName.text = e.foodName
            tvServing.text = "${e.servingGrams.toInt()}g"
            tvCalories.text = "${e.calories.toInt()} kcal"
            tvProteinChip.text = "P ${"%.1f".format(e.protein)}g"
            tvCarbsChip.text = "C ${"%.1f".format(e.carbs)}g"
            tvFatChip.text = "F ${"%.1f".format(e.fat)}g"

            ivSourceIcon.setImageResource(when (e.source) {
                "GEMINI_PHOTO" -> R.drawable.ic_camera
                "QR_FOOD" -> R.drawable.ic_qr_code
                else -> R.drawable.ic_barcode_scan
            })

            root.setOnLongClickListener { onLongPress(e); true }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<FoodEntry>() {
            override fun areItemsTheSame(a: FoodEntry, b: FoodEntry) = a.id == b.id
            override fun areContentsTheSame(a: FoodEntry, b: FoodEntry) = a == b
        }
    }
}
