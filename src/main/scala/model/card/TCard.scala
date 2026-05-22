package model.card

import model.board.TBoard
import model.card.effects.TCardAbility

/**
 * Trait that defines the general behavior and structure of all cards in the game.
 *
 * All card types (unit cards, weather cards, special cards, etc.) must implement this
 * interface to define how they interact with the board, abilities, and power restoration.
 *
 * This trait establishes the essential operations that any card should be able to perform.
 */
trait TCard {

  /**
   * Returns the name of the card.
   *
   * @return The card's name as a String.
   */
  def getName: String

  /**
   * Plays the card on the given board.
   *
   * Each card type determines where it is placed and how it affects the game state
   * when played.
   *
   * @param board The current game board where the card is played.
   */
  def play(board: TBoard): Unit

  /**
   * Executes the card's ability or effect.
   *
   * For example:
   *  - A weather card may apply a weather effect to a row.
   *  - A unit card may activate a special ability.
   *
   * @param board The current game board where the effect takes place.
   */
  def abilityEffect(board: TBoard): Unit

  /**
   * Accepts an external ability being applied to this card.
   *
   * This method is used to determine how the card reacts when another card's
   * ability targets it (e.g., a weather card reducing the power of a unit card).
   *
   * @param ability The ability being applied.
   * @param board   The game board context.
   */
  def acceptAbility(ability: TCardAbility, board: TBoard): Unit

  /**
   * Restores the card’s power to its original or base value.
   *
   * Typically used when weather effects or debuffs are cleared from the board.
   */
  def restorePower(): Unit
}
