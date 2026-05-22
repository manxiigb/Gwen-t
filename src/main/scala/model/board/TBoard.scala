package model.board

import model.board.zone.{MeleeZone, RangedZone, SiegeZone, WeatherZone}
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.{TCard, WeatherCard}

/**
 * Defines the interface for a game board capable of handling card placement and zone management.
 *
 * A `TBoard` represents the abstract structure that any concrete board (such as [[PlayBoard]])
 * must implement. It manages different zones where cards can be played, including melee, ranged,
 * siege, and weather zones.
 *
 * ## Responsibilities
 * - Define methods for playing cards in their appropriate zones.
 * - Provide access to each zone on the board.
 * - Serve as a contract for different types of boards (e.g., player boards, AI boards, side boards).
 *
 * Implementations of this trait must handle how cards are added to zones and how their effects
 * are applied during gameplay.
 */
trait TBoard {

  /**
   * Plays a generic card on the board.
   * The card determines its target zone and applies its ability effects.
   *
   * @param c the card to be played.
   */
  def playIn(c: TCard): Any

  /**
   * Plays a melee card in the melee zone.
   *
   * @param mc the melee card to be added.
   */
  def playInMeleeZone(mc: MeleeCard): Any

  /**
   * Plays a siege card in the siege zone.
   *
   * @param sc the siege card to be added.
   */
  def playInSiegeZone(sc: SiegeCard): Any

  /**
   * Plays a ranged card in the ranged zone.
   *
   * @param rc the ranged card to be added.
   */
  def playInRangedZone(rc: RangedCard): Any

  /**
   * Plays a weather card in the weather zone.
   *
   * @param w the weather card to be added.
   */
  def playInWeather(w: WeatherCard): Any

  /** @return the melee zone of the board. */
  def getMeleeZone: MeleeZone

  /** @return the ranged zone of the board. */
  def getRangedZone: RangedZone

  /** @return the siege zone of the board. */
  def getSiegeZone: SiegeZone

  /** @return the weather zone of the board. */
  def getWeatherZone: WeatherZone
}
