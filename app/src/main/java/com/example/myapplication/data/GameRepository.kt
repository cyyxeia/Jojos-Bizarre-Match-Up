package com.example.myapplication.data

import kotlinx.coroutines.flow.Flow

class GameRepository(val gameDao: GameDao) {

    // --- LEADERBOARD ---
    val topScores: Flow<List<ScoreEntity>> = gameDao.getTopTenScores()

    suspend fun saveNewScore(userId: String, username: String, score: Int, difficulty: String) {
        gameDao.insertScore(ScoreEntity(userId = userId, username = username, score = score, difficulty = difficulty))
    }

    // --- COLLECTION ---
    fun getCardsForUser(userId: String): Flow<List<UnlockedCard>> {
        return gameDao.getCardsForUser(userId)
    }

    // This is the function that was likely missing the connection
    suspend fun unlockStand(name: String, userId: String) {
        gameDao.unlockCard(UnlockedCard(standName = name, userId = userId, isUnlocked = true))
    }
}