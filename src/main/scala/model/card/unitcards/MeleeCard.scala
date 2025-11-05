package model.card.unitcards

import model.board.TBoard
import model.card.TCard
import model.card.effects.TCardAbility
import scala.collection.mutable.ArrayBuffer

/**
 * Represents a melee unit card in the game.
 *
 * Melee cards are a type of unit card that are placed in the melee zone
 * of the player's board. They usually have the highest base power values
 * and can be affected by abilities or weather effects that target the melee row.
 *
 * This class extends [[model.card.unitcards.AbstractUnitCard]] and implements
 * the specific logic for how melee cards are played and how they react to
 * external abilities.
 *
 * @param name The name of the card.
 * @param power The base power value of the card.
 * @param ability The name or description of the card's special ability.
 */
class MeleeCard(name: String, power: Int, ability: String)
  extends AbstractUnitCard(name, power, ability) {

  /**
   * Auxiliary constructor that creates a melee card with a given name and power,
   * but without a specific ability.
   *
   * @param name The name of the card.
   * @param power The base power value.
   */
  def this(name: String, power: Int) = {
    this(name, power, "")
  }

  /**
   * Auxiliary constructor that creates a melee card with a given name,
   * a default power of 10, and no ability.
   *
   * @param name The name of the card.
   */
  def this(name: String) = {
    this(name, 10, "")
  }

  /**
   * Plays this melee card on the given board.
   *
   * When played, the card is placed into the melee zone
   * of the player's side of the board.
   *
   * @param board The current game board where the card is being played.
   */
  override def play(board: TBoard): Unit = {
    board.playInMeleeZone(this)
  }

  /**
   * Returns all cards currently in the same zone (melee zone) as this card.
   *
   * This method is used by abilities or effects that interact with other cards
   * in the same row.
   *
   * @param board The current game board.
   * @return An [[ArrayBuffer]] containing all cards in the melee zone.
   */
  override protected def getMyZoneCards(board: TBoard): ArrayBuffer[TCard] = {
    board.getMeleeZone.getCards
  }

  /**
   * Defines how this card reacts when an ability is applied to it.
   *
   * For example, a weather effect such as "Escarcha Mordiente" can reduce
   * the power of melee cards.
   *
   * @param ability The ability being applied.
   * @param board The current game board context.
   */
  override def acceptAbility(ability: TCardAbility, board: TBoard): Unit = {
    ability.applyToMeleeCard(this, board)
  }
}
