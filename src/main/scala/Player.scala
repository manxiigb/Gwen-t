import scala.collection.mutable.ArrayBuffer

/**
 * Represents a player in a card game.
 *
 * @param name    the name of the player
 * @param section the section or group the player belongs to
 * @param gems    number of gems (could be a score, currency, or resource)
 * @param deck    the player's deck of cards (cards yet to be drawn/played)
 * @param hand    the cards currently in the player's hand (available to play)
 */
class Player(val name: String,
             var section: String,
             var gems: Int,
             var deck: ArrayBuffer[Card],
             var hand: ArrayBuffer[Card]) {

  /**
   * Plays a card from the player's hand.
   *
   * The method checks if the card `c` is in the hand and if the hand is not empty.
   * If both conditions are true, the card is removed from the hand.
   *
   * @param c the card the player wants to play
   */
  def play(c: Card): Unit = {
    if (hand.contains(c) && hand.nonEmpty) then
      hand -= c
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
