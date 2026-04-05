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

// Import everything from your data package
import com.example.myapplication.data.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Initialize Database and Repository
        val database = JojoDatabase.getDatabase(this)
        val repository = GameRepository(database.gameDao())

        // 2. Factory to create ViewModels with the Repository
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
                    return AuthViewModel(repository) as T
                }
                if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
                    return GameViewModel(repository) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    JojoGameApp(factory)
                }
            }
        }
    }
}

@Composable
fun JojoGameApp(viewModelFactory: ViewModelProvider.Factory) {
    val navController = rememberNavController()

    // ViewModels initialized once at the top level
    val authViewModel: AuthViewModel = viewModel(factory = viewModelFactory)
    val gameViewModel: GameViewModel = viewModel(factory = viewModelFactory)

    // Collect AuthState to track the current user
    val authState by authViewModel.authState.collectAsState()
    val currentUser = (authState as? AuthState.Success)?.user

    // --- THE BRIDGE LOGIC ---
    // Links the logged-in user to the GameViewModel so cards and scores load for them
    LaunchedEffect(currentUser) {
        currentUser?.let { user ->
            gameViewModel.setUserId(user.id)
        }
    }

    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            LoginScreen(navController = navController, viewModel = authViewModel)
        }

        composable("signup") {
            SignUpScreen(navController = navController, viewModel = authViewModel)
        }

        composable("main_menu") {
            MainMenuScreen(navController = navController, user = currentUser)
        }

        composable("difficulty_select") {
            DifficultySelectScreen(navController = navController)
        }

        composable("game_board/{difficulty}") { backStackEntry ->
            val difficulty = backStackEntry.arguments?.getString("difficulty") ?: "Easy"
            GameBoardScreen(
                navController = navController,
                viewModel = gameViewModel,
                difficulty = difficulty,
                userId = currentUser?.id
            )
        }

        composable("profile") {
            ProfileScreen(
                navController = navController,
                user = currentUser,
                viewModel = authViewModel,
                gameViewModel = gameViewModel
            )
        }

        composable("settings") {
            SettingsScreen(navController = navController)
        }

        composable("leaderboard") {
            LeaderboardScreen(navController = navController, viewModel = gameViewModel)
        }

        composable("cards_collection") {
            CardsCollectionScreen(navController = navController, viewModel = gameViewModel)
        }
    }
}