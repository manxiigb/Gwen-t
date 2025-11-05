package model.card.unitcards

import model.board.TBoard
import model.card.{abstractCard, TCard}
import model.card.effects.{RefuerzoMoral, VinculoEstrecho, TCardAbility}
import scala.collection.mutable.ArrayBuffer

/**
 * Represents an abstract unit card within the game.
 *
 * Unit cards are cards that have a power value and may possess
 * special abilities such as "Morale Boost" or "Tight Bond".
 * This class provides the shared logic for all concrete unit card types
 * (e.g., melee, ranged, or siege cards).
 *
 * @param name name of the card.
 * @param power initial power of the card.
 * @param ability special ability of the card (default is an empty string if none).
 */
abstract class AbstractUnitCard(name: String, private var power: Int, ability: String)
  extends abstractCard(name, ability) {

  /** The original base power of the card, used to restore its initial state. */
  private val originalPower: Int = power

  /**
   * Returns the card's current power value.
   *
   * @return the current power value.
   */
  def getPower: Int = power

  /**
   * Auxiliary constructor that creates a card with no ability.
   *
   * @param name name of the card.
   * @param power initial power.
   */
  def this(name: String, power: Int) = {
    this(name, power, "")
  }

  /**
   * Sets a new power value for the card.
   *
   * @param newPower new power value to assign.
   */
  def setPower(newPower: Int): Unit = {
    power = newPower
  }

  /**
   * Returns the original (base) power of the card.
   *
   * @return the original unmodified power value.
   */
  def getOriginalPower: Int = originalPower

  /**
   * Restores the card's power to its original value.
   *
   * This method is typically used when temporary effects
   * (such as weather or ability modifiers) are removed.
   */
  override def restorePower(): Unit = {
    power = originalPower
  }

  /**
   * Returns the cards located in the same zone as this one.
   *
   * Each concrete subclass (e.g., `MeleeCard`, `RangedCard`, `SiegeCard`)
   * implements this method to access its specific zone on the board.
   *
   * @param board the game board.
   * @return a mutable collection containing the cards in the same zone.
   */
  protected def getMyZoneCards(board: TBoard): ArrayBuffer[TCard]

  /**
   * Executes the effect of the card's special ability, if it has one.
   *
   * If the card has the ability `"Refuerzo Moral"` (Morale Boost)
   * or `"Vínculo Estrecho"` (Tight Bond), it triggers the corresponding effect.
   *
   * @param board the game board where the card is played.
   */
  override def abilityEffect(board: TBoard): Unit = {
    if (ability == "Refuerzo Moral") {
      refuerzoMoral(board)
    } else if (ability == "Vínculo Estrecho") {
      vinculoEstrecho(board)
    }
  }

  /**
   * Applies the "Morale Boost" ability to other cards in the same zone.
   *
   * Each card (except this one) receives the effect defined by `RefuerzoMoral`.
   *
   * @param board the game board.
   */
  override def refuerzoMoral(board: TBoard): Unit = {
    val refuerzoAbility = new RefuerzoMoral()
    val zoneCards = getMyZoneCards(board)
    zoneCards.foreach { card =>
      if (card != this) {
        card.acceptAbility(refuerzoAbility, board)
      }
    }
  }

  /**
   * Applies the "Tight Bond" ability to all cards in the same zone
   * that share the same name.
   *
   * @param board the game board.
   */
  override def vinculoEstrecho(board: TBoard): Unit = {
    val vinculoAbility = new VinculoEstrecho(this.getName)
    val zoneCards = getMyZoneCards(board)
    zoneCards.foreach { card =>
      card.acceptAbility(vinculoAbility, board)
    }
  }

  /**
   * Returns a readable string representation of the card.
   *
   * @return a string formatted as `"Name (Power: X)"`.
   */
  override def toString: String = s"$name (Power: $power)"
}
