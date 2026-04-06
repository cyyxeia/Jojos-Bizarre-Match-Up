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
        Image(
            painter = painterResource(id = R.drawable.bg_image),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().blur(radius = 12.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth().statusBarsPadding().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .background(
                        brush = Brush.horizontalGradient(listOf(Color(0xFFFFF176), Color(0xFFFFB74D))),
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

        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MenuButton(text = "PLAY") { navController.navigate("difficulty_select") }
            MenuButton(text = "CARDS") { navController.navigate("cards_collection") }

            // THE FIX: Button is now connected to the leaderboard screen
            MenuButton(text = "LEADERBOARD") { navController.navigate("leaderboard") }

            MenuButton(text = "SETTINGS") { navController.navigate("settings") }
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
        modifier = Modifier.width(280.dp).height(80.dp).clickable { onClick() }
    ) {
        Box(modifier = Modifier.matchParentSize().offset(8.dp, 8.dp).background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(15.dp)))
        Box(
            modifier = Modifier.fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(listOf(Color(0xFFFFF176).copy(alpha = 0.6f), Color(0xFFFFB74D).copy(alpha = 0.85f))),
                    shape = RoundedCornerShape(15.dp)
                )
                .border(4.dp, Color.Black, RoundedCornerShape(15.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 28.sp,
                fontFamily = MyCustomFont,
                fontWeight = FontWeight.ExtraBold,
                style = TextStyle(shadow = Shadow(Color.Black, Offset(5f, 5f), 3f))
            )
        }
    }
}