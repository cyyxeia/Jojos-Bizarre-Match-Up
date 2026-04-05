package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import com.example.myapplication.ui.theme.MyCustomFont
import com.example.myapplication.data.*

@Composable
fun ProfileScreen(
    navController: NavController,
    user: User?,
    viewModel: AuthViewModel,
    gameViewModel: GameViewModel
) {
    val highScore by gameViewModel.currentUserHighScore.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header Row
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.background(Color.Black, CircleShape).border(2.dp, Color.White, CircleShape)
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "USER PROFILE",
                    fontFamily = MyCustomFont,
                    fontSize = 32.sp,
                    color = Color.White,
                    style = TextStyle(shadow = Shadow(Color.Black, Offset(4f, 4f), 2f))
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Main Manga-Themed Card
            Box(modifier = Modifier.fillMaxWidth(0.95f)) {
                // Shadow Layer
                Box(
                    modifier = Modifier.matchParentSize().offset(8.dp, 8.dp)
                        .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                )

                // Gradient Content Card
                Column(
                    modifier = Modifier.background(
                        brush = Brush.verticalGradient(listOf(Color(0xFFFFF176), Color(0xFFFFB74D))),
                        shape = RoundedCornerShape(20.dp)
                    )
                        .border(3.dp, Color.Black, RoundedCornerShape(20.dp))
                        .padding(24.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Avatar with Heavy Border
                    Box(
                        modifier = Modifier.size(110.dp).clip(CircleShape).background(Color.White)
                            .border(4.dp, Color.Black, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.star_platinum),
                            contentDescription = null,
                            modifier = Modifier.size(85.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    ProfileInfoRow(label = "USERNAME", value = user?.username?.uppercase() ?: "GUEST")
                    ProfileInfoRow(label = "EMAIL", value = user?.email ?: "N/A")
                    ProfileInfoRow(label = "HIGHEST SCORE", value = highScore.toString())

                    Spacer(modifier = Modifier.height(32.dp))

                    // Styled Logout Button
                    Button(
                        onClick = {
                            viewModel.logout()
                            navController.navigate("login") { popUpTo("main_menu") { inclusive = true } }
                        },
                        modifier = Modifier.fillMaxWidth().height(60.dp).border(3.dp, Color.Black, RoundedCornerShape(12.dp)),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("LOGOUT", color = Color.Black, fontFamily = MyCustomFont, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
        Text(text = label, color = Color.Black.copy(alpha = 0.6f), fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
        Text(text = value, color = Color.Black, fontSize = 22.sp, fontFamily = MyCustomFont)
        HorizontalDivider(color = Color.Black.copy(alpha = 0.15f), thickness = 2.dp, modifier = Modifier.padding(top = 4.dp))
    }
}