package com.example.appnewsalandalus.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class TiempoResponse(
    @SerializedName("name") val name: String,
    @SerializedName("main") val main: MainInfo,
    @SerializedName("weather") val weather: List<WeatherInfo>,
    @SerializedName("wind") val wind: WindInfo
) : Serializable

data class MainInfo(
    @SerializedName("temp") val temp: Float,
    @SerializedName("humidity") val humidity: Int
) : Serializable

data class WeatherInfo(
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String
) : Serializable

data class WindInfo(
    @SerializedName("speed") val speed: Float
) : Serializable
