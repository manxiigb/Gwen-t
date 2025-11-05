package model.player

import model.board.PlayBoard
import model.card.TCard
import model.deck.Deck
import model.hand.Hand

/**
 * Represents a concrete player in the game.
 *
 * A `Player` has a name, a side of the board, a deck of cards, a hand, and a certain
 * number of gems (a resource or point counter). This class implements all required
 * behavior defined in [[TPlayer]].
 *
 * ## Responsibilities
 * - Manage and interact with the player's deck, hand, and board.
 * - Handle the process of playing and stealing cards.
 * - Track and modify the player's gem count.
 *
 * ## Construction
 * Players can be created in two ways:
 * - By providing a name and an explicit [[PlayBoard]].
 * - By providing only a name, in which case a new `PlayBoard` is automatically created.
 *
 * ## Example
 * {{{
 * val player = new Player("Geralt")
 * player.play(someCard)
 * player.steal()
 * println(player.getGems)  // 100
 * }}}
 *
 * @param name the name of the player.
 * @param side the side of the board associated with this player.
 */
class Player(private val name: String, private val side: PlayBoard) extends TPlayer {

  /** The player's current number of gems. Starts at 100. */
  private var gems: Int = 100

  /** The player's deck of cards. */
  private var deck: Deck = new Deck()

  /** The player's current hand of cards. */
  private var hand: Hand = new Hand()

  /**
   * Alternate constructor that creates a player with a new empty [[PlayBoard]].
   *
   * @param name the name of the player.
   */
  def this(name: String) = {
    this(name, new PlayBoard())
  }

  /** @return the player’s name. */
  override def getName: String = name

  /** @return the player’s current number of gems. */
  override def getGems: Int = gems

  /** @return the player’s deck. */
  override def getDeck: Deck = deck

  /** @return the player’s hand. */
  override def getHand: Hand = hand

  /** @return the player’s side of the board. */
  override def getSide: PlayBoard = side

  /**
   * Plays a card from the player’s hand onto their side of the board.
   *
   * Delegates the play action to the [[Hand]] object, which removes the card
   * from the hand and plays it in the correct zone of the player’s [[PlayBoard]].
   *
   * @param c the card to be played.
   */
  override def play(c: TCard): Unit = {
    hand.playCard(c, side)
  }

  /**
   * Steals (draws) one card from the player's deck and adds it to their hand.
   *
   * This simulates the player drawing or acquiring a new card.
   */
  override def steal(): Unit = {
    val card = deck.stealCard()
    hand.placeCard(card)
  }

  /**
   * Updates the player's gem count, ensuring it does not fall below zero.
   *
   * @param newGems the new number of gems to assign.
   */
  override def setGems(newGems: Int): Unit = {
    this.gems = math.max(0, newGems)
  }
}
