/**
 * A concrete implementation of a card that represents a unit in the game.
 *
 * A `UnitCard` has a name, an attack range, and a force (strength).
 * It extends the generic `Card` trait, providing a specific type of card.
 *
 * @param name   the name of the unit card (e.g., "Archer", "Knight")
 * @param range  the range of the unit (e.g., "melee", "ranged")
 * @param force  the attack force or strength value of the unit
 */
class UnitCard(override val name: String,
               val range: String,
               val force: Int
              ) extends AbstractCard {

  /**
   * Returns a string representation of the card,
   * showing its name, range, and force.
   *
   * Example: Card(Archer, ranged, 5)
   */
  override def toString: String =
    s"Card($name, $range, $force)"

  /**
   * Checks if this card is equal to another object.
   *
   * Two `UnitCard`s are considered equal if:
   *  - they are both instances of `UnitCard`
   *  - their `name`, `range`, and `force` values are the same
   *
   * @param other the object to compare against
   * @return true if the other object is an equal `UnitCard`, false otherwise
   */
  override def equals(other: Any): Boolean = {
    if (other.isInstanceOf[UnitCard]) {
      val otherCard: UnitCard = other.asInstanceOf[UnitCard]
      name == otherCard.name && range == otherCard.range && force == otherCard.force
    } else false
  }
}
