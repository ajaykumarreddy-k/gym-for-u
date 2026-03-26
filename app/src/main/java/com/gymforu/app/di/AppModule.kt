package com.gymforu.app.di

import android.content.Context
import androidx.room.Room
import com.gymforu.app.data.local.FoodDao
import com.gymforu.app.data.local.GymForUDatabase
import com.gymforu.app.data.local.StepsDao
import com.gymforu.app.data.network.OpenFoodFactsApi
import com.gymforu.app.data.repository.FoodRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): GymForUDatabase {
        return Room.databaseBuilder(
            context,
            GymForUDatabase::class.java,
            "gymforu_db"
        ).fallbackToDestructiveMigration().build()
    }

    @Provides
    fun provideStepsDao(db: GymForUDatabase): StepsDao = db.stepsDao()

    @Provides
    fun provideFoodDao(db: GymForUDatabase): FoodDao = db.foodDao()

    @Provides
    @Singleton
    fun provideOpenFoodFactsApi(): OpenFoodFactsApi {
        return Retrofit.Builder()
            .baseUrl("https://world.openfoodfacts.org/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OpenFoodFactsApi::class.java)
    }
}
