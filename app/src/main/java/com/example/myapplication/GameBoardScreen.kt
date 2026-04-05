package com.example.myapplication

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.ui.graphics.graphicsLayer
import com.example.myapplication.ui.theme.MyCustomFont
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.myapplication.data.GameViewModel
import kotlin.math.max

// Data model for cards
data class MemoryCard(
    val id: Int,
    val imageRes: Int,
    val isFlipped: Boolean = false,
    val isMatched: Boolean = false
)

@Composable
fun GameBoardScreen(
    navController: NavController,
    viewModel: GameViewModel,
    difficulty: String,
    userId: String?
) {
    val scope = rememberCoroutineScope()

    val (rows, cols) = when (difficulty.lowercase()) {
        "easy" -> 4 to 3
        "mid" -> 5 to 4
        "hard" -> 6 to 5
        else -> 4 to 3
    }

    val allStandImages = listOf(
        R.drawable.star_platinum, R.drawable.the_world, R.drawable.hermit_purple,
        R.drawable.hierophant_green, R.drawable.silver_chariot, R.drawable.crazy_diamond,
        R.drawable.killer_queen, R.drawable.the_hand, R.drawable.gold_experience,
        R.drawable.sticky_fingers, R.drawable.king_crimson, R.drawable.stone_free,
        R.drawable.whitesnake, R.drawable.tusk, R.drawable.soft_and_wet
    )

    var cards by remember {
        mutableStateOf<List<MemoryCard>>(createGameDeck(rows * cols, allStandImages))
    }
    var flippedIndices by remember { mutableStateOf<List<Int>>(emptyList()) }
    var score by remember { mutableIntStateOf(0) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var isPaused by remember { mutableStateOf(false) }
    var isGameOver by remember { mutableStateOf(false) }
    var isWin by remember { mutableStateOf(false) }
    var lastFlipTime by remember { mutableLongStateOf(System.currentTimeMillis()) }

    // DYNAMIC DATA: Get Personal Best from ViewModel
    val pBest = viewModel.getPersonalBest("Cyrus")

    // Win Detection & Score Submission
    LaunchedEffect(key1 = cards) {
        if (cards.isNotEmpty() && cards.all { it.isMatched }) {
            delay(500)
            isWin = true

            // --- THE FIXED LINE 91 ---
            // Parameters: userId, name, score, difficulty
            viewModel.submitScore(
                userId = userId ?: "Guest",
                name = "Cyrus",
                score = score,
                difficulty = difficulty
            )
        }
    }

    // Timer Logic
    LaunchedEffect(key1 = timeLeft, key2 = isPaused, key3 = isWin) {
        if (timeLeft > 0 && !isPaused && !isGameOver && !isWin) {
            delay(1000L)
            timeLeft--
        } else if (timeLeft == 0 && !isWin) {
            isGameOver = true
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                GameStatBadge(label = "SCORE", value = score.toString())
                IconButton(onClick = { isPaused = true }, modifier = Modifier.background(Color.Black, CircleShape).size(50.dp).border(2.dp, Color.White, CircleShape)) {
                    Icon(Icons.Default.Menu, contentDescription = "Pause", tint = Color.White)
                }
                GameStatBadge(label = "TIME", value = "${timeLeft}s")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(cols),
                    contentPadding = PaddingValues(4.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth().border(3.dp, Color.Black, RoundedCornerShape(12.dp)).background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(12.dp)).padding(6.dp)
                ) {
                    itemsIndexed(cards) { index, card ->
                        GameCard(
                            card = card,
                            onCardClick = {
                                if (flippedIndices.size < 2 && !card.isFlipped && !card.isMatched && !isPaused && !isGameOver && !isWin) {
                                    cards = cards.toMutableList().apply { this[index] = card.copy(isFlipped = true) }
                                    flippedIndices = flippedIndices + index

                                    if (flippedIndices.size == 2) {
                                        scope.launch {
                                            delay(800)
                                            val firstIdx = flippedIndices[0]
                                            val secondIdx = flippedIndices[1]

                                            if (cards[firstIdx].imageRes == cards[secondIdx].imageRes) {
                                                cards = cards.toMutableList().apply {
                                                    this[firstIdx] = this[firstIdx].copy(isMatched = true)
                                                    this[secondIdx] = this[secondIdx].copy(isMatched = true)
                                                }

                                                // UNLOCK STAND IN DATABASE
                                                val standName = getStandName(cards[firstIdx].imageRes)
                                                viewModel.unlockStand(standName)

                                                val currentTime = System.currentTimeMillis()
                                                val timeTaken = (currentTime - lastFlipTime) / 1000
                                                score += max(10, 100 - (timeTaken.toInt() * 10))
                                            } else {
                                                cards = cards.toMutableList().apply {
                                                    this[firstIdx] = this[firstIdx].copy(isFlipped = false)
                                                    this[secondIdx] = this[secondIdx].copy(isFlipped = false)
                                                }
                                            }
                                            flippedIndices = emptyList()
                                            lastFlipTime = System.currentTimeMillis()
                                        }
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }

        // --- OVERLAYS ---
        if (isPaused) {
            GameOverlay(title = "PAUSED", primaryLabel = "RESUME", onPrimaryAction = { isPaused = false }, secondaryLabel = "RETRY", onSecondaryAction = { navController.navigate("difficulty_select") }, onExitAction = { navController.navigate("main_menu") })
        }
        if (isGameOver) {
            GameOverlay(title = "TIME'S UP!", primaryLabel = "PLAY AGAIN", onPrimaryAction = { navController.navigate("difficulty_select") }, secondaryLabel = "RANKINGS", onSecondaryAction = { navController.navigate("leaderboard") }, onExitAction = { navController.navigate("main_menu") } )
        }
        if (isWin) {
            GameOverlay(
                title = "YOU WIN!",
                scoreDisplay = score.toString(),
                bestScore = pBest.toString(),
                primaryLabel = "PLAY AGAIN",
                onPrimaryAction = { navController.navigate("difficulty_select") { popUpTo("main_menu") { inclusive = false } } },
                secondaryLabel = "RANKINGS",
                onSecondaryAction = { navController.navigate("leaderboard") },
                onExitAction = { navController.navigate("main_menu") }
            )
        }
    }
}

fun getStandName(resId: Int): String {
    return when(resId) {
        R.drawable.star_platinum -> "star_platinum"
        R.drawable.the_world -> "the_world"
        R.drawable.hermit_purple -> "hermit_purple"
        R.drawable.hierophant_green -> "hierophant_green"
        R.drawable.silver_chariot -> "silver_chariot"
        R.drawable.crazy_diamond -> "crazy_diamond"
        R.drawable.killer_queen -> "killer_queen"
        R.drawable.the_hand -> "the_hand"
        R.drawable.gold_experience -> "gold_experience"
        R.drawable.sticky_fingers -> "sticky_fingers"
        R.drawable.king_crimson -> "king_crimson"
        R.drawable.stone_free -> "stone_free"
        R.drawable.whitesnake -> "whitesnake"
        R.drawable.tusk -> "tusk"
        R.drawable.soft_and_wet -> "soft_and_wet"
        else -> "unknown"
    }
}

@Composable
fun GameCard(card: MemoryCard, onCardClick: () -> Unit) {
    val rotation by animateFloatAsState(targetValue = if (card.isFlipped || card.isMatched) 180f else 0f, label = "flip")
    Box(
        modifier = Modifier.aspectRatio(0.75f).graphicsLayer { rotationY = rotation; cameraDistance = 12 * density }
            .clickable { onCardClick() }.clip(RoundedCornerShape(6.dp)).border(2.dp, Color.Black, RoundedCornerShape(6.dp))
    ) {
        if (rotation <= 90f) {
            Box(modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFFFF176), Color(0xFFFFB74D)))), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.Star, tint = Color.Black.copy(alpha = 0.2f), modifier = Modifier.size(24.dp), contentDescription = null)
            }
        } else {
            Box(modifier = Modifier.fillMaxSize().background(Color.White).graphicsLayer { rotationY = 180f }, contentAlignment = Alignment.Center) {
                Image(painter = painterResource(id = card.imageRes), contentDescription = null, modifier = Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
            }
        }
    }
}

fun createGameDeck(totalCards: Int, images: List<Int>): List<MemoryCard> {
    val numPairs = totalCards / 2
    val gameImages = images.take(numPairs)
    val deckImages = (gameImages + gameImages).shuffled()
    return deckImages.mapIndexed { index, imgRes -> MemoryCard(index, imgRes) }
}

@Composable
fun GameStatBadge(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, fontFamily = MyCustomFont, fontSize = 12.sp, color = Color.Black, fontWeight = FontWeight.Bold)
        Box(modifier = Modifier.background(Color.Black, RoundedCornerShape(8.dp)).border(2.dp, Color(0xFFFFB74D), RoundedCornerShape(8.dp)).padding(horizontal = 12.dp, vertical = 4.dp)) {
            Text(text = value, fontFamily = MyCustomFont, fontSize = 18.sp, color = Color(0xFFFFB74D))
        }
    }
}

