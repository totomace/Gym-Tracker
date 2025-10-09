package com.example.gymtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.gymtracker.ui.screen.home.HomeScreen
import com.example.gymtracker.ui.screen.home.RegistrationScreen
import com.example.gymtracker.ui.theme.GymTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GymTrackerTheme {
                var showRegistration by remember { mutableStateOf(false) }

                if (showRegistration) {
                    RegistrationScreen(onBack = { showRegistration = false })
                } else {
                    HomeScreen(onStartClicked = { showRegistration = true })
                }
            }
        }
    }
}
