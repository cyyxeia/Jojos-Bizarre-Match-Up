package com.example.myapplication.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class GameViewModel(private val repository: GameRepository) : ViewModel() {

    private val _currentUserId = MutableStateFlow<String?>(null)
    val currentUserId: StateFlow<String?> = _currentUserId

    // 1. Global Leaderboard
    val topScores: StateFlow<List<ScoreEntity>> = repository.topScores
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // 2. Filtered Collection
    @OptIn(ExperimentalCoroutinesApi::class)
    val unlockedCards: StateFlow<List<UnlockedCard>> = _currentUserId
        .flatMapLatest { id ->
            if (id == null) flowOf(emptyList())
            else repository.getCardsForUser(id)
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun setUserId(id: String) {
        _currentUserId.value = id
    }

    fun getPersonalBest(username: String): Int {
        return topScores.value
            .filter { it.username.equals(username, ignoreCase = true) }
            .maxOfOrNull { it.score } ?: 0
    }

    fun submitScore(userId: String, name: String, score: Int, difficulty: String) {
        viewModelScope.launch {
            repository.saveNewScore(userId, name, score, difficulty)
        }
    }

    // THE FIX: This function now correctly passes the current user's ID
    fun unlockStand(name: String) {
        val userId = _currentUserId.value ?: return
        viewModelScope.launch {
            repository.unlockStand(name, userId)
        }
    }
}