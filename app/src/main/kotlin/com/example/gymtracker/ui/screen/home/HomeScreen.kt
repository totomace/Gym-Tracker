package com.example.gymtracker.ui.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymtracker.R

@Composable
fun HomeScreen(onStartClicked: () -> Unit = {}) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background image
            Image(
                painter = painterResource(id = R.drawable.bg),
                contentDescription = "welcome-bg",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Dark overlay for contrast
            Box(modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0x88000000)))))

            // Content
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp), verticalArrangement = Arrangement.Bottom) {

                Text(text = "NO MORE EXCUSES |", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(text = "DO IT NOW", color = Color.Black, fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 4.dp))

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = "Achieve your fitness goals with our expert trainers! Join us for personalized workouts that get results", color = Color.White.copy(alpha = 0.9f), fontSize = 12.sp)

                Spacer(modifier = Modifier.height(28.dp))

                // Semi-transparent card with START button
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .clip(RoundedCornerShape(12.dp)), shape = RoundedCornerShape(12.dp)) {
                    Box(modifier = Modifier
                        .fillMaxSize()
                        .background(Color.White.copy(alpha = 0.15f)), contentAlignment = Alignment.Center) {
                        Button(onClick = onStartClicked) {
                            Text(text = "START", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(36.dp))
            }
        }
    }
}
