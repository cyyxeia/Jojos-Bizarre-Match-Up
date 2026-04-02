package com.example.myapplication.data

import com.example.myapplication.R // Make sure this is your app's R file!

data class JojoCharacter(
    val id: Int,
    val name: String,
    val standName: String,
    val quote: String,
    val imageRes: Int
)

object JojoWiki {
    val allCharacters = listOf(
        JojoCharacter(1, "Jotaro Kujo", "Star Platinum", "Yare Yare Daze...", R.drawable.bg_main), // Replace bg_main with character images later
        JojoCharacter(2, "Dio Brando", "The World", "Muda Muda Muda!", R.drawable.bg_main),
        JojoCharacter(3, "Joseph Joestar", "Hermit Purple", "Oh No!", R.drawable.bg_main),
        JojoCharacter(4, "Josuke Higashikata", "Crazy Diamond", "Great!", R.drawable.bg_main),
        JojoCharacter(5, "Giorno Giovanna", "Gold Experience", "I have a dream.", R.drawable.bg_main),
        JojoCharacter(6, "Jolyne Cujoh", "Stone Free", "Yare Yare Dawa.", R.drawable.bg_main),
        JojoCharacter(7, "Jonathan Joestar", "Hamon", "Sunlight Yellow Overdrive!", R.drawable.bg_main),
        JojoCharacter(8, "Robert E.O. Speedwagon", "None", "Speedwagon withdraws coolly.", R.drawable.bg_main)
        // Note: For an 8x8 hard mode, you'll eventually need 32 unique characters here!
    )
}

