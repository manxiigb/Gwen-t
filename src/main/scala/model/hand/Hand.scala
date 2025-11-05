package model.hand

import model.board.PlayBoard
import model.card.TCard
import scala.collection.mutable.ArrayBuffer

/**
 * Represents the set of cards a player currently holds in their hand.
 *
 * The `Hand` class manages the cards that a player can play during their turn.
 * It allows adding cards to the hand, removing them when played, and retrieving
 * all cards currently held. Each card in the hand is an instance of [[TCard]].
 *
 * ## Responsibilities
 * - Store and manage cards currently available to the player.
 * - Handle playing cards onto the player’s [[PlayBoard]].
 * - Ensure that only cards present in the hand can be played.
 *
 * ## Example
 * {{{
 * val hand = new Hand()
 * val card = new SomeCard("Archer")
 * hand.placeCard(card)
 * hand.playCard(card, player.getSide)
 * }}}
 */
class Hand {

  /** The collection of cards currently in the player's hand. */
  protected val handCards: ArrayBuffer[TCard] = ArrayBuffer()

  /**
   * Retrieves all cards currently in the player's hand.
   *
   * @return an `ArrayBuffer` containing all cards in hand.
   */
  def getHandCards: ArrayBuffer[TCard] = {
    handCards
  }

  /**
   * Plays a card from the player's hand onto the given board.
   *
   * The method checks that the card exists in the hand and that the hand is not empty.
   * If the card is present, it is removed from the hand and played on the provided [[PlayBoard]].
   * If the card is not found, a [[NoSuchElementException]] is thrown.
   *
   * @param c the card to be played.
   * @param board the board on which the card will be played.
   * @throws NoSuchElementException if the card is not found in the hand.
   */
  def playCard(c: TCard, board: PlayBoard): Unit = {
    if (handCards.contains(c) && handCards.nonEmpty) then {
      handCards -= c
      board.playIn(c)
    }
    else throw new NoSuchElementException(s"Card $c is not in your hand")
  }

  /**
   * Adds a new card to the player's hand.
   *
   * @param c the card to be added.
   */
  def placeCard(c: TCard): Unit = {
    handCards.append(c)
  }
}
