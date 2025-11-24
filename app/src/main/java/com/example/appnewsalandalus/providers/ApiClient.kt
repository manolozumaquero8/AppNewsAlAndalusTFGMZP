package com.example.appnewsalandalus.providers

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private const val BASE_URL = "https://newsapi.org/"
    private const val BASE_URL_TIEMPO = "https://api.openweathermap.org/data/2.5/"

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val retrofitTiempo = Retrofit.Builder()
        .baseUrl(BASE_URL_TIEMPO)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiClient: NewsApiService = retrofit.create(NewsApiService::class.java)
    val tiempoApiClient: TiempoService = retrofitTiempo.create(TiempoService::class.java)
}







