package com.gymforu.app.data.network

import com.google.gson.annotations.SerializedName
import retrofit2.http.GET
import retrofit2.http.Path

interface OpenFoodFactsApi {
    @GET("product/{barcode}.json?fields=product_name,generic_name,nutriments,serving_size")
    suspend fun getProduct(
        @Path("barcode") barcode: String
    ): OFFResponse
}

data class OFFResponse(val product: OFFProduct?)

data class OFFProduct(
    @SerializedName("product_name") val productName: String?,
    @SerializedName("generic_name") val genericName: String?,
    @SerializedName("serving_size") val servingSize: String?,
    val nutriments: OFFNutriments
)

data class OFFNutriments(
    @SerializedName("energy-kcal_100g") val energyKcal100g: Double?,
    @SerializedName("proteins_100g") val proteins100g: Double?,
    @SerializedName("carbohydrates_100g") val carbs100g: Double?,
    @SerializedName("fat_100g") val fat100g: Double?
)
