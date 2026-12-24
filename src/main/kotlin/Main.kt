package indigo

import indigo.Deck.addCards
import indigo.Deck.cardsOnTable
import indigo.Deck.computerCards
import indigo.Deck.computerMove
import indigo.Deck.isGameOver
import indigo.Deck.playerCards
import indigo.Deck.playerMove
import indigo.Deck.totalCards


fun main() {
    indigo()
}

fun indigo() {
    var isPlayerFirst = true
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

    if (isPlayerFirst) {
        while (true) {
            if (playerMove() || isGameOver()) {
                println("Game Over")
                break
            }
            computerMove()
            if (isGameOver()) {
                println("Game Over")
                break
            }
        }
    } else {
        while (true) {
            computerMove()
            if (isGameOver()) {
                println("Game Over")
                break
            }

            if (playerMove() || isGameOver()) {
                println("Game Over")
                break
            }
        }
    }
}

object Deck {
    val suits = listOf("♦", "♥", "♠", "♣")
    val ranks = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

    val totalCards = mutableListOf<String>()
    val cardsOnTable = mutableListOf<String>()
    val playerCards = mutableListOf<String>()
    val computerCards = mutableListOf<String>()

    init {
        startGame()
    }

    fun startGame() {
        for (suit in suits) {
            for (rank in ranks) {
                totalCards.add("$rank$suit")
            }
        }
        totalCards.shuffle()

        repeat(4) {
            cardsOnTable.add(totalCards.first()).also { totalCards.removeFirst() }
        }

        addCards()

        println("Initial cards on the table: ${cardsOnTable.joinToString(" ")}\n")
    }


    fun addCards() {
        repeat(6) {
            playerCards.add(totalCards.first()).also { totalCards.removeFirst() }
        }

        repeat(6) {
            computerCards.add(totalCards.first()).also { totalCards.removeFirst() }
        }
    }


    fun playerMove(): Boolean {
        println("${cardsOnTable.size} cards on the table, and the top card is ${cardsOnTable.last()}")
        val cardInHand = buildString {
            repeat(playerCards.size) {
                append("${it + 1})${playerCards[it]} ")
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
                    cardsOnTable.add(playerCards[input - 1]).also { playerCards.removeAt(input - 1)}
                    break
                }
            } catch (e : Exception){

            }

        }
        println()
        if (playerCards.isEmpty() && computerCards.isEmpty() && totalCards.isNotEmpty()) addCards()
        return false
    }

    fun computerMove() {
        println("${cardsOnTable.size} cards on the table, and the top card is ${cardsOnTable.last()}")
        println("Computer plays ${computerCards.first()}")
        cardsOnTable.add(computerCards.first()).also { computerCards.removeFirst()}
        println()
        if (playerCards.isEmpty() && computerCards.isEmpty() && totalCards.isNotEmpty()) addCards()
    }

    fun isGameOver(): Boolean {
        if (cardsOnTable.size == 52){
            println("${cardsOnTable.size} cards on the table, and the top card is ${cardsOnTable.last()}")
            return true
        }
        return false
    }

}