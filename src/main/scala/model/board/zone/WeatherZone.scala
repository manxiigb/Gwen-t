package model.board.zone

import model.card.WeatherCard
import model.card.TCard

/**
 * Represents the weather zone of the game board.
 *
 * This zone is designed to hold weather cards, such as "Biting Frost",
 * "Impenetrable Fog", "Torrential Rain", and "Clear Weather".
 *
 * Only one weather card can exist in the zone at a time — if a player
 * tries to add another while one is already present, the action is ignored
 * and a message is displayed.
 *
 * This rule reflects the game mechanic that only one weather effect
 * can be active on the battlefield at any given time.
 */
class WeatherZone extends BoardZone {

  /**
   * Adds a weather card to the zone if it is empty.
   *
   * If a weather card is already present, no new card is added and
   * a warning message is printed instead.
   *
   * @param card the weather card to be placed in the weather zone.
   */
  override def addCard(card: TCard): Unit = {
    if (isEmpty) {
      cards += card
    } else {
      println("There is already a weather card!")
    }
  }
}
