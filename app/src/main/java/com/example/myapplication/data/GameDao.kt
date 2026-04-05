package com.example.myapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface GameDao {
    // --- USER LOGIC ---
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    // --- SCORE LOGIC ---
    @Insert
    suspend fun insertScore(score: ScoreEntity)

    @Query("SELECT * FROM leaderboard ORDER BY score DESC LIMIT 10")
    fun getTopTenScores(): Flow<List<ScoreEntity>>

    @Query("SELECT MAX(score) FROM leaderboard WHERE userId = :currentUserId")
    fun getPersonalBest(currentUserId: String): Flow<Int?>

    // --- COLLECTION LOGIC ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun unlockCard(card: UnlockedCard)

    @Query("SELECT * FROM unlocked_cards WHERE userId = :currentUserId")
    fun getCardsForUser(currentUserId: String): Flow<List<UnlockedCard>>
}