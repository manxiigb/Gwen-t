package model.card

import model.board.TBoard
import model.card.effects.TCardAbility
import model.card.effects.AbstractCardAbility

/**
 * Represents an abstract base class for all cards in the game.
 *
 * This class implements the [[model.card.TCard]] trait and provides
 * common attributes and behavior shared by all card types, such as
 * name, ability, and equality logic.
 *
 * Specific card types (e.g., unit cards, weather cards) should extend
 * this class and implement their own behavior for playing and reacting
 * to abilities.
 *
 * @param name The name of the card.
 * @param ability The description or name of the card's special ability.
 */
abstract class abstractCard(val name: String, val ability: String)
  extends AbstractCardAbility with TCard {

  /**
   * Returns the name of the card.
   *
   * @return The card's name as a String.
   */
  def getName: String = name

  /**
   * Returns the name or description of the card's ability.
   *
   * @return The card's ability as a String.
   */
  def getAbility: String = ability

  /**
   * Defines how the card reacts when an ability is applied to it.
   *
   * This method must be implemented by all subclasses to specify how
   * they respond to effects such as weather, boosts, or debuffs.
   *
   * @param ability The ability being applied.
   * @param board   The current game board context.
   */
  def acceptAbility(ability: TCardAbility, board: TBoard): Unit

  /**
   * Restores the card's power to its base value.
   *
   * The default implementation does nothing, but subclasses may override
   * this method to provide specific restoration logic (e.g., unit cards
   * recovering their original power after weather effects are cleared).
   */
  override def restorePower(): Unit = {}

  /**
   * Compares this card with another object for equality.
   *
   * Two cards are considered equal if they share the same name,
   * regardless of other attributes.
   *
   * @param other The object to compare with this card.
   * @return `true` if the other object is a [[TCard]] with the same name, otherwise `false`.
   */
  override def equals(other: Any): Boolean = {
    if (other.isInstanceOf[TCard]) {
      val otherCard: TCard = other.asInstanceOf[TCard]
      name == otherCard.getName
    } else false
  }
}
