/**
 * Trait representing a game board where cards can be played.
 *
 * This trait defines the interface for a board in a card game.
 * It provides methods to play different types of cards in their
 * respective zones using the double dispatch pattern.
 */
trait Board {

  /**
   * Play a generic unit card on the board.
   *
   * This is the entry point for playing any unit card. The method
   * implementation typically uses double dispatch to call the correct
   * zone-specific method (melee, ranged, siege) based on the card type.
   *
   * @param uc the unit card to play (MeleeCard, RangedCard, SiegeCard)
   */
  def playIn(uc: AbstractUnitCard): Any

  /**
   * Play a melee card in the melee zone of the board.
   *
   * @param mc the melee card to place in the melee zone
   */
  def playInMeleeZone(mc: MeleeCard): Any

  /**
   * Play a siege card in the siege zone of the board.
   *
   * @param sc the siege card to place in the siege zone
   */
  def playInSiegeZone(sc: SiegeCard): Any

  /**
   * Play a ranged card in the ranged zone of the board.
   *
   * @param rc the ranged card to place in the ranged zone
   */
  def playInRangedZone(rc: RangedCard): Any

  /**
   * Play a weather card on the board.
   *
   * Weather cards typically affect other cards or zones in the game,
   * and are handled separately from unit cards.
   *
   * @param w the weather card to play
   */
  def playInWeather(w: WeatherCard): Any
}
