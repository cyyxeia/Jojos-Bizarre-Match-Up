package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 1. LEADERBOARD ENTITY
 * Now includes userId to track which player achieved the score.
 */
@Entity(tableName = "leaderboard")
data class ScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val username: String,
    val score: Int,
    val difficulty: String,
    val timestamp: Long = System.currentTimeMillis()
)

/**
 * 2. COLLECTION ENTITY
 * Uses a Composite Primary Key (standName + userId).
 * This allows "Star Platinum" to be saved separately for every unique User ID.
 */
@Entity(tableName = "unlocked_cards", primaryKeys = ["standName", "userId"])
data class UnlockedCard(
    val standName: String,
    val userId: String,
    val isUnlocked: Boolean = false
)

/**
 * 3. USER MODEL
 * Standard model for the current session.
 */
data class User(
    val id: String,
    val username: String,
    val email: String
)