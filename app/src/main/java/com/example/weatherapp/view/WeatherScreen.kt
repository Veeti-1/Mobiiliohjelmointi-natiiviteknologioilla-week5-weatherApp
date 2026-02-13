package com.example.weatherapp.view

import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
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
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.viewmodel.WeatherViewModel
import java.nio.file.WatchEvent


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel= viewModel()){
    var city by remember { mutableStateOf("Oulu") }
    val weatherState by viewModel.weatherState.collectAsState()
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {

        TopAppBar(
            title = { Text("Weather") },
            actions = {
                IconButton(onClick = { viewModel.refreshCity(city) }) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "refresh"
                    )
                }
            }
        )
        Row() {
            TextField(
                value = city, onValueChange = {city = it}, label = {Text("Search by city")},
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
                    onRetry={viewModel.search(city)},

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
            text = "${weather.name}, ${weather.sys.country}",
            style = MaterialTheme.typography.displaySmall

        )
        Text(
            text = "${weather.main.temp.toInt()}C",
            style = MaterialTheme.typography.displayLarge
        )
        Text(
            text = weather.weather[0].description.replaceFirstChar { it.uppercase() },
            style = MaterialTheme.typography.displaySmall

        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Text(
                text = "tuntuu kuin: ${weather.main.feelsLike} C",
                fontSize = 24.sp
            )
            Text(
                text = "max/min: ${weather.main.tempMax}C / ${weather.main.tempMin}C",
                fontSize = 24.sp
            )
            Text(
                text = "Tuuli: ${weather.wind.speed}m/s",
                fontSize = 24.sp
            )
            Text(
                text = "Paine: ${weather.main.pressure}hPa",
                fontSize = 24.sp
            )
            Text(
                text = "Kosteus: ${weather.main.humidity}%",
                fontSize = 24.sp

            )
        }
    }
}

@Composable
fun ShowError(message:String, onRetry: ()->Unit){

            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(top=10.dp)) {
                Text(
                    text = message,
                    fontSize = 24.sp,

                )
                Button(onClick = onRetry) { Text("Try again") }

        }

}
