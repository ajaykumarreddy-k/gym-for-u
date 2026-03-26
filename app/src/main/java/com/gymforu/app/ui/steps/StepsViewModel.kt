package com.gymforu.app.ui.steps
 
import androidx.lifecycle.*
import com.gymforu.app.data.model.StepEntry
import com.gymforu.app.data.model.stepsToCalories
import com.gymforu.app.data.model.stepsToKm
import com.gymforu.app.data.repository.StepsRepository
import com.gymforu.app.data.local.UserPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters
import javax.inject.Inject
 
data class StepDayEntry(val date: String, val steps: Int)
 
@HiltViewModel
class StepsViewModel @Inject constructor(
    private val stepsRepo: StepsRepository,
    private val prefs: UserPreferences
) : ViewModel() {
 
    val dailyGoal = 10_000
 
    private val _weekData = MutableLiveData<List<StepDayEntry>>()
    val weekData: LiveData<List<StepDayEntry>> = _weekData
 
    private val _todayEntry = MutableLiveData<StepEntry?>()
    val todayEntry: LiveData<StepEntry?> = _todayEntry
 
    private val _logResult = MutableLiveData<String?>()
    val logResult: LiveData<String?> = _logResult
 
    init { loadWeek(0) }
 
    fun loadWeek(offset: Int) {
        viewModelScope.launch {
            val today = LocalDate.now().plusWeeks(offset.toLong())
            val monday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
            val days = (0..6).map { monday.plusDays(it.toLong()).toString() }
            val entries = days.map { date ->
                val e = stepsRepo.getForDate(date).first()
                StepDayEntry(date, e?.steps ?: 0)
            }
            _weekData.postValue(entries)
            val todayStr = LocalDate.now().toString()
            _todayEntry.postValue(stepsRepo.getForDate(todayStr).first())
        }
    }
 
    fun logSteps(steps: Int) {
        viewModelScope.launch {
            val weight = prefs.weightKg.first()
            val entry = StepEntry(
                date = LocalDate.now().toString(),
                steps = steps,
                distanceKm = stepsToKm(steps),
                caloriesBurned = stepsToCalories(steps, weight)
            )
            stepsRepo.upsert(entry)
            val km = stepsToKm(steps)
            val kcal = stepsToCalories(steps, weight).toInt()
            _logResult.postValue(
                "%,d steps logged — %.2f km, %d kcal burned".format(steps, km, kcal))
            loadWeek(0)
        }
    }
 
    fun clearLogResult() { _logResult.value = null }
}
