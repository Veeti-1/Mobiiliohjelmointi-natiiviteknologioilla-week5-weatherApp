package com.example.weatherapp.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val weather:List<Weather>,
    val main : Main,
    val wind: Double,
    val name: String,
    val sys :Sys
)

data class Weather(
    val id : Int,
    val main: String,
    val description: String,
    val icon:String
)

data class Main(
    val temp: Double,
    val feelsLike: Double,
    val tempMin: Double,
    val tempMax:Double,
    val pressure:Int,
    val humidity: Int
)

data class Sys(
    val country: String,
    val sunrise:Long,
    val sunset:Long
)