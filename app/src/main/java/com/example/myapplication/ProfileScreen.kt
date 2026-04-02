package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.data.AuthViewModel
import com.example.myapplication.data.User

@Composable
fun ProfileScreen(navController: NavController, user: User?, viewModel: AuthViewModel) {
    Box(modifier = Modifier.fillMaxSize()) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .statusBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar with Close Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Close",
                    tint = Color.White,
                    modifier = Modifier
                        .size(36.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                        .padding(4.dp)
                        .clickable { navController.popBackStack() } // Goes back to Main Menu
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // The Golden Profile Card
            Card(
                modifier = Modifier.fillMaxWidth(0.9f),
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE5C158).copy(alpha = 0.95f) // Gold
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "PROFILE",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.Black,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Profile Icon Placeholder
                    Box(
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .padding(4.dp)
                            .clip(CircleShape)
                            .background(Color.Gray)
                    ) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_report_image),
                            contentDescription = "Profile Icon",
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(60.dp), // Chained together!
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // User Info
                    Text("Name:", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Text(user?.username ?: "Guest1234", fontSize = 20.sp, color = Color.Black, modifier = Modifier.padding(bottom = 8.dp))

                    Text("Email:", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Text(user?.email ?: "Guestemail@email.com", fontSize = 18.sp, color = Color.DarkGray, modifier = Modifier.padding(bottom = 16.dp))

                    // Top Score
                    Text("Top Score:", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.Black)
                    Text("${user?.topScore ?: 0}", fontWeight = FontWeight.ExtraBold, fontSize = 32.sp, color = Color(0xFF8B0000), modifier = Modifier.padding(bottom = 24.dp))

                    // Logout Button
                    Button(
                        onClick = {
                            viewModel.resetState() // Reset auth state
                            navController.navigate("login") {
                                popUpTo(0) // Clears the backstack so they can't hit "back" to return to the game
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333)) // Dark button
                    ) {
                        Text("Logout", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}