package model.card.unitcards

import model.card.TCard

/**
 * Trait that defines the behavior of all unit-type cards in the game.
 *
 * A unit card is a card that has a specific power value and can be affected
 * by abilities that modify this power, such as weather effects or buffs.
 *
 * This trait extends [[model.card.TCard]] and adds methods for managing
 * the card’s power level.
 */
trait TUnitCard extends TCard {

  /**
   * Returns the current power of the unit card.
   *
   * @return The card’s current power as an integer.
   */
  def getPower: Int

  /**
   * Compares this card with another object for equality.
   *
   * Implementations typically define equality based on the card’s name
   * or other identifying attributes.
   *
   * @param o The object to compare with this card.
   * @return `true` if the cards are considered equal, otherwise `false`.
   */
  def equals(o: Any): Boolean

  /**
   * Sets the card’s power to a new specific value.
   *
   * @param newPower The new power value to assign to the card.
   */
  def setPower(newPower: Int): Unit

  /**
   * Increases the card’s power by the specified amount.
   *
   * Useful for effects or abilities that strengthen unit cards.
   *
   * @param amount The amount to add to the current power.
   */
  def increasePower(amount: Int): Unit

  /**
   * Decreases the card’s power by the specified amount.
   *
   * Used for debuffs or effects like weather conditions that weaken unit cards.
   *
   * @param amount The amount to subtract from the current power.
   */
  def decreasePower(amount: Int): Unit
}
