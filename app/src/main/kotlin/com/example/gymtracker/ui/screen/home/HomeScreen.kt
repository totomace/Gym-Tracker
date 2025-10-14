package com.example.gymtracker.ui.screen.home

import androidx.compose.foundation.Image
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
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onStartClicked: () -> Unit = {}) {
    // Overall background color like the mock
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFF4B4B4B)) {
        Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {

            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                // Weather rounded box at the top
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(Color(0xFF8E8E8E), shape = RoundedCornerShape(24.dp))) {
                    Text(text = "Weather :", color = Color.White, modifier = Modifier.padding(16.dp))
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Today Excercise:", color = Color.White, modifier = Modifier.padding(start = 4.dp))

                Spacer(modifier = Modifier.height(12.dp))

                // Card containing exercises (white card with shadow-like effect)
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp), shape = RoundedCornerShape(6.dp)) {
                    Column(modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)) {

                        Text(text = "Chest day :", fontWeight = FontWeight.Bold, fontSize = 16.sp)

                        Spacer(modifier = Modifier.height(12.dp))

                        // Example exercise rows inside the card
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

                        // Add button area at the bottom of the card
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

            // Bottom navigation bar
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter) {
                Row(modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .background(Color(0xFF222222)), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Schedule, contentDescription = "schedule", tint = Color.White)
                    Icon(imageVector = Icons.Default.FitnessCenter, contentDescription = "workout", tint = Color.White)
                    // Home icon with circle background
                    Box(modifier = Modifier
                        .size(64.dp)
                        .background(Color(0xFF222222), shape = RoundedCornerShape(32.dp)), contentAlignment = Alignment.Center) {
                        Box(modifier = Modifier
                            .size(56.dp)
                            .background(Color(0xFF1F1F1F), shape = CircleShape), contentAlignment = Alignment.Center) {
                            Icon(imageVector = Icons.Default.Home, contentDescription = "home", tint = Color(0xFF3D78FF))
                        }
                    }
                    Icon(imageVector = Icons.Default.MenuBook, contentDescription = "meals", tint = Color.White)
                    Icon(imageVector = Icons.Default.Person, contentDescription = "profile", tint = Color.White)
                }
            }
        }
    }
}
