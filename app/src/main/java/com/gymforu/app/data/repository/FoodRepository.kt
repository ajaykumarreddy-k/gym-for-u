package com.gymforu.app.data.repository

import com.gymforu.app.data.local.FoodDao
import com.gymforu.app.data.model.FoodEntry
import com.gymforu.app.data.network.OpenFoodFactsApi
import com.gymforu.app.ui.scanner.FoodResult
import com.gymforu.app.ui.scanner.ScanSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FoodRepository @Inject constructor(
    private val api: OpenFoodFactsApi,
    private val foodDao: FoodDao
) {
    suspend fun fetchByBarcode(barcode: String): FoodResult {
        val resp = api.getProduct(barcode)
        val product = resp.product ?: throw Exception("Not found in Open Food Facts")
        val n = product.nutriments
        val name = product.productName ?: product.genericName ?: "Unknown product"
        return FoodResult(
            name = name,
            calories = n.energyKcal100g ?: 0.0,
            protein = n.proteins100g ?: 0.0,
            carbs = n.carbs100g ?: 0.0,
            fat = n.fat100g ?: 0.0,
            servingGrams = product.servingSize
                ?.filter { it.isDigit() || it == '.' }
                ?.toDoubleOrNull() ?: 100.0,
            source = ScanSource.BARCODE
        )
    }

    suspend fun insert(entry: FoodEntry) = foodDao.insert(entry)
    suspend fun delete(entry: FoodEntry) = foodDao.delete(entry)
    fun getEntriesForDate(date: String): Flow<List<FoodEntry>> =
        foodDao.getEntriesForDate(date)
    fun getEntriesInRange(from: String, to: String): Flow<List<FoodEntry>> =
        foodDao.getEntriesInRange(from, to)
}
