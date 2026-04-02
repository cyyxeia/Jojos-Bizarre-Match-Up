package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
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
import com.example.myapplication.data.GameCard
import com.example.myapplication.data.GameViewModel

@Composable
fun GameBoardScreen(navController: NavController, viewModel: GameViewModel, difficulty: String, userId: Int?) {
    val cards by viewModel.cards.collectAsState()
    val timeLeft by viewModel.timeLeft.collectAsState()
    val score by viewModel.score.collectAsState()

    // Start the game when the screen loads
    LaunchedEffect(Unit) {
        viewModel.startGame(difficulty, userId)
    }

    // Determine grid columns based on difficulty
    val columns = when (difficulty) {
        "Easy" -> 4
        "Intermediate" -> 6
        "Hard" -> 8
        else -> 4
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(modifier = Modifier.fillMaxSize().padding(16.dp).statusBarsPadding()) {
            // HUD
            Row(
                modifier = Modifier.fillMaxWidth().background(Color(0xFFE5C158).copy(alpha = 0.9f)).padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Time: ${timeLeft}s", fontWeight = FontWeight.Bold, color = Color.Black)
                Text(text = "Score: $score", fontWeight = FontWeight.Bold, color = Color.Black)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // The Game Grid
            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(cards) { index, card ->
                    CardView(card = card, onClick = { viewModel.onCardClicked(index) })
                }
            }
        }

        // Game Over Overlay
        if (timeLeft <= 0 || cards.isNotEmpty() && cards.all { it.isMatched }) {
            AlertDialog(
                onDismissRequest = { },
                title = { Text(if (timeLeft <= 0) "Time's Up!" else "You Win!") },
                text = { Text("Final Score: $score") },
                confirmButton = {
                    Button(onClick = { navController.navigate("main_menu") { popUpTo("main_menu") { inclusive = true } } }) {
                        Text("Back to Menu")
                    }
                }
            )
        }
    }
}

@Composable
fun CardView(card: GameCard, onClick: () -> Unit) {
    Card(
        modifier = Modifier.aspectRatio(0.75f).clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        if (card.isFlipped || card.isMatched) {
            Image(
                painter = painterResource(id = card.character.imageRes),
                contentDescription = card.character.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier.fillMaxSize().background(Color.DarkGray),
                contentAlignment = Alignment.Center
            ) {
                Text("JJBA", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}