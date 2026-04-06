package com.example.myapplication

import androidx.compose.ui.draw.alpha
import com.example.myapplication.ui.theme.MyCustomFont
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DifficultySelectScreen(navController: NavController) {
    // Updated Timer states as requested
    var selectedTimer by remember { mutableStateOf("30s") }
    var selectedDifficulty by remember { mutableStateOf("Easy") }

    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Background Image (No Blur as requested)
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 2. Top Bar with Close Button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(16.dp),
            horizontalArrangement = Arrangement.End
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                    .border(2.dp, Color.White, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Close",
                    tint = Color.White
                )
            }
        }

        // 3. Centered Selection Container
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Box(modifier = Modifier.fillMaxWidth(0.9f)) {
                // Shadow Layer
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .offset(x = 8.dp, y = 8.dp)
                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                )

                // Main Content Card
                Column(
                    modifier = Modifier
                        .alpha(0.9f)
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color(0xFFFFF176), Color(0xFFFFB74D))
                            ),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(3.dp, Color.Black, RoundedCornerShape(20.dp))
                        .padding(24.dp)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "CHOOSE MODE",
                        fontSize = 32.sp,
                        fontFamily = MyCustomFont,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        style = TextStyle(
                            shadow = Shadow(Color.Black, offset = Offset(4f, 4f), blurRadius = 2f)
                        ),
                        modifier = Modifier.padding(bottom = 24.dp)
                    )

                    // TIMER SECTION
                    Text("TIMER", fontFamily = MyCustomFont, fontSize = 20.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SelectionOption("30s", selectedTimer, Modifier.weight(1f)) { selectedTimer = it }
                        SelectionOption("1min", selectedTimer, Modifier.weight(1f)) { selectedTimer = it }
                        SelectionOption("2mins", selectedTimer, Modifier.weight(1f)) { selectedTimer = it }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // DIFFICULTY SECTION
                    Text("DIFFICULTY", fontFamily = MyCustomFont, fontSize = 20.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SelectionOption("Easy", selectedDifficulty, Modifier.weight(1f)) { selectedDifficulty = it }
                        SelectionOption("Mid", selectedDifficulty, Modifier.weight(1f)) { selectedDifficulty = it }
                        SelectionOption("Hard", selectedDifficulty, Modifier.weight(1f)) { selectedDifficulty = it }
                    }

                    Spacer(modifier = Modifier.height(40.dp))

                    // GO! Button (Manga Style)
                    Button(
                        onClick = {
                            // Passing the difficulty to the next screen
                            navController.navigate("game_board/$selectedDifficulty/$selectedTimer")
                        },
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(60.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(3.dp, Color.Black)
                    ) {
                        Text(
                            "GO!",
                            color = Color.Black,
                            fontFamily = MyCustomFont,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SelectionOption(text: String, selectedValue: String, modifier: Modifier, onSelect: (String) -> Unit) {
    val isSelected = text == selectedValue
    Box(
        modifier = modifier
            .background(
                if (isSelected) Color.Black else Color.White.copy(alpha = 0.4f),
                RoundedCornerShape(10.dp)
            )
            .border(2.dp, Color.Black, RoundedCornerShape(10.dp))
            .clickable { onSelect(text) }
            .padding(vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black,
            fontFamily = MyCustomFont,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}