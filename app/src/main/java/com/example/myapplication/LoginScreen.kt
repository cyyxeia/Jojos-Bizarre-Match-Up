package com.example.myapplication

import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.alpha
import com.example.myapplication.ui.theme.MyCustomFont
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.data.AuthState
import com.example.myapplication.data.AuthViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: AuthViewModel) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val authState by viewModel.authState.collectAsState()

    LaunchedEffect(authState) {
        if (authState is AuthState.Success) {
            viewModel.resetState()
            navController.navigate("main_menu") {
                popUpTo("login") { inclusive = true }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_image),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize().blur(radius = 12.dp)
        )

        Box(modifier = Modifier.align(Alignment.Center).padding(32.dp).fillMaxWidth()) {
            // Your Manga Shadow Layer
            Box(modifier = Modifier.matchParentSize().offset(x = 8.dp, y = 8.dp).background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(20.dp)))

            // Main Card Container
            Column(
                modifier = Modifier
                    .alpha(0.8f)
                    .background(
                        brush = Brush.verticalGradient(colors = listOf(Color(0xFFFFF176), Color(0xFFFFB74D))),
                        shape = RoundedCornerShape(20.dp)
                    )
                    .border(3.dp, Color.Black, RoundedCornerShape(20.dp))
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "LOGIN",
                    fontSize = 36.sp,
                    fontFamily = MyCustomFont,
                    color = Color.White,
                    style = TextStyle(shadow = Shadow(Color.Black, offset = Offset(5f, 5f), blurRadius = 2f))
                )

                Spacer(modifier = Modifier.height(24.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { Text("Email", fontFamily = MyCustomFont) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White)
                )

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    placeholder = { Text("Password", fontFamily = MyCustomFont) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                    shape = RoundedCornerShape(12.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = Color.White, focusedContainerColor = Color.White)
                )

                // Error Message Display
                if (authState is AuthState.Error) {
                    Text(
                        text = (authState as AuthState.Error).message,
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        onClick = { navController.navigate("signup") },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        border = BorderStroke(2.dp, Color.Black),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("SIGN-UP", color = Color.Black, fontFamily = MyCustomFont)
                    }

                    Button(
                        onClick = { viewModel.login(email, password) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFAB47BC)),
                        border = BorderStroke(2.dp, Color.Black),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("LOGIN", color = Color.White, fontFamily = MyCustomFont)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(text = "Don't have an account?", fontSize = 12.sp, fontFamily = MyCustomFont)
                Text(
                    text = "Create account here",
                    color = Color(0xFF1565C0),
                    modifier = Modifier.clickable { navController.navigate("signup") },
                    fontFamily = MyCustomFont,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}