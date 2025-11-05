package model.board.zone

import model.card.TCard
import scala.collection.mutable.ArrayBuffer

/**
 * Represents an abstract zone on the game board where cards can be placed.
 *
 * A `BoardZone` serves as the base class for all specific zones
 * (e.g., [[MeleeZone]], [[RangedZone]], [[SiegeZone]], [[WeatherZone]]).
 * It provides common functionality for managing collections of cards
 * within a specific zone.
 *
 * ## Responsibilities
 * - Store and manage cards placed in this zone.
 * - Provide access to the list of cards currently in the zone.
 * - Allow subclasses to define additional behavior related to their zone type.
 *
 * ## Example
 * {{{
 * val zone = new MeleeZone()
 * zone.addCard(new MeleeCard("Infantry", 5))
 * println(zone.getLength)  // 1
 * }}}
 */
abstract class BoardZone {

  /** Internal collection of cards currently in this zone. */
  protected val cards: ArrayBuffer[TCard] = ArrayBuffer()

  /**
   * Adds a card to this zone.
   *
   * @param card the card to be added to the zone.
   */
  def addCard(card: TCard): Unit = {
    cards += card
  }

  /**
   * Retrieves all cards currently in this zone.
   *
   * @return an `ArrayBuffer` containing the cards in this zone.
   */
  def getCards: ArrayBuffer[TCard] = cards

  /**
   * Returns the number of cards currently in this zone.
   *
   * @return the total count of cards.
   */
  def getLength: Int = cards.length

  /**
   * Checks whether this zone is empty.
   *
   * @return `true` if no cards are present; `false` otherwise.
   */
  def isEmpty: Boolean = cards.isEmpty
}
