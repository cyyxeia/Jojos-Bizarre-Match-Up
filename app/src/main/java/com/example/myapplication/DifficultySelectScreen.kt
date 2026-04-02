package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DifficultySelectScreen(navController: NavController) {
    // State variables to remember what the user clicked
    var selectedTimer by remember { mutableStateOf("30s") }
    var selectedDifficulty by remember { mutableStateOf("Easy") }

    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Background Image
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 2. The Golden Card
        Card(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(32.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE5C158).copy(alpha = 0.95f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Timer Section
                Text(
                    text = "Timer",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SelectionOption(text = "30s", selectedValue = selectedTimer) { selectedTimer = it }
                    SelectionOption(text = "45s", selectedValue = selectedTimer) { selectedTimer = it }
                    SelectionOption(text = "1min", selectedValue = selectedTimer) { selectedTimer = it }
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Difficulty Section
                Text(
                    text = "Difficulty",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SelectionOption(text = "Easy", selectedValue = selectedDifficulty) { selectedDifficulty = it }
                    SelectionOption(text = "Intermediate", selectedValue = selectedDifficulty) { selectedDifficulty = it }
                    SelectionOption(text = "Hard", selectedValue = selectedDifficulty) { selectedDifficulty = it }
                }

                Spacer(modifier = Modifier.height(48.dp))

                // Go Button
                Button(
                    onClick = {
                        // Pass the difficulty to the next screen via the route
                        navController.navigate("game_board/$selectedDifficulty")
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB8860B)),
                    modifier = Modifier.fillMaxWidth(0.5f)
                ) {
                    Text("Go!", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
            }
        }
    }
}

// A reusable composable for the clickable text options
@Composable
fun SelectionOption(text: String, selectedValue: String, onSelect: (String) -> Unit) {
    val isSelected = text == selectedValue
    Text(
        text = text,
        // Turn the text dark red and extra bold if it is currently selected
        color = if (isSelected) Color(0xFF8B0000) else Color.DarkGray,
        fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
        fontSize = 16.sp,
        modifier = Modifier.clickable { onSelect(text) }
    )
}
