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
   * Initializes both player and computer decks with randomized card distributions.
   *
   * Deck composition:
   * - ~20% Weather cards
   * - ~80% Unit cards (Melee, Ranged, Siege)
   *
   * Some unit cards may include abilities such as Tight Bond or Moral Boost.
   */
  private def initializeDecks(): Unit = {
    val random = new Random()

    val meleeNames = Array(
      "Infantry", "Swordsman", "Warrior", "Knight", "Berserker",
      "Guardian", "Defender", "Champion", "Veteran", "Footman"
    )

    val rangedNames = Array(
      "Archer", "Crossbowman", "Longbowman", "Marksman", "Hunter",
      "Sniper", "Scout", "Ranger", "Bowman", "Sharpshooter"
    )

    val siegeNames = Array(
      "Catapult", "Trebuchet", "Ballista", "Cannon", "Ram",
      "Bombard", "Siege Tower", "Mangonel", "Onager", "Mortar"
    )

    initializeDeckForPlayer(player, "Player", meleeNames, rangedNames, siegeNames, random)
    initializeDeckForPlayer(computer, "Comp", meleeNames, rangedNames, siegeNames, random)
  }

  /**
   * Builds a 25-card deck for a specific player.
   *
   * @param targetPlayer the player receiving the deck
   * @param prefix name prefix used for card titles
   * @param meleeNames list of melee card names
   * @param rangedNames list of ranged card names
   * @param siegeNames list of siege card names
   * @param random random generator used for selection
   */
  private def initializeDeckForPlayer(
                                       targetPlayer: Player,
                                       prefix: String,
                                       meleeNames: Array[String],
                                       rangedNames: Array[String],
                                       siegeNames: Array[String],
                                       random: Random
                                     ): Unit = {
    for (_ <- 1 to 25) {
      val cardCategory = random.nextInt(10)

      val card: TCard =
        if cardCategory < 2 then
          // 20% chance -> Weather card
          val ability = getRandomWeatherAbility(random)
          ability match {
            case "Escarcha Mordiente" => new WeatherCard("Biting Frost", ability)
            case "Niebla Impenetrable" => new WeatherCard("Impenetrable Fog", ability)
            case "Lluvia Torrencial" => new WeatherCard("Torrential Rain", ability)
            case "Clima Despejado" => new WeatherCard("Clear Skies", ability)
            case _ => new WeatherCard("Unknown Weather", ability)
          }
        else
          // 80% chance -> Unit card
          random.nextInt(3) match {
            case 0 => createMeleeCard(meleeNames, random)
            case 1 => createRangedCard(rangedNames, random)
            case 2 => createSiegeCard(siegeNames, random)
          }

      targetPlayer.getDeck.getDeckCards += card
    }
  }

  /**
   * Creates a melee-type unit card with randomized name, power, and ability.
   */
  private def createMeleeCard(names: Array[String], random: Random): MeleeCard = {
    val name = names(random.nextInt(names.length))
    val power = random.nextInt(10) + 1
    val ability = getRandomUnitAbility(name, random)
    if ability.isEmpty then new MeleeCard(name, power)
    else new MeleeCard(name, power, ability)
  }

  /**
   * Creates a ranged-type unit card with randomized name, power, and ability.
   */
  private def createRangedCard(names: Array[String], random: Random): RangedCard = {
    val name = names(random.nextInt(names.length))
    val power = random.nextInt(8) + 1
    val ability = getRandomUnitAbility(name, random)
    if ability.isEmpty then new RangedCard(name, power)
    else new RangedCard(name, power, ability)
  }

  /**
   * Creates a siege-type unit card with randomized name, power, and ability.
   */
  private def createSiegeCard(names: Array[String], random: Random): SiegeCard = {
    val name = names(random.nextInt(names.length))
    val power = random.nextInt(6) + 1
    val ability = getRandomUnitAbility(name, random)
    if ability.isEmpty then new SiegeCard(name, power)
    else new SiegeCard(name, power, ability)
  }

  /**
   * Selects a random weather ability name.
   *
   * @return one of the predefined weather ability types.
   */
  private def getRandomWeatherAbility(random: Random): String = {
    val abilities = Array(
      "Escarcha Mordiente",
      "Niebla Impenetrable",
      "Lluvia Torrencial",
      "Clima Despejado"
    )
    abilities(random.nextInt(abilities.length))
  }

  /**
   * Returns a random unit-card ability or an empty string (meaning no ability).
   *
   * Probabilities:
   * - 50% chance → no ability
   * - 25% chance → Moral Boost
   * - 25% chance → Tight Bond
   */
  private def getRandomUnitAbility(cardName: String, random: Random): String = {
    random.nextInt(4) match {
      case 0 => "Refuerzo Moral"
      case 1 => "Vinculo Estrecho"
      case _ => ""
    }
  }
}
