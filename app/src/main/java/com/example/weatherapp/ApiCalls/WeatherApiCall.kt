package com.example.weatherapp.ApiCalls


import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance
import com.example.weatherapp.data.remote.WeatherApi
import com.example.weatherapp.util.Result

class WeatherApiCall(
    private val apiService: WeatherApi = RetrofitInstance.weatherApi
) {
 private val apikey=BuildConfig.API_KEY

    suspend fun getWeather(city: String):Result<WeatherResponse>{
        return try{
            val response = apiService.getWeather(city,apikey)
            Result.Success(response)

        }catch (e: Exception) {
            Result.Error(e)
        }

    }
}