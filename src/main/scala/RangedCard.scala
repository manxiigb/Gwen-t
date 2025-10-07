/**
 * Represents a ranged unit card in the game.
 *
 * A `RangedCard` is a type of `AbstractUnitCard` with the range
 * automatically set to "Ranged". It can be played on the board,
 * and when played, it will be placed in the ranged zone.
 *
 * @param name  the name of the ranged unit (e.g., "Archer")
 * @param force the attack force or strength of the ranged unit
 */
class RangedCard(name: String,
                 force: Int
                ) extends AbstractUnitCard(name, "Ranged", force) {

  /**
   * Plays this ranged card on the given board.
   *
   * This method implements the second part of the double dispatch
   * pattern: it calls `playInRangedZone` on the board to place
   * this card in the ranged zone.
   *
   * @param board the board where the card will be played
   */
  override def play(board: Board): Unit = {
    board.playInRangedZone(this)
  }
}
