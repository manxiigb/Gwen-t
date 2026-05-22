package model.player

import model.board.PlayBoard
import model.card.TCard
import model.hand.Hand
import model.deck.Deck

/**
 * Defines the interface for a player in the game.
 *
 * A `TPlayer` represents any entity capable of participating in the game — 
 * whether human or AI. It defines the essential attributes and actions that 
 * every player must implement, such as managing their hand, deck, gems, and board.
 *
 * ## Responsibilities
 * - Manage the player’s resources (deck, hand, gems).
 * - Interact with their side of the board to play cards.
 * - Execute player actions such as playing and stealing cards.
 *
 * Concrete implementations (e.g., `Player`, `AIPlayer`) should define
 * the specific logic for these behaviors.
 *
 * ## Example
 * {{{
 * val player = new HumanPlayer("Geralt")
 * println(player.getName)     // "Geralt"
 * println(player.getGems)     // initial gem count
 * player.play(card)
 * }}}
 */
trait TPlayer {

  /** @return the player’s name. */
  def getName: String

  /** @return the number of gems (or similar resource points) the player currently has. */
  def getGems: Int

  /** @return the player’s deck of cards. */
  def getDeck: Deck

  /** @return the player’s current hand of cards. */
  def getHand: Hand

  /** @return the player’s side of the board where cards are played. */
  def getSide: PlayBoard

  /**
   * Plays a card from the player's hand onto their board.
   *
   * @param card the card to be played.
   */
  def play(card: TCard): Unit

  /**
   * Performs a steal action.
   *
   * The specific effect (e.g., drawing from the opponent, taking a card, etc.)
   * depends on the game’s rules and the concrete implementation.
   */
  def steal(): Unit

  /**
   * Updates the player's gem count.
   *
   * @param newGems the new number of gems to assign to the player.
   */
  def setGems(newGems: Int): Unit
}
