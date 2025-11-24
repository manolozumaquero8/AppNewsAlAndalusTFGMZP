package com.example.appnewsalandalus.providers

import com.example.appnewsalandalus.models.TiempoResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TiempoService {
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "es"
    ): Response<TiempoResponse>
}
