package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// --- DATABASE USER MODEL ---
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val username: String,
    val email: String,
    val password: String
)

// --- LEADERBOARD ENTITY ---
@Entity(tableName = "leaderboard")
data class ScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val username: String,
    val score: Int,
    val difficulty: String,
    val timestamp: Long = System.currentTimeMillis()
)

// --- COLLECTION ENTITY ---
@Entity(tableName = "unlocked_cards", primaryKeys = ["standName", "userId"])
data class UnlockedCard(
    val standName: String,
    val userId: String,
    val isUnlocked: Boolean = false
)