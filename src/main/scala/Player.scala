import scala.collection.mutable.ArrayBuffer

/**
 * Represents a player in a card game.
 *
 * @param name    the name of the player
 * @param gems    number of gems (could be a score, currency, or resource)
 * @param deck    the player's deck of cards (cards yet to be drawn/played)
 * @param hand    the cards currently in the player's hand (available to play)
 */
class Player(val name: String,
             var gems: Int,
             var deck: ArrayBuffer[Card],
             var hand: ArrayBuffer[Card]) {

  /**
   * Plays a card from the player's hand.
   *
   * The method checks if the card `c` is in the hand and if the hand is not empty.
   * If both conditions are true, the card is removed from the hand.
   * And played in the board
   *
   * @param c the card the player wants to play
   * @param b the board the player plays
   */
  def play(c: Card, b: Board): Unit = {
    if (hand.contains(c) && hand.nonEmpty) then {
      hand -= c
      b.playIn(c)
    }
  }

  /**
   * Steals (draws) the top card from the player's deck and adds it to their hand.
   *
   * The "top card" is represented by the first element in the `deck` (head).
   * If the deck is not empty:
   *   - the top card is removed from the deck
   *   - and added to the player's hand
   */
  def steal(): Unit = {
    if deck.nonEmpty then
      val top_card = deck.head
      deck -= top_card
      hand += top_card
  }
}
