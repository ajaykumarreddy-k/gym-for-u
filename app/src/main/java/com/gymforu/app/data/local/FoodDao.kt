package com.gymforu.app.data.local

import androidx.room.*
import com.gymforu.app.data.model.FoodEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodDao {
    @Insert
    suspend fun insert(entry: FoodEntry)

    @Delete
    suspend fun delete(entry: FoodEntry)

    @Query("SELECT * FROM food_entries WHERE date = :date ORDER BY id DESC")
    fun getEntriesForDate(date: String): Flow<List<FoodEntry>>

    @Query("SELECT * FROM food_entries WHERE date BETWEEN :from AND :to ORDER BY date DESC, id DESC")
    fun getEntriesInRange(from: String, to: String): Flow<List<FoodEntry>>
}
