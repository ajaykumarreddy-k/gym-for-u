package com.gymforu.app.ui.history

import androidx.lifecycle.*
import com.gymforu.app.data.model.FoodEntry
import com.gymforu.app.data.repository.FoodRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DaySummary(
    val totalCalories: Double = 0.0,
    val totalProtein: Double = 0.0,
    val totalCarbs: Double = 0.0,
    val totalFat: Double = 0.0
)

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val foodRepo: FoodRepository
) : ViewModel() {

    private val _date = MutableStateFlow("")
    
    val entries: LiveData<List<FoodEntry>> = _date.flatMapLatest { date ->
        foodRepo.getEntriesForDate(date)
    }.asLiveData()

    val daySummary: LiveData<DaySummary> = entries.map { list ->
        DaySummary(
            totalCalories = list.sumOf { it.calories },
            totalProtein = list.sumOf { it.protein },
            totalCarbs = list.sumOf { it.carbs },
            totalFat = list.sumOf { it.fat }
        )
    }

    private var lastDeleted: FoodEntry? = null

    fun loadForDate(date: String) {
        _date.value = date
    }

    fun deleteEntry(entry: FoodEntry) {
        lastDeleted = entry
        viewModelScope.launch {
            foodRepo.delete(entry)
        }
    }

    fun undoDelete() {
        val entry = lastDeleted ?: return
        viewModelScope.launch {
            foodRepo.insert(entry)
            lastDeleted = null
        }
    }
}
