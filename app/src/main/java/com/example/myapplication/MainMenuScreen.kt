package com.example.myapplication

import androidx.compose.ui.draw.blur
import com.example.myapplication.ui.theme.MyCustomFont
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import com.example.myapplication.data.User

@Composable
fun MainMenuScreen(navController: NavController, user: User?) {
    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Background Image with 12dp Blur (Matches Login/Signup)
        Image(
            painter = painterResource(id = R.drawable.bg_image),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .blur(radius = 12.dp)
        )

        // 2. Top Bar (Username Tag and Profile Icon)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Username Tag
            Box(
                modifier = Modifier
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color(0xFFFFF176), Color(0xFFFFB74D))
                        ),
                        shape = RoundedCornerShape(10.dp)
                    )
                    .border(3.dp, Color.Black, RoundedCornerShape(10.dp))
                    .padding(horizontal = 28.dp, vertical = 8.dp)
            ) {
                Text(
                    text = user?.username?.uppercase() ?: "GUEST",
                    color = Color.Black,
                    fontFamily = MyCustomFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            // Profile Icon
            Box(
                modifier = Modifier
                    .size(70.dp)
                    .background(Color.Black, CircleShape)
                    .padding(3.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable { navController.navigate("profile") },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.size(45.dp),
                    tint = Color(0xFFFFB74D)
                )
            }
        }

        // 3. Main Menu Buttons Column (Centered)
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp) // Adjusted spacing for 5 buttons
        ) {
            MenuButton(text = "PLAY") { navController.navigate("difficulty_select") }
            MenuButton(text = "CARDS") { navController.navigate("cards_collection") }

            // NEW LEADERBOARD BUTTON (Placeholder navigation)
            MenuButton(text = "LEADERBOARD") { /* TODO: navController.navigate("leaderboard") */ }

            MenuButton(text = "SETTINGS") { navController.navigate("settings") }

            // EXIT Button
            MenuButton(text = "EXIT") {
                navController.navigate("login") {
                    popUpTo("main_menu") { inclusive = true }
                }
            }
        }
    }
}

@Composable
fun MenuButton(text: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .width(280.dp)
            .height(80.dp) // Slightly adjusted height to fit 5 buttons comfortably
            .clickable { onClick() }
    ) {
        // Shadow Layer (Offset Box)
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(x = 8.dp, y = 8.dp)
                .background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(15.dp))
        )

        // Main Button Body (Gradient with custom Opacity)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFF176).copy(alpha = 0.6f), // Your preferred opacity
                            Color(0xFFFFB74D).copy(alpha = 0.85f)
                        )
                    ),
                    shape = RoundedCornerShape(15.dp)
                )
                .border(4.dp, Color.Black, RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 28.sp, // Scaled down slightly to fit "LEADERBOARD" text
                fontFamily = MyCustomFont,
                fontWeight = FontWeight.ExtraBold,
                style = TextStyle(
                    shadow = Shadow(
                        color = Color.Black,
                        offset = Offset(5f, 5f),
                        blurRadius = 3f
                    )
                )
            )
        }
    }
}