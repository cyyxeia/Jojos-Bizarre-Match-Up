package com.example.myapplication.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface GameDao {
    // --- User Queries ---
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUser(user: User): Long

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getUserByEmail(email: String): User?

    @Query("UPDATE users SET topScore = :newScore WHERE uid = :userId AND :newScore > topScore")
    suspend fun updateTopScore(userId: Int, newScore: Int)

    // --- Card Queries ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun unlockCard(card: UnlockedCard)

    @Query("SELECT * FROM unlocked_cards WHERE userId = :userId")
    suspend fun getUnlockedCardsForUser(userId: Int): List<UnlockedCard>
}