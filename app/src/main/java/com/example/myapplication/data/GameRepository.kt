package com.example.myapplication.data

class GameRepository(private val gameDao: GameDao) {

    suspend fun registerUser(user: User): Boolean {
        val id = gameDao.insertUser(user)
        return id != -1L // Returns true if successful, false if email already exists
    }

    suspend fun loginUser(email: String, passwordHash: String): User? {
        val user = gameDao.getUserByEmail(email)
        if (user != null && user.passwordHash == passwordHash) {
            return user
        }
        return null
    }

    suspend fun unlockNewCard(userId: Int, characterId: Int) {
        val card = UnlockedCard(characterId = characterId, userId = userId, dateUnlocked = System.currentTimeMillis())
        gameDao.unlockCard(card)
    }

    suspend fun getUserUnlockedCards(userId: Int): List<UnlockedCard> {
        return gameDao.getUnlockedCardsForUser(userId)
    }
}