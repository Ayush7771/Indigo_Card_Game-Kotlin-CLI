package indigo

fun main() {
    println(Deck.ranks.joinToString(" ") + "\n")
    println(Deck.suits.joinToString(" ") + "\n")
    Deck.printDeck()
}

object Deck{
    val suits = listOf("♦", "♥", "♠", "♣")
    val ranks = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

    val cards = mutableListOf<String>()

    init {
        for (suit in suits){
            for (rank in ranks){
                cards.add("$rank$suit")
            }
        }
    }

    fun printDeck(){
        println(cards.shuffled().joinToString(" "))
    }

}