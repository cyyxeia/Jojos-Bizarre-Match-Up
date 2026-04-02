package com.example.myapplication.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class GameCard(
    val uniqueId: Int, // Distinguishes the two identical cards
    val character: JojoCharacter,
    var isFlipped: Boolean = false,
    var isMatched: Boolean = false
)

class GameViewModel(private val repository: GameRepository) : ViewModel() {

    private val _cards = MutableStateFlow<List<GameCard>>(emptyList())
    val cards: StateFlow<List<GameCard>> = _cards

    private val _timeLeft = MutableStateFlow(0)
    val timeLeft: StateFlow<Int> = _timeLeft

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    private var flippedIndices = mutableListOf<Int>()
    private var isProcessingMatch = false
    private var currentUserId: Int = -1

    fun startGame(difficulty: String, userId: Int?) {
        currentUserId = userId ?: -1
        _score.value = 0
        flippedIndices.clear()
        isProcessingMatch = false

        // Grid sizes: Easy(4x4)=8 pairs, Intermediate(6x6)=18 pairs, Hard(8x8)=32 pairs
        val pairCount = when (difficulty) {
            "Easy" -> 8
            "Intermediate" -> 18
            "Hard" -> 32
            else -> 8
        }

        // Timer settings
        _timeLeft.value = when (difficulty) {
            "Easy" -> 30
            "Intermediate" -> 45
            "Hard" -> 60
            else -> 30
        }

        // Make sure we don't request more pairs than we have characters in our Wiki!
        val safePairCount = minOf(pairCount, JojoWiki.allCharacters.size)

        val selectedChars = JojoWiki.allCharacters.shuffled().take(safePairCount)
        val deck = (selectedChars + selectedChars).mapIndexed { index, char ->
            GameCard(uniqueId = index, character = char)
        }.shuffled()

        _cards.value = deck
        startTimer()
    }

    private fun startTimer() {
        viewModelScope.launch {
            while (_timeLeft.value > 0 && !_cards.value.all { it.isMatched }) {
                delay(1000L)
                _timeLeft.value -= 1
            }
            if (_cards.value.all { it.isMatched }) {
                _score.value += (_timeLeft.value * 10) // Bonus points!
                // TODO: Save top score to repository here
            }
        }
    }

    fun onCardClicked(index: Int) {
        if (isProcessingMatch || _timeLeft.value <= 0) return

        val currentCards = _cards.value.toMutableList()
        val card = currentCards[index]

        if (card.isFlipped || card.isMatched) return

        card.isFlipped = true
        flippedIndices.add(index)
        _cards.value = currentCards

        if (flippedIndices.size == 2) {
            checkForMatch()
        }
    }

    private fun checkForMatch() {
        isProcessingMatch = true
        viewModelScope.launch {
            delay(1000L) // Let the user see the cards for a second

            val currentCards = _cards.value.toMutableList()
            val index1 = flippedIndices[0]
            val index2 = flippedIndices[1]
            val card1 = currentCards[index1]
            val card2 = currentCards[index2]

            if (card1.character.id == card2.character.id) {
                card1.isMatched = true
                card2.isMatched = true
                _score.value += 100

                // Unlock the card in the database!
                if (currentUserId != -1) {
                    repository.unlockNewCard(currentUserId, card1.character.id)
                }
            } else {
                card1.isFlipped = false
                card2.isFlipped = false
            }

            _cards.value = currentCards
            flippedIndices.clear()
            isProcessingMatch = false
        }
    }
}
