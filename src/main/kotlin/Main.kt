package indigo

fun main() {
    println(Deck.ranks.joinToString(" ") + "\n")
    println(Deck.suits.joinToString(" ") + "\n")
    Deck.printDeck()
}

object Deck{
    val suits = listOf("♦", "♥", "♠", "♣")
    val ranks = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

    fun printDeck(){
        for (suit in suits.shuffled()){
            for (rank in ranks.shuffled()){
                print("$rank$suit ")
            }
        }
    }

}