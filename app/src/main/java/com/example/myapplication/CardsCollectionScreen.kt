package com.example.myapplication

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.data.GameViewModel
import com.example.myapplication.ui.theme.MyCustomFont

data class StandData(
    val name: String,
    val imageRes: Int,
    val description: String
)

val standRegistry = listOf(
    StandData("star_platinum", R.drawable.star_platinum, "Incredible strength, speed, and the power to stop time."),
    StandData("the_world", R.drawable.the_world, "Possesses extreme power and can stop time for several seconds."),
    StandData("hermit_purple", R.drawable.hermit_purple, "Thorny vines used for divination and grappling."),
    StandData("hierophant_green", R.drawable.hierophant_green, "Long-range stand capable of the Emerald Splash attack."),
    StandData("silver_chariot", R.drawable.silver_chariot, "A master swordsman with blindingly fast rapier strikes."),
    StandData("crazy_diamond", R.drawable.crazy_diamond, "Can restore objects or organisms to a previous state."),
    StandData("killer_queen", R.drawable.killer_queen, "Turns anything it touches into a powerful bomb."),
    StandData("the_hand", R.drawable.the_hand, "Can erase space itself using its right palm."),
    StandData("gold_experience", R.drawable.gold_experience, "Gives life to inorganic objects, turning them into animals or plants."),
    StandData("sticky_fingers", R.drawable.sticky_fingers, "Creates zippers on any surface to open portals or detach limbs."),
    StandData("king_crimson", R.drawable.king_crimson, "Erases a timeframe of several seconds and predicts the future."),
    StandData("stone_free", R.drawable.stone_free, "Unravels its body into string for mobility and binding."),
    StandData("whitesnake", R.drawable.whitesnake, "Extracts the soul and stand of others in the form of DISCs."),
    StandData("tusk", R.drawable.tusk, "Uses the Spin to fire fingernails like high-speed bullets."),
    StandData("soft_and_wet", R.drawable.soft_and_wet, "Releases bubbles that 'plunder' properties like sight or friction.")
)

@Composable
fun CardsCollectionScreen(navController: NavController, viewModel: GameViewModel) {
    val unlockedCards by viewModel.unlockedCards.collectAsState()
    val unlockedNames = unlockedCards.map { it.standName }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_main),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(modifier = Modifier.fillMaxSize().statusBarsPadding().padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.background(Color.Black, CircleShape).border(2.dp, Color.White, CircleShape)
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = "COLLECTION",
                    fontFamily = MyCustomFont,
                    fontSize = 32.sp,
                    color = Color.White,
                    style = TextStyle(shadow = Shadow(Color.Black, Offset(4f, 4f), 2f))
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(15.dp))
                    .border(2.dp, Color.Black, RoundedCornerShape(15.dp))
                    .padding(8.dp)
            ) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2), // Changed to 2 columns so text is readable
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(standRegistry) { stand ->
                        val isUnlocked = unlockedNames.contains(stand.name)
                        CollectionItem(stand, isUnlocked)
                    }
                }
            }
        }
    }
}

@Composable
fun CollectionItem(stand: StandData, isUnlocked: Boolean) {
    val matrix = ColorMatrix().apply { setToSaturation(if (isUnlocked) 1f else 0f) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .aspectRatio(1f)
                .clip(RoundedCornerShape(10.dp))
                .border(2.dp, if (isUnlocked) Color(0xFFFFB74D) else Color.Gray, RoundedCornerShape(10.dp))
        ) {
            Image(
                painter = painterResource(id = stand.imageRes),
                contentDescription = stand.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                colorFilter = ColorFilter.colorMatrix(matrix)
            )
            if (!isUnlocked) {
                Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.6f)), contentAlignment = Alignment.Center) {
                    Text("LOCKED", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isUnlocked) stand.name.replace("_", " ").uppercase() else "???",
            fontFamily = MyCustomFont,
            fontSize = 14.sp,
            color = if (isUnlocked) Color(0xFFFFB74D) else Color.Gray,
            textAlign = TextAlign.Center
        )

        if (isUnlocked) {
            Text(
                text = stand.description,
                fontSize = 10.sp,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                lineHeight = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}