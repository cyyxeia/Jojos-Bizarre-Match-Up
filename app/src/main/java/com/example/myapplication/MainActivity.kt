package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = JojoDatabase.getDatabase(this)
        val repository = GameRepository(database.gameDao())

        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(AuthViewModel::class.java)) return AuthViewModel(repository) as T
                if (modelClass.isAssignableFrom(GameViewModel::class.java)) return GameViewModel(repository) as T
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    JojoGameApp(factory)
                }
            }
        }
    }
}

@Composable
fun JojoGameApp(viewModelFactory: ViewModelProvider.Factory) {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel(factory = viewModelFactory)
    val gameViewModel: GameViewModel = viewModel(factory = viewModelFactory)

    val authState by authViewModel.authState.collectAsState()
    val currentUser = (authState as? AuthState.Success)?.user

    // THE FIX: This link ensures the GameViewModel knows who is logged in
    // Without this, the Personal Best query looks for 'null' and returns 0.
    LaunchedEffect(currentUser) {
        currentUser?.let { user ->
            gameViewModel.setUserId(user.id)
        }
    }

    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController, authViewModel) }
        composable("signup") { SignUpScreen(navController, authViewModel) }
        composable("main_menu") { MainMenuScreen(navController, currentUser) }
        composable("difficulty_select") { DifficultySelectScreen(navController) }

        composable("game_board/{difficulty}/{timer}") { backStackEntry ->
            val difficulty = backStackEntry.arguments?.getString("difficulty") ?: "Easy"
            val timerStr = backStackEntry.arguments?.getString("timer") ?: "1min"
            val seconds = when(timerStr) {
                "30s" -> 30
                "2mins" -> 120
                else -> 60
            }
            GameBoardScreen(
                navController = navController,
                viewModel = gameViewModel,
                difficulty = difficulty,
                user = currentUser,
                initialTime = seconds
            )
        }

        composable("profile") {
            // Passing 'currentUser' here fixes the "GUEST" display
            ProfileScreen(navController, currentUser, authViewModel, gameViewModel)
        }

        composable("leaderboard") { LeaderboardScreen(navController, gameViewModel) }
        composable("cards_collection") { CardsCollectionScreen(navController, gameViewModel) }
        composable("settings") { SettingsScreen(navController) }
    }
}