package controller.factory

import model.deck.Deck
import scala.util.Random

/**
 * Utility object for constructing decks using a DeckFactory.
 *
 * Creates a deck of the given size using the provided factory
 * and random generator.
 */
object DeckBuilder:

  /**
   * Builds a deck using the supplied factory.
   *
   * @param factory deck factory responsible for creating cards
   * @param deckSize size of the deck to generate
   * @param random random generator used for card selection
   * @return a fully constructed Deck
   */
  def build(factory: DeckFactory, deckSize: Int, random: Random): Deck =
    val deck = factory.make(deckSize, random)
    deck
