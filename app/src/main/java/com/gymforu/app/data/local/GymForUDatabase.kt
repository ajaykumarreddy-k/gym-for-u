package com.gymforu.app.data.local
 
import androidx.room.*
import com.gymforu.app.data.model.FoodEntry
import com.gymforu.app.data.model.StepEntry
import kotlinx.coroutines.flow.Flow
 
@Dao
interface StepsDao {
    @Query("SELECT * FROM steps WHERE date = :date")
    fun getForDate(date: String): Flow<StepEntry?>
 
    @Query("SELECT * FROM steps WHERE date IN (:dates)")
    fun getForDates(dates: List<String>): Flow<List<StepEntry>>
 
    @Upsert
    suspend fun upsert(entry: StepEntry)

    @Query("SELECT * FROM steps ORDER BY date DESC")
    fun getAllByDateDesc(): Flow<List<StepEntry>>

    @Query("SELECT * FROM steps WHERE date >= :from ORDER BY date ASC")
    fun getFromDate(from: String): Flow<List<StepEntry>>

}

@Database(entities = [StepEntry::class, FoodEntry::class], version = 3, exportSchema = false)
abstract class GymForUDatabase : RoomDatabase() {
    abstract fun stepsDao(): StepsDao
    abstract fun foodDao(): FoodDao
}
