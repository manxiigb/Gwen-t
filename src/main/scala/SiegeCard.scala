/**
 * Represents a siege unit card in the game.
 *
 * A `SiegeCard` is a type of `AbstractUnitCard` with the range
 * automatically set to "Siege". It can be played on the board,
 * and when played, it will be placed in the siege zone.
 *
 * @param name  the name of the siege unit (e.g., "Catapult")
 * @param force the attack force or strength of the siege unit
 */
class SiegeCard(name: String,
                force: Int
               ) extends AbstractUnitCard(name, "Siege", force) {

  /**
   * Plays this siege card on the given board.
   *
   * This method implements the second part of the double dispatch
   * pattern: it calls `playInSiegeZone` on the board to place
   * this card in the siege zone.
   *
   * @param board the board where the card will be played
   */
  override def play(board: Board): Unit = {
    board.playInSiegeZone(this)
  }
}
