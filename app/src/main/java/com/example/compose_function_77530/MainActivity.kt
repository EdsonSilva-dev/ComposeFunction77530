package com.example.compose_function_77530

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.compose_function_77530.entities.Review
import com.example.compose_function_77530.ui.theme.ComposeFunction77530Theme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFunction77530Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ReviewForm(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ReviewForm(modifier: Modifier = Modifier) {

    var email by remember { mutableStateOf("") }
    var days by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var value by remember { mutableStateOf("") }
    var staff by remember { mutableStateOf("") }
    var score by remember { mutableStateOf<Double?>(null) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") }
        )
        TextField(
            value = days,
            onValueChange = { days = it },
            label = { Text("No of Days Stay") }
        )
        TextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Location") }
        )
        TextField(
            value = value,
            onValueChange = { value = it },
            label = { Text("Value for Money") }
        )
        TextField(
            value = staff,
            onValueChange = { staff = it },
            label = { Text("Staff") }
        )

        Button(onClick = {
            if (email.isNotEmpty() &&
                days.isNotEmpty() &&
                location.isNotEmpty() &&
                value.isNotEmpty() &&
                staff.isNotEmpty()
            ) {
                val review = Review(
                    email,
                    days.toInt(),
                    location.toInt(),
                    value.toInt(),
                    staff.toInt()
                )
                score = review.calculateScore()

                email = ""
                days = ""
                location = ""
                value = ""
                staff = ""
            }
        }) {
            Text("Send Review")
        }

        score?.let {
            Text("Score: $it")
        }
    }
}