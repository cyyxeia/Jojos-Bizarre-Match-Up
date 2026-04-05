    package com.example.myapplication

    import androidx.compose.foundation.Image
    import androidx.compose.foundation.background
    import androidx.compose.foundation.border
    import androidx.compose.foundation.layout.*
    import androidx.compose.foundation.lazy.LazyColumn
    import androidx.compose.foundation.lazy.itemsIndexed
    import androidx.compose.foundation.shape.CircleShape
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.material.icons.Icons
    import androidx.compose.material.icons.filled.ArrowBack
    import androidx.compose.material3.*
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.collectAsState
    import androidx.compose.runtime.getValue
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
    import com.example.myapplication.data.GameViewModel
    import com.example.myapplication.data.ScoreEntity
    import com.example.myapplication.ui.theme.MyCustomFont

    @Composable
    fun LeaderboardScreen(navController: NavController, viewModel: GameViewModel) {
        // 1. Pull the REAL scores from your database
        val realRankings by viewModel.topScores.collectAsState()

        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.bg_main),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(16.dp)
            ) {
                // Header Row (Matches your original design)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { navController.popBackStack() },
                        modifier = Modifier
                            .background(Color.Black, CircleShape)
                            .border(2.dp, Color.White, CircleShape)
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "HALL OF FAME",
                        fontFamily = MyCustomFont,
                        fontSize = 30.sp,
                        color = Color.White,
                        style = TextStyle(shadow = Shadow(Color.Black, Offset(4f, 4f), 2f))
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                        .border(3.dp, Color.Black, RoundedCornerShape(20.dp))
                        .padding(8.dp)
                ) {
                    // 2. Display real scores or a message if empty
                    if (realRankings.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("NO LEGENDS YET", color = Color.Gray, fontFamily = MyCustomFont)
                        }
                    } else {
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            itemsIndexed(realRankings) { index, entry ->
                                // Use the same row design as before
                                LeaderboardRow(rank = index + 1, entry = entry)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { navController.navigate("main_menu") { popUpTo("main_menu") { inclusive = true } } },
                    modifier = Modifier.fillMaxWidth().height(60.dp).border(3.dp, Color.Black, RoundedCornerShape(12.dp)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("MAIN MENU", fontFamily = MyCustomFont, color = Color.Black, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    @Composable
    fun LeaderboardRow(rank: Int, entry: ScoreEntity) {
        val rankColor = when (rank) {
            1 -> Color(0xFFFFD700)
            2 -> Color(0xFFC0C0C0)
            3 -> Color(0xFFCD7F32)
            else -> Color.White.copy(alpha = 0.8f)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(rankColor.copy(alpha = 0.25f), Color.Transparent)
                    ),
                    shape = RoundedCornerShape(12.dp)
                )
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(36.dp).background(rankColor, CircleShape).border(2.dp, Color.Black, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = rank.toString(), fontWeight = FontWeight.ExtraBold, color = Color.Black, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = entry.username, fontFamily = MyCustomFont, fontSize = 18.sp, color = Color.White)
                Text(text = "MODE: ${entry.difficulty.uppercase()}", fontSize = 11.sp, color = rankColor.copy(alpha = 0.8f), fontWeight = FontWeight.Bold)
            }

            Text(text = entry.score.toString(), fontFamily = MyCustomFont, fontSize = 22.sp, color = Color.White)
        }
    }