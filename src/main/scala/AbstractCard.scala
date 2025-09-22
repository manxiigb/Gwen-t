/**
 * An abstract base class for all specific card types in the game.
 *
 * This class extends [[Card]] and enforces that every concrete card
 * defines a `name`, which represents the unique identifier or display
 * name of the card (e.g., `"Dragon"`, `"Shield"`, `"Fireball"`).
 *
 * Extend this class when creating custom cards that share common
 * behavior or structure but differ in their specific identity and
 * possibly abilities.
 *
 * Example:
 * {{{
 *   case class DragonCard() extends AbstractCard {
 *     val name: String = "Dragon"
 *     // additional dragon-specific behavior
 *   }
 * }}}
 *
 * @constructor This class cannot be instantiated directly since it is
 *              abstract; instead, extend it to define concrete cards.
 *
 * @define name The display name of the card.
 */
abstract class AbstractCard extends Card {
  /**
   * The name of the card.
   *
   * This must be explicitly provided by any subclass of `AbstractCard`.
   * Commonly used to display the card in the UI, logging, or when
   * performing card-specific logic.
   */
  val name: String
}
