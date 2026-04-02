package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val uid: Int = 0,
    val username: String,
    val email: String,
    val passwordHash: String, // In a real app, never store plain text passwords!
    val topScore: Int = 0
)

@Entity(tableName = "unlocked_cards")
data class UnlockedCard(
    @PrimaryKey val characterId: Int, // This will link to the static JojoWiki ID
    val userId: Int,                  // Which user unlocked this card
    val dateUnlocked: Long
)
