package com.example.time_until_school

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.time_until_school.ui.theme.Time_until_schoolTheme
import java.time.LocalTime
import java.time.format.DateTimeFormatter

val time_format: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Time_until_schoolTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "meow:3",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//Will return a time string "13:12"
fun Time_until(time: String): String {
    //Declare return variables setting them to 0, it will be replaced later
    var return_hours = 0
    var return_minutes = 0

    //Gathering the current time and then formatting it to be usable
    val call_time = LocalTime.now()
    val formatted_call_time = call_time.format(time_format).split(":")

    //Split time into 2 integers for processing
    val seperated_time = time.split(":")

    println(seperated_time)
    val hours = seperated_time[0].toInt()
    val minutes = seperated_time[1].toInt()

    val call_hours = formatted_call_time[0].toInt()
    val call_minutes = formatted_call_time[1].toInt()

    if((minutes - call_minutes) < 0) {
        return_hours = (hours - call_hours) - 1
        return_minutes =  60 + (minutes - call_minutes)
    }
    //minutes - call_minutes >= 0 ex: 3:12 - 8:09
    else {
        return_hours = hours - call_hours
        return_minutes = minutes - call_minutes
    }
    if(return_hours < 0) {
//        return_hours = return_hours
        val result = "$return_hours:$return_minutes"
        return result
    }
    else {
        val result = "$return_hours:$return_minutes"
        return result
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Heya $name! *nuzzles your data",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Time_until_schoolTheme {
        Greeting("Android")
    }
}