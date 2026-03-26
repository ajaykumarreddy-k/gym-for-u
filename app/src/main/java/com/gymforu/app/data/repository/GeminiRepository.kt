package com.gymforu.app.data.repository

import android.content.Context
import android.graphics.Bitmap
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import com.gymforu.app.data.local.UserPreferences
import com.gymforu.app.ui.scanner.FoodResult
import com.gymforu.app.ui.scanner.ScanSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeminiRepository @Inject constructor(
    private val userPrefs: UserPreferences
) {
    private val visionPrompt = """
        Step 1: Determine if the image contains REAL_FOOD, a photo of a SCREEN showing food, or NOT_FOOD.
        Step 2: If REAL_FOOD, return ONLY a JSON object with these fields:
        "name" (string), "calories" (double per serving), "protein" (double), 
        "carbs" (double), "fat" (double), "servingGrams" (double).
        Example: {"name": "Apple", "calories": 95, "protein": 0.5, "carbs": 25, "fat": 0.3, "servingGrams": 182}
        If SCREEN, return exactly: {"error": "Please scan real food, not a screen."}
        If NOT_FOOD, return exactly: {"error": "No food detected in image."}
        Do not include markdown or other text.
    """.trimIndent()

    private val textPrompt = """
        Analyze this food description or product. Return ONLY a JSON object with these fields:
        "name" (string), "calories" (double per serving), "protein" (double), 
        "carbs" (double), "fat" (double), "servingGrams" (double).
        Example: {"name": "Maggi Noodles", "calories": 312, "protein": 7, "carbs": 44, "fat": 12, "servingGrams": 70}
        Do not include markdown or other text.
    """.trimIndent()

    suspend fun analyzeFood(bitmap: Bitmap): FoodResult {
        val apiKey = userPrefs.geminiKey.first() ?: throw Exception("Gemini API Key not set")
        val model = GenerativeModel(modelName = "gemini-1.5-flash", apiKey = apiKey)

        val response = model.generateContent(content {
            image(bitmap)
            text(visionPrompt)
        })

        return parseJsonResponse(response.text ?: "", ScanSource.GEMINI_PHOTO)
    }

    suspend fun lookupFoodByText(query: String): FoodResult {
        val apiKey = userPrefs.geminiKey.first() ?: throw Exception("Gemini API Key not set")
        val model = GenerativeModel(modelName = "gemini-1.5-flash", apiKey = apiKey)

        val response = model.generateContent("$textPrompt\n\nFood: $query")
        return parseJsonResponse(response.text ?: "", ScanSource.QR_FOOD)
    }

    private fun parseJsonResponse(jsonStr: String, source: ScanSource): FoodResult {
        // Find JSON boundaries to ignore markdown or conversational filler text
        val start = jsonStr.indexOf("{")
        val end = jsonStr.lastIndexOf("}")
        if (start == -1 || end == -1) throw Exception("AI returned invalid data format")
        
        val cleanJson = jsonStr.substring(start, end + 1).trim()
        val json = JSONObject(cleanJson)
        if (json.has("error")) {
            throw Exception(json.getString("error"))
        }
        return FoodResult(
            name = json.optString("name", "Unknown Food"),
            calories = json.optDouble("calories", 0.0),
            protein = json.optDouble("protein", 0.0),
            carbs = json.optDouble("carbs", 0.0),
            fat = json.optDouble("fat", 0.0),
            servingGrams = json.optDouble("servingGrams", 100.0),
            source = source
        )
    }
}
