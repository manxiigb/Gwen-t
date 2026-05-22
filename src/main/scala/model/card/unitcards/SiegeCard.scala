package model.card.unitcards

import model.board.TBoard
import model.card.effects.TCardAbility
import model.card.TCard
import scala.collection.mutable.ArrayBuffer

/**
 * Represents a siege unit card in the game.
 *
 * Siege cards are a type of unit card placed in the siege zone of the board.
 * They typically have a power value and may include special abilities that
 * interact with other cards or zones on the board.
 *
 * This class extends [[model.card.unitcards.AbstractUnitCard]] and defines
 * the behavior specific to siege units.
 *
 * @param name The name of the card.
 * @param power The base power value of the card.
 * @param ability The name or description of the card’s special ability.
 */
class SiegeCard(name: String, power: Int, ability: String)
  extends AbstractUnitCard(name, power, ability) {

  /**
   * Auxiliary constructor that creates a siege card with a given name and power,
   * but without a specific ability.
   *
   * @param name The name of the card.
   * @param power The base power value.
   */
  def this(name: String, power: Int) = {
    this(name, power, "")
  }

  /**
   * Auxiliary constructor that creates a siege card with a given name,
   * a default power of 3, and no ability.
   *
   * @param name The name of the card.
   */
  def this(name: String) = {
    this(name, 3, "")
  }

  /**
   * Plays this siege card on the given board.
   *
   * When played, the card is placed into the siege zone of the player's board.
   *
   * @param board The current game board where the card is being played.
   */
  override def play(board: TBoard): Unit = {
    board.playInSiegeZone(this)
  }

  /**
   * Returns all cards currently in the same zone (siege zone) as this card.
   *
   * This is used by effects or abilities that interact with other cards
   * in the same zone.
   *
   * @param board The current game board.
   * @return An [[ArrayBuffer]] containing all the cards in the siege zone.
   */
  override protected def getMyZoneCards(board: TBoard): ArrayBuffer[TCard] = {
    board.getSiegeZone.getCards
  }

  /**
   * Defines how this card reacts when an ability is applied to it.
   *
   * For example, certain weather effects like "Lluvia Torrencial"
   * can reduce the power of siege cards.
   *
   * @param ability The ability being applied.
   * @param board The current game board context.
   */
  override def acceptAbility(ability: TCardAbility, board: TBoard): Unit = {
    ability.applyToSiegeCard(this, board)
  }
}
