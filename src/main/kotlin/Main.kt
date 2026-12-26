package indigo

import indigo.Deck.computerMove
import indigo.Deck.isGameOver
import indigo.Deck.playerMove
import kotlin.properties.Delegates


fun main() {
    indigo()
}

fun indigo() {

    if (Deck.isPlayerFirst) {
        while (true) {
            if (playerMove()) {
                println("Game Over")
                break
            }
            if (isGameOver()) break

            computerMove()
            if (isGameOver()) break
        }
    } else {
        while (true) {
            computerMove()
            if (isGameOver()) break

            if (playerMove()) {
                println("Game Over")
                break
            }
            if (isGameOver()) break
        }
    }
}

data class Card(val rank: Rank, val suit: Suit)

object Deck {

    val totalCards = mutableListOf<Card>()
    val cardsOnTable = mutableListOf<Card>()

    val playerCards = mutableListOf<Card>()
    val computerCards = mutableListOf<Card>()

    var playerWinCards = 0
    var computerWinCards = 0

    var playerScore = 0
    var computerScore = 0

    var isPlayerFirst by Delegates.notNull<Boolean>()


    init {
        startGame()
    }

    var lastWin = if (isPlayerFirst) "Player" else "Computer"

    fun startGame() {
        println("Indigo Card Game")

        while (true) {
            println("Play first?")
            val playerFIrst = readln()
            if (playerFIrst.equals("yes", ignoreCase = false)) {
                isPlayerFirst = true
                break
            } else if (playerFIrst.equals("no", ignoreCase = false)) {
                isPlayerFirst = false
                break
            }
        }

        for (suit in Suit.entries) {
            for (rank in Rank.entries) {
                totalCards.add(Card(rank, suit))
            }
        }
        totalCards.shuffle()

        repeat(4) {
            cardsOnTable.add(totalCards.first()).also { totalCards.removeFirst() }
        }

        addCards()

        val initialCard = buildString {
            repeat(4) {
                append("${cardsOnTable[it].rank.label}${cardsOnTable[it].suit.symbol} ")
            }
        }

        println("Initial cards on the table: $initialCard\n")
    }


    fun addCards() {
        repeat(6) {
            playerCards.add(totalCards.first()).also { totalCards.removeFirst() }
        }

        repeat(6) {
            computerCards.add(totalCards.first()).also { totalCards.removeFirst() }
        }
    }

    fun topCard(): String {
        return if (cardsOnTable.isEmpty()) "No cards on the table"
        else "${cardsOnTable.size} cards on the table, and the top card is ${cardsOnTable.last().rank.label}${cardsOnTable.last().suit.symbol}"
    }

    fun tableCardWins(seat: String) {
        println("""
                $seat wins cards
                Score: Player $playerScore - Computer $computerScore
                Cards: Player $playerWinCards - Computer $computerWinCards
                
            """.trimIndent()
        )
        lastWin = seat
    }


    fun playerMove(): Boolean {
        println(topCard())

        val cardInHand = buildString {
            repeat(playerCards.size) {
                append("${it + 1})${playerCards[it].rank.label}${playerCards[it].suit.symbol} ")
            }
        }

        println("Cards in hand: $cardInHand")

        while (true) {
            println("Choose a card to play (1-${playerCards.size}):")

            val inputOrExit = readln()

            if (inputOrExit == "exit") {
                return true
            }
            try {
                val input = inputOrExit.toInt()

                if (input in 1..playerCards.size) {
                    cardsOnTable.add(playerCards[input - 1])
                    when {
                        cardsOnTable.size > 1 && playerCards[input - 1].suit == cardsOnTable[cardsOnTable.lastIndex - 1].suit ||
                                cardsOnTable.size > 1 && playerCards[input - 1].rank == cardsOnTable[cardsOnTable.lastIndex - 1].rank -> {
                            for (card in cardsOnTable) {
                                val scoreCards = listOf("A", "10", "J", "Q", "K")
                                if (scoreCards.contains(card.rank.label)) playerScore++
                                playerWinCards++
                            }
                            cardsOnTable.clear()
                            tableCardWins("Player")
                        }
                    }
                    playerCards.removeAt(input - 1)
                    break
                }
            } catch (_: Exception) {

            }

        }

        println()
        if (playerCards.isEmpty() && computerCards.isEmpty() && totalCards.isNotEmpty()) addCards()
        return false
    }

    fun computerMove() {
        println(topCard())
        val pickCard = computerCards.first()
        println("Computer plays ${pickCard.rank.label}${pickCard.suit.symbol}")

        cardsOnTable.add(computerCards.first())
        when {
            cardsOnTable.size > 1 && pickCard.suit == cardsOnTable[cardsOnTable.lastIndex - 1].suit ||
                    cardsOnTable.size > 1 && pickCard.rank == cardsOnTable[cardsOnTable.lastIndex - 1].rank -> {
                for (card in cardsOnTable) {
                    val scoreCards = listOf("A", "10", "J", "Q", "K")
                    if (scoreCards.contains(card.rank.label)) computerScore++
                    computerWinCards++
                }
                cardsOnTable.clear()
                tableCardWins("Computer")
            }
        }

        computerCards.removeFirst()

        if (playerCards.isEmpty() && computerCards.isEmpty() && totalCards.isNotEmpty()) addCards()
    }

    fun isGameOver(): Boolean {
        if (playerCards.isEmpty() && computerCards.isEmpty() && totalCards.isEmpty()) {

            when(lastWin){
                "Player" -> {
                    for (card in cardsOnTable) {
                        val scoreCards = listOf("A", "10", "J", "Q", "K")
                        if (scoreCards.contains(card.rank.label)) playerScore++
                        playerWinCards++
                    }


                }
                "Computer" -> {
                    for (card in cardsOnTable) {
                        val scoreCards = listOf("A", "10", "J", "Q", "K")
                        if (scoreCards.contains(card.rank.label)) computerScore++
                        computerWinCards++
                    }
                }
            }

            when{
                playerWinCards > computerWinCards -> playerScore += 3
                computerWinCards > playerWinCards -> computerScore += 3
                else -> {
                    if (isPlayerFirst) playerScore += 3
                    else computerScore += 3
                }
            }

            println(topCard())
            println("Score: Player $playerScore - Computer $computerScore\n" +
                    "Cards: Player $playerWinCards - Computer $computerWinCards")
            println("Game Over")
            return true
        }
        return false
    }

}


enum class Rank(val label: String, val value: Int) {
    ACE("A", 1), TWO("2", 2), THREE("3", 3), FOUR("4", 4),
    FIVE("5", 5), SIX("6", 6), SEVEN("7", 7), EIGHT("8", 8),
    NINE("9", 9), TEN("10", 10), JOKER("J", 11), QUEEN("Q", 12),
    KING("K", 13);
}

enum class Suit(val symbol: String) {
    CLUB("♣"), DIAMOND("♦"),
    HEART("♥"), SPADE("♠");
}