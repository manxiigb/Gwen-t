import scala.collection.mutable.ArrayBuffer

/**
 * Concrete implementation of the Board trait for the card game.
 *
 * The PlayBoard class represents a game board with multiple zones
 * for different types of cards:
 *  - Melee Zone
 *  - Ranged Zone
 *  - Siege Zone
 *  - Weather Zone
 *
 * This class implements all the abstract methods of the Board trait
 * and uses ArrayBuffers to store the cards in each zone.
 *
 * Cards are played using the double dispatch pattern:
 * 1. The board receives a generic AbstractUnitCard via `playIn`.
 * 2. The card itself calls the correct zone-specific method on the board.
 */
class PlayBoard extends Board {

  /** Zone for melee cards */
  val meleeZone: ArrayBuffer[MeleeCard] = ArrayBuffer()

  /** Zone for ranged cards */
  val rangedZone: ArrayBuffer[RangedCard] = ArrayBuffer()

  /** Zone for siege cards */
  val siegeZone: ArrayBuffer[SiegeCard] = ArrayBuffer()

  /** Zone for weather cards */
  val weatherZone: ArrayBuffer[WeatherCard] = ArrayBuffer()

  /**
   * Play a generic unit card on the board.
   *
   * This method triggers the double dispatch: the card itself
   * determines which specific zone method should be called.
   *
   * @param uc the unit card to play
   */
  override def playIn(c: Card): Unit = {
    c.play(this)
  }

  /**
   * Play a melee card in the melee zone.
   *
   * @param mc the melee card to place in the melee zone
   */
  override def playInMeleeZone(mc: MeleeCard): Unit = meleeZone += mc

  /**
   * Play a ranged card in the ranged zone.
   *
   * @param rc the ranged card to place in the ranged zone
   */
  override def playInRangedZone(rc: RangedCard): Unit = rangedZone += rc

  /**
   * Play a siege card in the siege zone.
   *
   * @param sc the siege card to place in the siege zone
   */
  override def playInSiegeZone(sc: SiegeCard): Unit = siegeZone += sc

  /**
   * Plays a weather card in the weather zone.
   *
   * If the weather zone is currently empty, the given card is placed in it.
   * Otherwise, the action is rejected and a message is displayed indicating
   * that a weather card is already in play.
   *
   * @param w the weather card to be placed in the weather zone
   */
  override def playInWeather(w: WeatherCard): Unit =
    if weatherZone.isEmpty then
      weatherZone += w
    else
      println("There is already a weather card!")
}
