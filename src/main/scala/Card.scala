/**
 * Represents a generic card in the game.
 *
 * This trait serves as a base type for all cards in the game.
 * It can be extended by different kinds of cards, such as
 * unit cards (`MeleeCard`, `RangedCard`, `SiegeCard`) or
 * weather cards (`WeatherCard`).
 *
 * Each card has a name and can be played on a board using
 * the `play` method, which is part of the double dispatch mechanism.
 */
trait Card {

  /**
   * The name of the card.
   *
   * Examples: "Archer", "Swordsman", "Rain"
   */
  val name: String

  /**
   * Plays this card on the given board.
   *
   * Implementations of this method should handle placing the
   * card in the correct zone on the board, typically using
   * the double dispatch pattern.
   *
   * @param board the board on which the card will be played
   */
  def play(board: Board): Unit
}
