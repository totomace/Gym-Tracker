package com.example.gymtracker

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.gymtracker.ui.screen.home.HomeScreen
import com.example.gymtracker.ui.screen.home.RegistrationScreen
import com.example.gymtracker.ui.screen.home.MainScreen
import com.example.gymtracker.ui.theme.GymTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GymTrackerTheme {
                // Simple navigation state: "home" -> show home, "register" -> registration, "main" -> main screen
                val prefs = this@MainActivity.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
                // Always start at the home screen on app launch (even if previously logged in)
                var nav by remember { mutableStateOf("home") }

                when (nav) {
                    "home" -> HomeScreen(onStartClicked = { nav = "register" })
                    "register" -> RegistrationScreen(onBack = { nav = "home" }, onLoginSuccess = {
                        // set logged in flag
                        prefs.edit().putBoolean("isLoggedIn", true).apply()
                        nav = "main"
                    })
                    "main" -> MainScreen()
                }
            }
        }
    }
}
