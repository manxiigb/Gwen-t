package controller

import controller.observer.BaseSubject
import model.board.side.*
import model.card.TCard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.WeatherCard
import model.exceptions.InvalidTransitionException
import model.player.Player
import controller.state._
import scala.util.Random
import controller.factory._

/**
 * Main observer responsible for managing the game flow, player turns,
 * card interactions, and the global game state.
 *
 * The `GameController` serves as the central coordinator of the game logic.
 * It maintains the current [[GameState]], the two players, their decks,
 * and controls turn transitions, card drawing, combat strength evaluation,
 * and state-machine operations (play, pass, end, start).
 *
 * ## Responsibilities
 * - Maintain and update the current state of the game.
 * - Manage player and computer turns using the state machine.
 * - Initialize decks with a mix of unit and weather cards.
 * - Provide utility methods such as random card selection,
 *   strength calculation, and hand evaluation.
 * - Handle invalid state transitions gracefully by catching
 *   [[InvalidTransitionException]].
 *
 * ## Console integration
 * - `GameController` is also a Subject[String] (via BaseSubject[String]).
 * - Call `run()` to enter a console-read loop: each input line is `notifyObservers`.
 */
class GameController extends BaseSubject[GameState] {

  /** Current game state (Start, PlayerTurn, ComputerTurn, EndRound, etc.). */
  var state: GameState = new Start

  /** The human-controlled player. */
  var player = new Player("Juan", new Top())

  /** The computer-controlled opponent. */
  var computer = new Player("Computer", new Bottom())

  /** Indicates whether the game is currently on its first turn. */
  var isFirstTurn: Boolean = true

  /** Tracks whether the human player has passed this round. */
  var playerPass: Boolean = false

  /** Tracks whether the computer has passed this round. */
  var computerPass: Boolean = false

  // Initialize decks when controller is created
  initializeDecks()

  /**
   * Assigns a new game state.
   *
   * @param state the new state of the game.
   */
  def setState(state: GameState): Unit = {
    this.state = state
    notifyObservers(state)
  }

  /**
   * Returns the currently active game state.
   */
  def getState: GameState = state

  /**
   * Executes the `play` action on the current game state.
   *
   * Invalid transitions are caught and printed instead of terminating.
   */
  def play(): Unit = {
    try state.play(this)
    catch
      case e: InvalidTransitionException =>
        println(e.getMessage)
  }

  /**
   * Executes the `start` action on the current game state.
   */
  def start(): Unit = {
    try state.start(this)
    catch
      case e: InvalidTransitionException =>
        println(e.getMessage)
  }

  /**
   * Executes the `end` action on the current game state.
   */
  def end(): Unit = {
    try state.end(this)
    catch
      case e: InvalidTransitionException =>
        println(e.getMessage)
  }

  /**
   * Executes the `pass` action on the current game state.
   */
  def pass(): Unit = {
    try state.pass(this)
    catch
      case e: InvalidTransitionException =>
        println(e.getMessage)
  }

  /**
   * Computes the total power value of all unit cards in the player's hand.
   *
   * Weather cards and other non-unit cards do not contribute to strength.
   *
   * @param p the player whose hand strength will be calculated.
   * @return sum of the power of all unit cards in hand.
   */
  def handStrength(p: Player): Int = {
    var sum = 0
    for (card <- p.getHand.getHandCards) {
      card match {
        case unitCard: model.card.unitcards.AbstractUnitCard =>
          sum += unitCard.getPower
        case _ => // ignore non-unit cards
      }
    }
    sum
  }

  /**
   * Computes the total combat strength of the cards currently placed
   * on the player's combat rows.
   *
   * @param p the player whose board strength is evaluated.
   * @return total power of unit cards on the board.
   */
  def combatStrength(p: Player): Int = {
    var sum = 0
    for (card <- p.getSide.getAllCombatCards) {
      card match {
        case unitCard: model.card.unitcards.AbstractUnitCard =>
          sum += unitCard.getPower
        case _ =>
      }
    }
    sum
  }

  /**
   * Returns the first weather card in the player's hand, if any.
   *
   * @param p the player whose hand is searched.
   * @return `Some(WeatherCard)` if found, `None` otherwise.
   */
  def getWeatherCard(p: Player): Option[WeatherCard] = {
    p.getHand.getHandCards.collectFirst {
      case w: WeatherCard => w
    }
  }

  /**
   * Checks if weather effects are currently active for a player.
   *
   * Weather effects in Gwent can affect combat calculations by modifying
   * the strength of cards on the board. This method determines whether
   * any weather cards are present in the player's weather zone.
   *
   * @param p the player whose weather zone will be checked
   * @return true if the player's weather zone contains at least one card,
   *         false if the weather zone is empty
  */
  def weatherActive(p: Player): Boolean =
    p.getSide.getWeatherZone.getCards.nonEmpty

  /**
   * Returns a random card from the player's hand, if any exist.
   *
   * @param p the player whose hand is sampled.
   * @return `Some(card)` if a card exists, `None` if the hand is empty.
   */
  def randomCard(p: Player): Option[TCard] = {
    val hand = p.getHand.getHandCards
    if hand.isEmpty then None
    else Some(hand(Random.nextInt(hand.length)))
  }

  /**
   * Checks whether the player's hand contains exclusively weather cards.
   *
   * @param p the player to evaluate.
   * @return true if all cards are weather cards or hand is empty; false otherwise.
   */
  def onlyWeather(p: Player): Boolean =
    p.getHand.getHandCards.forall {
      case _: WeatherCard => true
      case _ => false
    }

  /**
   * Initializes both decks using factories and the deck builder.
   *
   * Builds a 25-card deck for the player and another for the computer
   * using `DeckFactory` and `DeckBuilder`, then copies all generated
   * cards into each player's actual deck.
   */
  private def initializeDecks(): Unit = {
    val unitFactory = new UnitCardFactory()
    val weatherFactory = new WeatherCardFactory()

    val deckFactory = new DeckFactory(unitFactory, weatherFactory)

    val playerDeck = DeckBuilder.build(deckFactory, 25, Random)
    val computerDeck = DeckBuilder.build(deckFactory, 25, Random)

    playerDeck.getDeckCards.foreach(card => player.getDeck.getDeckCards += card)
    computerDeck.getDeckCards.foreach(card => computer.getDeck.getDeckCards += card)
  }
}
