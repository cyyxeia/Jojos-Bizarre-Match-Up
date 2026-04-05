package com.example.myapplication.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ScoreEntity::class, UnlockedCard::class],
    version = 1,
    exportSchema = false
)
abstract class JojoDatabase : RoomDatabase() {
    abstract fun gameDao(): GameDao

    companion object {
        @Volatile
        private var INSTANCE: JojoDatabase? = null

        fun getDatabase(context: Context): JojoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    JojoDatabase::class.java,
                    "jojo_database"
                )
                    .fallbackToDestructiveMigration() // Useful for development if you change the table structure
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}