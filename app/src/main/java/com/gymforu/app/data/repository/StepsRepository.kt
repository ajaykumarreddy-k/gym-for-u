package com.gymforu.app.data.repository
 
import com.gymforu.app.data.local.StepsDao
import com.gymforu.app.data.model.StepEntry
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton
 
@Singleton
class StepsRepository @Inject constructor(private val dao: StepsDao) {
    fun getForDate(date: String): Flow<StepEntry?> = dao.getForDate(date)
    fun getForDates(dates: List<String>): Flow<List<StepEntry>> = dao.getForDates(dates)
    fun getAllByDateDesc(): Flow<List<StepEntry>> = dao.getAllByDateDesc()
    suspend fun upsert(entry: StepEntry) = dao.upsert(entry)
}
