package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.data.User
import com.example.myapplication.R // This is the correct R file for your images!

@Composable
fun MainMenuScreen(navController: NavController, user: User?) {
    Box(modifier = Modifier.fillMaxSize()) {
        // 1. Background Image
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 2. Top Bar (Username and Profile Icon)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .statusBarsPadding(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Username Tag
            Box(
                modifier = Modifier
                    .background(Color(0xFFE5C158), RoundedCornerShape(4.dp))
                    .padding(horizontal = 24.dp, vertical = 4.dp)
            ) {
                Text(
                    text = user?.username ?: "Guest1234",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            // Profile Icon Placeholder
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .padding(4.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
                    .clickable { navController.navigate("profile") }
            ) {
                // Placeholder icon
                Icon(
                    painter = painterResource(id = android.R.drawable.ic_menu_report_image),
                    contentDescription = "Profile",
                    modifier = Modifier.align(Alignment.Center),
                    tint = Color.White
                )
            }
        }

        // 3. Menu Buttons
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            MenuButton(text = "PLAY") { navController.navigate("difficulty_select") }
            MenuButton(text = "CARDS") { navController.navigate("cards_collection") }
            MenuButton(text = "SETTINGS") { navController.navigate("settings") }
        }

        // 4. Logo at Bottom
        Image(
            painter = painterResource(id = R.drawable.bg_main), // Use your Logo drawable here!
            contentDescription = "Logo",
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp)
                .height(100.dp)
        )
    }
}

@Composable
fun MenuButton(text: String, onClick: () -> Unit) {
    // Custom button style based on your design (dark torn-edge look)
    Surface(
        modifier = Modifier
            .width(220.dp)
            .height(60.dp)
            .clickable { onClick() },
        color = Color(0xFF333333).copy(alpha = 0.8f),
        shape = RoundedCornerShape(percent = 50)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                color = Color(0xFFE5C158),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        }
    }
}