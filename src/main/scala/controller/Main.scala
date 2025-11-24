package controller

import controller.observer.Observer
import controller.observer.Subject
import controller.state._
import model.card.TCard

/**
 * Main entry point for the Gwent card game application.
 *
 * This object implements the Observer pattern by acting as a concrete observer
 * that reacts to game state changes. It follows the same structure as the
 * ConsoleObserver example from the class slides.
 *
 * ## Observer Pattern Implementation
 * - Extends `Observer[GameState]` to receive notifications from GameController
 * - Uses `isInstanceOf` checks (as shown in class slides) to determine state type
 * - Automatically detects game end without direct player interaction
 *
 * ## Game Flow
 * The main loop reads user input ("play" or "pass") and delegates actions
 * to the GameController. The observer's `update` method is called automatically
 * whenever the game state changes.
 */
object Main extends Observer[GameState]:

  /** Flag to control the main game loop. Set to false when game ends. */
  private var running = true

  /** Reference to the game controller (Subject in Observer pattern). */
  private var controller: GameController = null

  /**
   * Main entry point of the application.
   *
   * Initializes the game controller, attaches this observer, and enters
   * the main input loop where the player can type commands.
   */
  @main def run(): Unit =
    controller = new GameController()
    controller.attach(this)

    println("✮ ⋆ ˚｡⋆｡°✩ Welcome to Gwen't Card Game! ✩ ⋆ ˚｡ ⋆｡°✮")
    println()

    controller.start()

    while running do
      val input = scala.io.StdIn.readLine().trim.toLowerCase
      if input == "play" then {
        println("You play")
        controller.play()
      } else if input == "pass" then {
        println("You pass")
        controller.pass()
      } else if input.nonEmpty then println("Invalid command. Use 'play' or 'pass'.")

  /**
   * Called automatically by the Subject (GameController) when the state changes.
   *
   * This method implements the Observer pattern as shown in class slides.
   * It uses `isInstanceOf` checks to determine the type of state received
   * and reacts accordingly.
   *
   * Similar to ConsoleObserver from slides:
   * {{{
   * class ConsoleObserver extends Observer:
   *   override def update(subject: Subject, response: Any): Unit =
   *     if response.isInstanceOf[String] then
   *       val arg = response.asInstanceOf[String]
   *       if arg.equalsIgnoreCase("exit") then throw new ExitSignal
   * }}}
   *
   * @param subject the GameController that triggered this notification
   * @param response the new game state
   */
  override def update(subject: Subject[GameState], response: GameState): Unit =
    // Check if the response is a PlayerTurn state
    if response.isInstanceOf[PlayerTurn] then
      printGameStatus(controller)
      println()
      println("Your turn! Type 'play' to play a card, or 'pass' to pass.")

    // Check if the response is a ComputerTurn state
    else if response.isInstanceOf[ComputerTurn] then
      println()
      println("Computer is thinking...")
      Thread.sleep(800)
      controller.play()

    // Check if the response is an EndRound state
    else if response.isInstanceOf[EndRound] then
      val playerStrength = controller.combatStrength(controller.player)
      val computerStrength = controller.combatStrength(controller.computer)
      controller.end()
      printRoundResult(controller, playerStrength, computerStrength)

    // Check if the response is a Start state (game ended)
    else if response.isInstanceOf[Start] then
      printGameWinner(controller)
      running = false

  /**
   * Displays the current game status including both players' boards and strengths.
   *
   * Shows:
   * - Player's cards on the board
   * - Player's total combat strength
   * - Computer's cards on the board
   * - Computer's total combat strength
   * - Current gem count for both players
   *
   * @param controller the game controller containing player data
   */
  private def printGameStatus(controller: GameController): Unit =
    println()
    println("-" * 25 + "GAME STATUS" + "-" * 25)
    println(s"Your Strength: ${controller.combatStrength(controller.player)}")
    println()
    println(s"Computer Strength:${controller.combatStrength(controller.computer)}")

  /**
   * Displays the result of the round that just ended.
   *
   * Shows:
   * - Who won the round (or if it was a tie)
   * - Updated gem counts
   *
   * @param controller the game controller containing game state
   * @param playerStrength the total strength of the player in the final turn
   * @param computerStrength the total strength of the computer in the final turn
   */
  private def printRoundResult(controller: GameController, playerStrength: Int, computerStrength: Int): Unit =
    println()
    println("-" * 25 + "Round Ended" + "-" * 25)

    // Determine and display the winner
    if playerStrength > computerStrength then
      println("You've won the round!")
    else if computerStrength > playerStrength then
      println("Computer won the round!")
    else
      println("Round ended in a tie!")
    println()
    println(s"Your gems: ${controller.player.getGems}")
    println(s"Computer gems: ${controller.computer.getGems}")

  /**
   * Displays the final game result and winner.
   *
   * Called automatically by the observer when it detects the game has ended
   * (when a player reaches 0 gems). This demonstrates the Observer pattern's
   * ability to detect events without direct interaction.
   *
   * @param controller the game controller containing final game state
   */
  private def printGameWinner(controller: GameController): Unit =
    if controller.player.getGems == 0 && controller.computer.getGems == 0 then
      println("The game ended in a draw!")
    else if controller.player.getGems == 0 then
      println("Computer won the game!")
      println(s"Final score: Computer ${controller.computer.getGems} - 0 You")
    else if controller.computer.getGems == 0 then
      println("Congratulations! You've won the game! ")
      println(s"Final score: You ${controller.player.getGems} - 0 Computer")

    println()
    println("Game ended, thanks for playing")