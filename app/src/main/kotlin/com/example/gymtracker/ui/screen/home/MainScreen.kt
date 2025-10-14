package com.example.gymtracker.ui.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.ColorFilter
import com.example.gymtracker.R
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class MainTab { HOME, FOOD, EXERCISE, CALENDAR, USER }

@Composable
fun MainScreen() {
    // Root container with gray background
    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color(0xFF4B4B4B))
        .padding(12.dp)) {

        // Simple top weather box
        Box(modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(Color(0xFF8E8E8E), shape = RoundedCornerShape(24.dp))) {
            Text(text = "Weather :", modifier = Modifier.padding(16.dp), color = Color.White)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Today Excercise:", color = Color.White, modifier = Modifier.padding(start = 4.dp))

        Spacer(modifier = Modifier.height(12.dp))

        // Navigation state
        var selectedTab by remember { mutableStateOf(MainTab.HOME) }

        // Content area that swaps per tab (nudge down a little)
        Box(modifier = Modifier.weight(1f).fillMaxWidth().padding(top = 12.dp)) {
            when (selectedTab) {
                MainTab.HOME -> HomeContent()
                MainTab.FOOD -> FoodScreen()
                MainTab.EXERCISE -> ExerciseScreen()
                MainTab.CALENDAR -> CalendarScreen()
                MainTab.USER -> UserScreen()
            }
        }

        // Bottom navigation row
        Row(modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .background(Color(0xFF222222)), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {

            NavIcon(icon = Icons.Default.Schedule, selected = selectedTab == MainTab.CALENDAR, onClick = { selectedTab = MainTab.CALENDAR })
            NavIcon(icon = Icons.Default.FitnessCenter, selected = selectedTab == MainTab.EXERCISE, onClick = { selectedTab = MainTab.EXERCISE })

            // Center home icon
            Box(modifier = Modifier
                .size(64.dp)
                .background(Color(0xFF222222), shape = RoundedCornerShape(32.dp)), contentAlignment = Alignment.Center) {
                Box(modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFF1F1F1F), shape = CircleShape), contentAlignment = Alignment.Center) {
                    Icon(imageVector = Icons.Default.Home, contentDescription = "home", tint = if (selectedTab == MainTab.HOME) Color(0xFF3D78FF) else Color.White, modifier = Modifier.clickable { selectedTab = MainTab.HOME })
                }
            }

            // Use app drawable for the food icon so it matches our resources and styling
            val foodTint = if (selectedTab == MainTab.FOOD) Color(0xFF3D78FF) else Color.White
            Image(
                painter = painterResource(id = R.drawable.food),
                contentDescription = "food",
                modifier = Modifier.size(28.dp).clickable { selectedTab = MainTab.FOOD },
                colorFilter = ColorFilter.tint(foodTint)
            )
            NavIcon(icon = Icons.Default.Person, selected = selectedTab == MainTab.USER, onClick = { selectedTab = MainTab.USER })
        }
    }
}

@Composable
private fun NavIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit) {
    val tint = if (selected) Color(0xFF3D78FF) else Color.White
    Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(28.dp).clickable(onClick = onClick))
}

@Composable
private fun HomeContent() {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 4.dp), shape = RoundedCornerShape(6.dp)) {
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)) {
            Text(text = "Chest day :", fontSize = 16.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(12.dp))
            repeat(5) { idx ->
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .background(Color(0xFFB0B0B0), shape = RoundedCornerShape(8.dp))
                    .padding(12.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(text = if (idx == 0) "Warm up" else "Incline Dumbbell Bench Press", modifier = Modifier.weight(1f), color = Color.White)
                        Text(text = "4 sets", color = Color.White)
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .background(Color(0xFFB0B0B0), shape = RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
                    Text(text = "+", color = Color(0xFF3D78FF), fontSize = 22.sp)
                }
            }
        }
    }
}

@Composable
fun FoodScreen() {
    Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
        Text(text = "Food Screen (placeholder)")
    }
}

@Composable
fun ExerciseScreen() {
    Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
        Text(text = "Exercise Screen (placeholder)")
    }
}

@Composable
fun CalendarScreen() {
    Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
        Text(text = "Calendar Screen (placeholder)")
    }
}

@Composable
fun UserScreen() {
    Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.Center) {
        Text(text = "User Screen (placeholder)")
    }
}
