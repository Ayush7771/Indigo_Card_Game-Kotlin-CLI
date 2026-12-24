package indigo

import indigo.Deck.get
import indigo.Deck.resetCard
import indigo.Deck.shuffle

fun main() {
    indigo()
}

fun indigo(){

    while (true){
        println("Choose an action (reset, shuffle, get, exit):")
        val action = readln()
        when(action){
            "reset" -> resetCard()

            "shuffle" -> shuffle()

            "get" -> get()

            "exit" -> {
                println("Bye!")
                break
            }

            else -> println("Wrong action.")
        }
    }
}

object Deck {
    val suits = listOf("♦", "♥", "♠", "♣")
    val ranks = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

    val cards = mutableListOf<String>()


    fun resetCard() {
        cards.clear()
        for (suit in suits) {
            for (rank in ranks) {
                cards.add("$rank$suit")
            }
        }
        println("Card deck is reset.")
    }

    fun shuffle(){
        cards.shuffle()
        println("Card deck is shuffled.")
    }

    fun get() {
        println("Number of cards:")
        val input = readln().toIntOrNull()
        if (input in 1..52){
            if (input!! <= cards.size){
                repeat(input){
                    print(cards.first() + " ")
                    cards.removeFirst()
                }
                println()
            } else {
                println("The remaining cards are insufficient to meet the request.")
            }

        } else {
            println("Invalid number of cards.")
        }
    }

}