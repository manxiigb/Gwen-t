package model.deck

import model.card.TCard
import scala.collection.mutable.ArrayBuffer

/**
 * Represents a player's deck of cards.
 *
 * The `Deck` class manages the collection of cards a player can draw from during the game.
 * It provides methods to draw (steal) a card from the top of the deck and to access all
 * remaining cards. Each card in the deck is an instance of [[TCard]].
 *
 * ## Responsibilities
 * - Store and manage the player's deck of cards.
 * - Handle drawing cards safely, ensuring that cards cannot be drawn from an empty deck.
 * - Provide access to the current list of cards in the deck.
 *
 * ## Example
 * {{{
 * val deck = new Deck()
 * deck.getDeckCards.append(someCard)
 * val drawnCard = deck.stealCard()
 * println(deck.getDeckCards.size)  // one less than before
 * }}}
 */
class Deck {

  /** The collection of cards currently in the player's deck. */
  protected val deckCards: ArrayBuffer[TCard] = ArrayBuffer()

  /**
   * Draws (steals) the top card from the deck.
   *
   * The card at the top (the first element) of the deck is removed and returned.
   * If the deck is empty, a [[NoSuchElementException]] is thrown.
   *
   * @return the card drawn from the top of the deck.
   * @throws NoSuchElementException if the deck is empty.
   */
  def stealCard(): TCard = {
    if (deckCards.isEmpty) {
      throw new NoSuchElementException("Cannot draw a card from an empty deck")
    }
    val card = deckCards.head
    deckCards.remove(0)
    card
  }

  /**
   * Retrieves all cards currently in the deck.
   *
   * @return an `ArrayBuffer` containing the cards in the deck.
   */
  def getDeckCards: ArrayBuffer[TCard] = {
    deckCards
  }
}
