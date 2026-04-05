package com.example.myapplication

import androidx.compose.ui.draw.blur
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
import androidx.compose.ui.draw.clip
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
fun SettingsScreen(navController: NavController) {
    // State to hold the user's preferences temporarily
    var soundEnabled by remember { mutableStateOf(true) }
    var selectedDifficulty by remember { mutableStateOf("EASY") }

    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Consistent Blurred Background
        Image(
            painter = painterResource(id = R.drawable.bg_image),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .blur(radius = 12.dp)
        )

        // 2. Top Bar (Close Button) - Floats at the top independent of the center card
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

        // 3. CENTERING LOGIC: The Main Settings Container
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Box(modifier = Modifier.fillMaxWidth(0.9f)) {
                // Shadow Layer (Manga Style Offset)
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .offset(x = 8.dp, y = 8.dp)
                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                )

                // Main Content Card (The JoJo Gradient Card)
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
                        text = "SETTINGS",
                        fontSize = 32.sp,
                        fontFamily = MyCustomFont,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        style = TextStyle(
                            shadow = Shadow(Color.Black, offset = Offset(4f, 4f), blurRadius = 2f)
                        ),
                        modifier = Modifier.padding(bottom = 32.dp)
                    )

                    // Background Sound Toggle
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.White.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "SOUND",
                            fontFamily = MyCustomFont,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Switch(
                            checked = soundEnabled,
                            onCheckedChange = { soundEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color(0xFF4CAF50), // JoJo Green
                                checkedTrackColor = Color.Black.copy(alpha = 0.2f)
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Difficulty Selector
                    Text(
                        "DIFFICULTY",
                        fontFamily = MyCustomFont,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        SettingsDifficultyOption("EASY (3x4)", selectedDifficulty, Modifier.weight(1f)) { selectedDifficulty = it }
                        SettingsDifficultyOption("MID (4x5)", selectedDifficulty, Modifier.weight(1f)) { selectedDifficulty = it }
                        SettingsDifficultyOption("HARD (5x6)", selectedDifficulty, Modifier.weight(1f)) { selectedDifficulty = it }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Save / Back Button
                    Button(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier.fillMaxWidth(0.6f).height(50.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        border = androidx.compose.foundation.BorderStroke(2.dp, Color.Black)
                    ) {
                        Text(
                            "SAVE",
                            color = Color.Black,
                            fontFamily = MyCustomFont,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsDifficultyOption(text: String, selectedValue: String, modifier: Modifier, onSelect: (String) -> Unit) {
    val isSelected = text == selectedValue
    Box(
        modifier = modifier
            .background(
                if (isSelected) Color.Black else Color.White.copy(alpha = 0.5f),
                RoundedCornerShape(8.dp)
            )
            .border(2.dp, Color.Black, RoundedCornerShape(8.dp))
            .clickable { onSelect(text) }
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black,
            fontWeight = FontWeight.Bold,
            fontFamily = MyCustomFont,
            fontSize = 12.sp
        )
    }
}