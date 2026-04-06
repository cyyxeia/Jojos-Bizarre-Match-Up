package com.example.myapplication.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class GameViewModel(private val repository: GameRepository) : ViewModel() {

    private val _currentUserId = MutableStateFlow<String?>(null)
    val currentUserId: StateFlow<String?> = _currentUserId

    // Leaderboard flow
    val topScores: StateFlow<List<ScoreEntity>> = repository.topScores
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // Personal Best flow - This is what was returning 0
    @OptIn(ExperimentalCoroutinesApi::class)
    val currentUserHighScore: StateFlow<Int> = _currentUserId
        .flatMapLatest { id ->
            if (id == null) flowOf(0)
            else repository.gameDao.getPersonalBest(id).map { it ?: 0 }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    // Collection flow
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

    fun submitScore(userId: String, name: String, score: Int, difficulty: String) {
        viewModelScope.launch {
            repository.saveNewScore(userId, name, score, difficulty)
        }
    }

    fun unlockStand(name: String) {
        val userId = _currentUserId.value ?: return
        viewModelScope.launch {
            repository.unlockStand(name, userId)
        }
    }
}