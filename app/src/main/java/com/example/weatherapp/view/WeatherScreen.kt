package com.example.weatherapp.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar

import com.example.weatherapp.util.Result
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.viewmodel.WeatherViewModel
import org.intellij.lang.annotations.JdkConstants

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel= viewModel()){
    var city by remember { mutableStateOf("Oulu") }
    val weatherState by viewModel.weatherState.collectAsState()
    Column() {

        TopAppBar(
            title = { Text("Weather") },

        )
        Row() {
            TextField(value = city, onValueChange = {city = it}, label = {Text("Search by city")},
               trailingIcon = { IconButton(onClick = {viewModel.search(city)}) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "search"
                    )
                }})




        }
        when(val state = weatherState){
            is Result.Loading->{
                Box(modifier = Modifier.fillMaxSize(),
                    contentAlignment= Alignment.Center
                    ){
                    CircularProgressIndicator()
                }
            }

            is Result.Success<*>->{
                WeatherDetails(weather = state.data as WeatherResponse)
            }

            is Result.Error->{
                ShowError(
                    message = state.exception.message ?: "something went wrong",
                    onRetry={viewModel.search(city)}
                )
            }
        }

    }

}

@Composable
fun WeatherDetails(weather: WeatherResponse){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "${weather.name}, ${weather.sys.country}"

        )
        Text(
            text = "${weather.main.temp.toInt()}C",
            style = MaterialTheme.typography.displayLarge
        )
        Text(
            text = weather.weather[0].description.replaceFirstChar { it.uppercase() }

        )
        Card(
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = "tuntuu kuin: ${weather.main.feelsLike}C",
                style = MaterialTheme.typography.displaySmall
            )
            Text(
                text = "max/min: ${weather.main.tempMax}C / ${weather.main.tempMin}C",
                style = MaterialTheme.typography.displaySmall
            )
            Text(
                text = "Tuuli: ${weather.wind}m/s",
                style = MaterialTheme.typography.displaySmall
            )
            Text(
                text = "Paine: ${weather.main.pressure}hPa",
                style = MaterialTheme.typography.displaySmall
            )
            Text(
                text = "Kosteus: ${weather.main.humidity}%",
                style = MaterialTheme.typography.displaySmall

            )
        }
    }
}

@Composable
fun ShowError(message:String, onRetry: ()->Unit){
    Box(modifier = Modifier.fillMaxSize()){
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = message,
                style = MaterialTheme.typography.displayLarge
            )
            Button(onClick = onRetry) {Text("yritä uudelleen") }
        }
    }
}
