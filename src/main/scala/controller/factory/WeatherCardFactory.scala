package controller.factory

import model.card._
import scala.util.Random

/**
 * Factory for creating weather cards.
 *
 * Weather cards affect combat zones and have one of four abilities:
 * - Biting Frost (Escarcha Mordiente)
 * - Impenetrable Fog (Niebla Impenetrable)
 * - Torrential Rain (Lluvia Torrencial)
 * - Clear Skies (Clima Despejado)
 */
class WeatherCardFactory extends CardFactory {

  private val weatherAbilities = Array(
    "Escarcha Mordiente",
    "Niebla Impenetrable",
    "Lluvia Torrencial",
    "Clima Despejado"
  )

  /**
   * Creates a random weather card.
   */
  override def make(random: Random): TCard = {
    val ability = weatherAbilities(random.nextInt(weatherAbilities.length))
    ability match {
      case "Escarcha Mordiente" => new WeatherCard("Biting Frost", ability)
      case "Niebla Impenetrable" => new WeatherCard("Impenetrable Fog", ability)
      case "Lluvia Torrencial" => new WeatherCard("Torrential Rain", ability)
      case "Clima Despejado" => new WeatherCard("Clear Skies", ability)
    }
  }
}