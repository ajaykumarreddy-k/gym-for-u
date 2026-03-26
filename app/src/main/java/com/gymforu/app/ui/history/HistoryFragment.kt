package com.gymforu.app.ui.history

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.gymforu.app.R
import com.gymforu.app.data.model.FoodEntry
import com.gymforu.app.databinding.FragmentHistoryBinding
import dagger.hilt.android.AndroidEntryPoint
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@AndroidEntryPoint
class HistoryFragment : Fragment() {
    private var _b: FragmentHistoryBinding? = null
    private val b get() = _b!!
    private val vm: HistoryViewModel by viewModels()
    private lateinit var adapter: FoodEntryAdapter
    private var currentDate = LocalDate.now()
    private val fmt = DateTimeFormatter.ofPattern("EEE, d MMM")

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _b = FragmentHistoryBinding.inflate(i, c, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
        setupDateNav()
        loadDate()
        observeViewModel()

        b.btnGoScan.setOnClickListener {
            findNavController().navigate(R.id.scannerFragment)
        }
    }

    private fun setupRecycler() {
        adapter = FoodEntryAdapter { entry ->
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Remove entry?")
                .setMessage("${entry.foodName} — ${entry.calories.toInt()} kcal")
                .setPositiveButton("Delete") { _, _ -> doDelete(entry) }
                .setNegativeButton("Cancel", null)
                .show()
        }
        b.rvFoodEntries.adapter = adapter

        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(rv: RecyclerView, vh: RecyclerView.ViewHolder, t: RecyclerView.ViewHolder) = false
            override fun onSwiped(vh: RecyclerView.ViewHolder, dir: Int) {
                doDelete(adapter.currentList[vh.adapterPosition])
            }
        }).attachToRecyclerView(b.rvFoodEntries)
    }

    private fun doDelete(entry: FoodEntry) {
        vm.deleteEntry(entry)
        Snackbar.make(b.root, "Removed ${entry.foodName}", Snackbar.LENGTH_SHORT)
            .setAnchorView(requireActivity().findViewById(R.id.bottom_nav))
            .setAction("Undo") { vm.undoDelete() }
            .show()
    }

    private fun setupDateNav() {
        updateLabel()
        b.btnPrevDay.setOnClickListener {
            currentDate = currentDate.minusDays(1)
            updateLabel()
            loadDate()
        }
        b.btnNextDay.setOnClickListener {
            if (currentDate < LocalDate.now()) {
                currentDate = currentDate.plusDays(1)
                updateLabel()
                loadDate()
            }
        }
    }

    private fun updateLabel() {
        b.tvHistoryDate.text = when (currentDate) {
            LocalDate.now() -> "Today"
            LocalDate.now().minusDays(1) -> "Yesterday"
            else -> currentDate.format(fmt)
        }
    }

    private fun loadDate() {
        vm.loadForDate(currentDate.toString())
    }

    private fun observeViewModel() {
        vm.entries.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            val empty = list.isEmpty()
            b.layoutEmpty.visibility = if (empty) View.VISIBLE else View.GONE
            b.rvFoodEntries.visibility = if (empty) View.GONE else View.VISIBLE
            b.cardDaySummary.visibility = if (empty) View.GONE else View.VISIBLE
        }
        vm.daySummary.observe(viewLifecycleOwner) { s ->
            b.tvTotalCals.text = "${s.totalCalories.toInt()} kcal"
            b.tvTotalProtein.text = "P ${s.totalProtein.toInt()}g"
            b.tvTotalCarbs.text = "C ${s.totalCarbs.toInt()}g"
            b.tvTotalFat.text = "F ${s.totalFat.toInt()}g"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
