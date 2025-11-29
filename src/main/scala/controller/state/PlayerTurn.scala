package controller.state

import controller.GameController
import controller.state.{ComputerTurn, EndRound, GameState}
import model.card.WeatherCard

/**
 * Represents the human player's turn within the game flow.
 *
 * The `PlayerTurn` state controls how the player's action is processed,
 * including drawing cards, playing a card automatically, and transitioning
 * to the appropriate next state depending on actions and pass conditions.
 *
 * ## Responsibilities
 * - Handle card drawing at the start of each turn.
 * - Automatically select and play a random card from the player's hand.
 * - Manage turn transitions toward `ComputerTurn` or `EndRound`.
 * - Handle the player's decision to pass.
 *
 * ## Turn Drawing Rules
 * - If it's the first turn of the round → the player draws **10 cards**.
 * - Otherwise → the player draws **3 cards**.
 * - Any failed draw (e.g., empty deck) is safely ignored.
 *
 * ## Playing Logic
 * - The player randomly selects one card from their hand.
 * - If a card exists:
 *   - It is played onto the board.
 *   - If the computer has already passed → the player continues (remains in `PlayerTurn`).
 *   - Otherwise → the turn transitions to `ComputerTurn`.
 * - If no card exists in hand → the player automatically passes.
 *
 * ## Passing Logic
 * - When the player passes:
 *   - `playerPass` is set to true.
 *   - If the computer has already passed → the round ends (`EndRound`).
 *   - Otherwise → the turn moves to `ComputerTurn`.
 */
class PlayerTurn extends GameState {

  /**
   * Executes the player's automatic action for this turn.
   *
   * Steps:
   * 1. If the players deck has cards, draw 10 cards on the first turn, or 3 otherwise.
   * 2. Attempt to play a random card.
   * 3. Transition to the next state based on whether the computer has passed.
   *
   * @param context the main game observer coordinating states and players.
   */
  override def play(context: GameController): Unit = {
    context.playerPass = false
    if context.player.getDeck.getDeckCards.nonEmpty then {
      if context.isFirstTurn then {
        var i = 0
        while i < 10 do {
          try
            context.player.steal()
            i += 1
          catch
            case _: NoSuchElementException =>
              i+=1
        }
      }
      else {
        var i = 0
        while i < 3 do {
          try
            context.player.steal()
            i += 1
          catch
            case _: NoSuchElementException =>
              i+=1
        }
      }
    }
    val card = context.randomCard(context.player)

    card match {
      case Some(w: WeatherCard) =>
        if context.weatherActive(context.player) then
          pass(context)
        else
          context.player.play(w)
          context.setState(new ComputerTurn)
      case Some(c) =>
        context.player.play(c)
        if context.computerPass then
          context.setState(new PlayerTurn)
        else
          context.setState(new ComputerTurn)

      case None =>
        pass(context)
    }
  }

  /**
   * Handles the player passing the turn.
   *
   * Behavior:
   * - Sets `playerPass` to true.
   * - If the computer has also passed → ends the round.
   * - Otherwise → turn goes to the computer.
   *
   * @param context the game observer managing state transitions.
   */
  override def pass(context: GameController): Unit = {
    context.playerPass = true

    if context.computerPass then
      context.setState(new EndRound)
    else
      context.setState(new ComputerTurn)
  }
}
