/**
 * Represents a melee unit card in the game.
 *
 * A `MeleeCard` is a type of `AbstractUnitCard` with the range
 * automatically set to "Melee". It can be played on the board,
 * and when played, it will be placed in the melee zone.
 *
 * @param name  the name of the melee unit (e.g., "Swordsman")
 * @param force the attack force or strength of the melee unit
 */
class MeleeCard(name: String,
                force: Int
               ) extends AbstractUnitCard(name, "Melee", force) {

  /**
   * Plays this melee card on the given board.
   *
   * This method implements the second part of the double dispatch
   * pattern: it calls `playInMeleeZone` on the board to place
   * this card in the melee zone.
   *
   * @param board the board where the card will be played
   */
  override def play(board: Board): Unit = {
    board.playInMeleeZone(this)
  }
}
