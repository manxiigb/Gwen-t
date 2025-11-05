package model.card.unitcards

import model.board.TBoard
import model.card.TCard
import model.card.effects.TCardAbility
import scala.collection.mutable.ArrayBuffer

/**
 * Represents a ranged unit card in the game.
 *
 * Ranged cards are a type of unit card that are placed in the ranged zone
 * of the player's board. They usually have moderate power values and can
 * be affected by weather effects or abilities that target the ranged row.
 *
 * This class extends [[model.card.unitcards.AbstractUnitCard]] and implements
 * behavior specific to ranged cards, including how they are played and how
 * they react to external abilities.
 *
 * @param name The name of the card.
 * @param power The base power value of the card.
 * @param ability The name or description of the card's special ability.
 */
class RangedCard(name: String, power: Int, ability: String)
  extends AbstractUnitCard(name, power, ability) {

  /**
   * Auxiliary constructor that creates a ranged card with a given name and power,
   * but without a specific ability.
   *
   * @param name The name of the card.
   * @param power The base power value.
   */
  def this(name: String, power: Int) = {
    this(name, power, "")
  }

  /**
   * Auxiliary constructor that creates a ranged card with a given name,
   * a default power of 6, and no ability.
   *
   * @param name The name of the card.
   */
  def this(name: String) = {
    this(name, 6, "")
  }

  /**
   * Plays this ranged card on the given board.
   *
   * When played, the card is placed into the ranged zone
   * of the player's side of the board.
   *
   * @param board The current game board where the card is being played.
   */
  override def play(board: TBoard): Unit = {
    board.playInRangedZone(this)
  }

  /**
   * Returns all cards currently in the same zone (ranged zone) as this card.
   *
   * This is used by effects or abilities that interact with other cards
   * within the same row.
   *
   * @param board The current game board.
   * @return An [[ArrayBuffer]] containing all cards in the ranged zone.
   */
  override protected def getMyZoneCards(board: TBoard): ArrayBuffer[TCard] = {
    board.getRangedZone.getCards
  }

  /**
   * Defines how this card reacts when an ability is applied to it.
   *
   * For example, a weather effect such as "Niebla Impenetrable" can reduce
   * the power of ranged cards.
   *
   * @param ability The ability being applied.
   * @param board The current game board context.
   */
  override def acceptAbility(ability: TCardAbility, board: TBoard): Unit = {
    ability.applyToRangedCard(this, board)
  }
}
