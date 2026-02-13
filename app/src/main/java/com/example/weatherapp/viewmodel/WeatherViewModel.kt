package com.example.weatherapp.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.ApiCalls.WeatherApiCall
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance.weatherApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.weatherapp.util.Result
class WeatherViewModel(
    private val weatherApiCall : WeatherApiCall = WeatherApiCall()
): ViewModel() {
    private val _weatherState = MutableStateFlow<Result<WeatherResponse>>(Result.Loading)

    val weatherState: StateFlow<Result<WeatherResponse>> = _weatherState

    fun search(city: String){
        if (city.isEmpty())return;
        viewModelScope.launch{
            _weatherState.value=Result.Loading
            _weatherState.value= weatherApiCall.getWeather(city)
        }
    }
}