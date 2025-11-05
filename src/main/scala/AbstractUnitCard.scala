/**
 * Abstract base class representing a unit card in the game.
 *
 * A unit card has a name, an attack range, and a force (strength).
 * It extends the generic `Card` trait and serves as a base for
 * specific unit card types such as MeleeCard, RangedCard, and SiegeCard.
 *
 * @param name  the name of the unit card (e.g., "Archer", "Mage")
 * @param range the attack range of the unit (e.g., "melee", "ranged")
 * @param force the attack force or strength of the unit
 */
abstract class AbstractUnitCard(
                                 override val name: String,
                                 val range: String,
                                 val force: Int
                               ) extends Card {

  /**
   * Returns a string representation of the card,
   * showing its name, range, and force.
   *
   * Example: Card(Archer, ranged, 5)
   */
  override def toString: String =
    s"Card($name, $range, $force)"

  /**
   * Plays this card on the given board.
   *
   * This triggers the double dispatch pattern:
   * the board will delegate to the appropriate zone
   * based on the actual type of the card.
   *
   * @param board the board on which to play the card
   */
  override def play(board: Board): Unit =
    board.playIn(this)

  /**
   * Checks if this card is equal to another object.
   *
   * Two `AbstractUnitCard`s are considered equal if they are
   * both instances of `AbstractUnitCard` and have the same
   * name, range, and force.
   *
   * @param other the object to compare with
   * @return true if the other object is an equal `AbstractUnitCard`, false otherwise
   */
  override def equals(other: Any): Boolean = {
    if (other.isInstanceOf[AbstractUnitCard]) {
      val otherCard: AbstractUnitCard = other.asInstanceOf[AbstractUnitCard]
      this.name == otherCard.name &&
        this.range == otherCard.range &&
        this.force == otherCard.force
    } else false
  }
}
