package controller.factory

import model.card._
import scala.util.Random
import model.deck.Deck

/**
 * Factory for creating complete decks of cards.
 *
 * This factory uses composition to delegate card creation to
 * specialized card factories, then assembles them into a Deck
 * with the proper distribution.
 *
 * Deck composition:
 * - 20% Weather cards
 * - 80% Unit cards (Melee, Ranged, Siege)
 */
class DeckFactory( private val unitFactory: CardFactory, private val weatherFactory: CardFactory) {

  /**
   * Creates a deck with the specified number of cards.
   *
   * @param deckSize the number of cards to generate (typically 25)
   * @param random the random number generator to use
   * @return a new Deck instance filled with cards
   */
  def make(deckSize: Int, random: Random): Deck = {
    val deck = new Deck()

    var i = 0
    while i < deckSize do
      val cardCategory = random.nextInt(10)

      val card =
        if cardCategory < 2 then
          weatherFactory.make(random)
        else
          unitFactory.make(random)

      deck.getDeckCards += card
      i += 1

    deck
  }
}