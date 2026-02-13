package com.example.weatherapp.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val URL = "https://api.openweathermap.org/data/2.5/"

    val weatherApi : WeatherApi by lazy{
        Retrofit.Builder().baseUrl(URL).addConverterFactory(GsonConverterFactory.create())
            .build().create(WeatherApi::class.java)
    }
}