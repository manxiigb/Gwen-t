package controller.state

import controller.GameController
import controller.state.{GameState, PlayerTurn}

/**
 * Represents the initial state of the game before any turn begins.
 *
 * The `Start` state is the entry point of every round.  
 * Its sole responsibility is to transition the game into the first active
 * turn state once the `start()` action is invoked.
 *
 * ## Responsibilities
 * - Initialize the round flow.
 * - Transition to the first actionable game state.
 *
 * ## Behavior
 * When the game calls `start()`:
 * - The observer immediately transitions into a [[PlayerTurn]] state.
 *
 * ### Why PlayerTurn first?
 * The game structure assumes that the **computer's behavior depends on the player
 * having taken the first turn**.  
 * Therefore, the round always begins with the human player's turn.
 */
class Start extends GameState {

  /**
   * Starts the round by moving the game into the player's turn.
   *
   * @param context the main game observer managing the state machine.
   */
  override def start(context: GameController): Unit = {
    context.setState(new PlayerTurn) // We start with a PlayerTurn because ComputerTurn depends on the player's first action
  }
}
