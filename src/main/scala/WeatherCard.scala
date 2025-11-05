/**
 * A concrete implementation of a card that represents weather effects in the game.
 *
 * A `WeatherCard` has a name and a power, which can describe the type of weather 
 * and its effect on the game (e.g., "Rain" that weakens ranged units).
 *
 * It extends the generic `Card` trait, specializing it for weather-type cards.
 *
 * @param name   the name of the weather card (e.g., "Rain", "Frost", "Storm")
 * @param power  the power or effect description of the weather (e.g.,"reduce ranged attack")
 */
class WeatherCard(override val name: String,
                  val power: String
                 ) extends Card{

  override def play(board: Board): Unit = {
    board.playInWeather(this)
  }
  /**
   * Returns a string representation of the weather card,
   * showing its name and power/effect.
   *
   * Example: Card(Rain, reduce ranged attack)
   */
  override def toString: String =
    s"Card($name, $power)"

  /**
   * Checks if this card is equal to another object.
   *
   * Two `WeatherCard`s are considered equal if:
   *  - they are both instances of `WeatherCard`
   *  - their `name` and `power` values are the same
   *
   * @param other the object to compare against
   * @return true if the other object is an equal `WeatherCard`, false otherwise
   */
  override def equals(other: Any): Boolean = {
    if (other.isInstanceOf[WeatherCard]) {
      val otherCard: WeatherCard = other.asInstanceOf[WeatherCard]
      name == otherCard.name && power == otherCard.power
    } else false
  }
}
