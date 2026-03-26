package com.gymforu.app.ui.scanner

import android.graphics.Bitmap
import androidx.lifecycle.*
import com.gymforu.app.data.model.FoodEntry
import com.gymforu.app.data.repository.FoodRepository
import com.gymforu.app.data.repository.GeminiRepository
import com.gymforu.app.data.repository.TFLiteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import javax.inject.Inject

// Success event — just a snackbar message, no dialog
data class LogEvent(val message: String, val isError: Boolean = false)

@HiltViewModel
class ScannerViewModel @Inject constructor(
    private val foodRepo: FoodRepository,
    private val geminiRepo: GeminiRepository,
    private val tfliteRepo: TFLiteRepository
) : ViewModel() {

    private val _logEvent = MutableLiveData<LogEvent?>()
    val logEvent: LiveData<LogEvent?> = _logEvent

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private var lastScanned = ""

    // ── BARCODE SCANNED ──────────────────────────────────────────
    fun onBarcodeDetected(rawValue: String, format: Int) {
        if (rawValue == lastScanned) return
        lastScanned = rawValue

        // Only handle food barcodes — ignore non-food QR content
        if (format == com.google.mlkit.vision.barcode.common.Barcode.FORMAT_QR_CODE) {
            lookupAndAutoLog(rawValue, "QR: $rawValue")
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            try {
                val food = foodRepo.fetchByBarcode(rawValue)
                autoLog(food)
            } catch (e: Exception) {
                try {
                    val food = geminiRepo.lookupFoodByText("food product barcode $rawValue")
                    autoLog(food)
                } catch (e2: Exception) {
                    _logEvent.postValue(LogEvent(
                        "Barcode $rawValue not found. Try AI Photo mode.",
                        isError = true))
                }
            } finally {
                _isLoading.postValue(false)
            }
        }
    }

    // ── AI PHOTO (Local TFLite ONLY) ───────────────────────────────
    fun analyzePhotoAndLog(bitmap: Bitmap) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // 1. Try local TFLite model (fast, offline)
                val localResult = withContext(Dispatchers.Default) {
                    tfliteRepo.classify(bitmap)
                }

                if (localResult != null) {
                    autoLog(localResult)
                } else {
                    _logEvent.postValue(LogEvent(
                        "AI is not confident. Make sure the food is clear in the photo.",
                        isError = true))
                }
            } catch (e: Exception) {
                _logEvent.postValue(LogEvent(
                    "AI processing failed: ${e.message}",
                    isError = true))
            } finally {
                _isLoading.postValue(false)
            }
        }
    }

    private fun lookupAndAutoLog(query: String, displayName: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val food = geminiRepo.lookupFoodByText(query)
                autoLog(food)
            } catch (e: Exception) {
                _logEvent.postValue(LogEvent("Not found: $displayName", isError = true))
            } finally {
                _isLoading.postValue(false)
            }
        }
    }

    private suspend fun autoLog(food: FoodResult) {
        val entry = FoodEntry(
            date = LocalDate.now().toString(),
            foodName = food.name,
            calories = food.calories * (food.servingGrams / 100.0),
            protein = food.protein * (food.servingGrams / 100.0),
            carbs = food.carbs * (food.servingGrams / 100.0),
            fat = food.fat * (food.servingGrams / 100.0),
            servingGrams = food.servingGrams,
            source = food.source.name
        )
        foodRepo.insert(entry)
        val kcal = entry.calories.toInt()
        val src = when (food.source) {
            ScanSource.GEMINI_PHOTO -> "AI"
            ScanSource.QR_FOOD -> "QR"
            else -> "Barcode"
        }
        _logEvent.postValue(LogEvent(
            "${food.name} logged — $kcal kcal ($src)"))
        
        // Reset so same barcode can be re-scanned after 5s
        kotlinx.coroutines.delay(5000)
        lastScanned = ""
    }

    fun clearEvent() { _logEvent.value = null }
}
