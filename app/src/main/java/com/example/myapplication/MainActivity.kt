package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.AuthState
import com.example.myapplication.data.AuthViewModel
import com.example.myapplication.data.GameRepository
import com.example.myapplication.data.JojoDatabase
import com.example.myapplication.data.User
import com.example.myapplication.R
import com.example.myapplication.data.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Initialize the Database and Repository
        val database = JojoDatabase.getDatabase(this)
        val repository = GameRepository(database.gameDao())

        // 2. Create a Factory to build the ViewModel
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
                    // 3. Pass the factory into your App Composable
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
    var currentUser by remember { mutableStateOf<User?>(null) }

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(navController = navController, viewModel = authViewModel)
        }
        composable("signup") {
            SignUpScreen(navController = navController, viewModel = authViewModel)
        }
        composable("main_menu") {
            val authState by authViewModel.authState.collectAsState()
            val user = (authState as? AuthState.Success)?.user
            MainMenuScreen(navController = navController, user = user)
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
                userId = currentUser?.uid
            )
        }
        composable("profile") {
            ProfileScreen(
                navController = navController,
                user = currentUser,
                viewModel = authViewModel
            )
        }

        composable("settings") {
            SettingsScreen(navController = navController)
        }
        //CYRUS
        composable("cards_collection") {
            Text("Cards Collection Placeholder")
        }
    }
}