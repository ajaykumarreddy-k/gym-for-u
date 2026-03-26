package com.gymforu.app.ui.scanner

enum class ScanSource {
    BARCODE, QR_FOOD, GEMINI_PHOTO, MANUAL
}

data class FoodResult(
    val name: String,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val servingGrams: Double,
    val source: ScanSource
)
