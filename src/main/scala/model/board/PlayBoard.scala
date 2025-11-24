package model.board

import model.board.zone.{MeleeZone, RangedZone, SiegeZone, WeatherZone}
import model.card.effects.TCardAbility
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.{TCard, WeatherCard}

import scala.collection.mutable.ArrayBuffer

/**
 * Represents a player's play board in the game.
 *
 * A `PlayBoard` is composed of multiple zones where different types of cards
 * can be placed during gameplay. It serves as the main area where a player's
 * combat and weather cards interact.
 *
 * ## Zones
 * - **Melee Zone:** Holds melee unit cards.
 * - **Ranged Zone:** Holds ranged unit cards.
 * - **Siege Zone:** Holds siege unit cards.
 * - **Weather Zone:** Holds weather cards that affect combat zones.
 *
 * ## Responsibilities
 * - Manages the addition of cards to the correct zone.
 * - Handles playing a card and triggering its ability effects.
 * - Provides access to each zone and all combat cards combined.
 *
 * ## Example
 * {{{
 * val board = new PlayBoard()
 * val meleeCard = new MeleeCard("Infantry", 5)
 * board.playIn(meleeCard)
 * println(board.getMeleeZone.getCards.size)  // 1
 * }}}
 */
class PlayBoard extends TBoard {

  /** The zone containing melee unit cards. */
  protected val meleeZone: MeleeZone = new MeleeZone()

  /** The zone containing ranged unit cards. */
  private val rangedZone: RangedZone = new RangedZone()

  /** The zone containing siege unit cards. */
  private val siegeZone: SiegeZone = new SiegeZone()

  /** The zone containing weather cards that affect all players. */
  private val weatherZone: WeatherZone = new WeatherZone()

  /** @return the melee zone of the board. */
  override def getMeleeZone: MeleeZone = meleeZone

  /** @return the ranged zone of the board. */
  override def getRangedZone: RangedZone = rangedZone

  /** @return the siege zone of the board. */
  override def getSiegeZone: SiegeZone = siegeZone

  /** @return the weather zone of the board. */
  override def getWeatherZone: WeatherZone = weatherZone

  /**
   * Plays a card onto the board and applies its ability effect.
   *
   * @param c the card to be played.
   */
  override def playIn(c: TCard): Unit = {
    c.play(this)
    c.abilityEffect(this)
  }

  /**
   * Adds a melee card to the melee zone.
   * @param mc the melee card to add.
   */
  override def playInMeleeZone(mc: MeleeCard): Unit = meleeZone.addCard(mc)

  /**
   * Adds a ranged card to the ranged zone.
   * @param rc the ranged card to add.
   */
  override def playInRangedZone(rc: RangedCard): Unit = rangedZone.addCard(rc)

  /**
   * Adds a siege card to the siege zone.
   * @param sc the siege card to add.
   */
  override def playInSiegeZone(sc: SiegeCard): Unit = siegeZone.addCard(sc)

  /**
   * Adds a weather card to the weather zone.
   * @param w the weather card to add.
   */
  override def playInWeather(w: WeatherCard): Unit = weatherZone.addCard(w)

  /**
   * Retrieves all combat cards (melee, ranged, and siege) on the board.
   *
   * @return an `ArrayBuffer` containing all combat cards.
   */
  def getAllCombatCards: ArrayBuffer[TCard] = {
    val allCards: ArrayBuffer[TCard] = ArrayBuffer()
    allCards.appendAll(siegeZone.getCards)
    allCards.appendAll(meleeZone.getCards)
    allCards.appendAll(rangedZone.getCards)
    allCards
  }
}

