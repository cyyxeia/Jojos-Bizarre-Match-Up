package com.example.myapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    // --- SCORE LOGIC ---
    @Insert
    suspend fun insertScore(score: ScoreEntity)

    // Gets global top 10 for the Hall of Fame
    @Query("SELECT * FROM leaderboard ORDER BY score DESC LIMIT 10")
    fun getTopTenScores(): Flow<List<ScoreEntity>>

    // Gets personal best for a specific user
    @Query("SELECT MAX(score) FROM leaderboard WHERE userId = :currentUserId")
    fun getPersonalBest(currentUserId: String): Flow<Int?>

    // --- COLLECTION LOGIC ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun unlockCard(card: UnlockedCard)

    // ONLY returns cards that belong to the logged-in user
    @Query("SELECT * FROM unlocked_cards WHERE userId = :currentUserId")
    fun getCardsForUser(currentUserId: String): Flow<List<UnlockedCard>>
}