@Composable
fun GameOverlay(title: String, scoreDisplay: String? = null, bestScore: String? = null, primaryLabel: String, onPrimaryAction: () -> Unit, secondaryLabel: String, onSecondaryAction: () -> Unit, onExitAction: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.7f)), contentAlignment = Alignment.Center) {
        Box(modifier = Modifier.fillMaxWidth(0.85f)) {
            Box(modifier = Modifier.matchParentSize().offset(8.dp, 8.dp).background(Color.Black, RoundedCornerShape(20.dp)))
            Column(modifier = Modifier.background(Brush.verticalGradient(listOf(Color(0xFFFFF176), Color(0xFFFFB74D))), RoundedCornerShape(20.dp)).border(4.dp, Color.Black, RoundedCornerShape(20.dp)).padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = title, fontFamily = MyCustomFont, fontSize = 36.sp, color = Color.White, style = TextStyle(shadow = Shadow(Color.Black, Offset(4f, 4f), 2f)))
                scoreDisplay?.let {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("SCORE: $it", fontFamily = MyCustomFont, fontSize = 24.sp, color = Color.Black, fontWeight = FontWeight.ExtraBold)
                }
                bestScore?.let {
                    Text("PERSONAL BEST: $it", fontFamily = MyCustomFont, fontSize = 14.sp, color = Color.Black.copy(alpha = 0.6f))
                }
                Spacer(modifier = Modifier.height(32.dp))
                OverlayButton(primaryLabel, Color.White, Color.Black, onPrimaryAction)
                Spacer(modifier = Modifier.height(12.dp))
                OverlayButton(secondaryLabel, Color(0xFFAB47BC), Color.White, onSecondaryAction)
                Spacer(modifier = Modifier.height(12.dp))
                OverlayButton("MAIN MENU", Color.Black, Color.White, onExitAction)
            }
        }
    }
}

@Composable
fun OverlayButton(text: String, bgColor: Color, txtColor: Color, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(55.dp).border(2.dp, Color.Black, RoundedCornerShape(10.dp)), colors = ButtonDefaults.buttonColors(containerColor = bgColor), shape = RoundedCornerShape(10.dp)) {
        Text(text = text, fontFamily = MyCustomFont, color = txtColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}