/**
 * A trait that represents a generic card in the game.
 *
 * This is a base type that can be extended by different kinds of cards
 * (e.g., attack cards, defense cards, magic cards, etc.).
 *
 * @constructor Creates a card with a given name.
 */
trait Card {
  /**
   * The name of the card (e.g., "Dragon", "Shield", "Fireball"). 
   * This must be defined by any class or object that extends `Card`.
   */
  val name: String
}
