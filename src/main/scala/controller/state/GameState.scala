package controller.state

import controller.GameController
import model.exceptions.InvalidTransitionException

/**
 * Represents an abstract state within the game's state machine.
 *
 * The `GameState` class defines the base interface for all game states
 * used by the [[GameController]]. Each concrete state (e.g., `Start`,
 * `PlayerTurn`, `ComputerTurn`, `EndRound`) inherits from this class and
 * overrides only the actions it is allowed to perform.
 *
 * ## Responsibilities
 * - Define the allowed transitions between different game states.
 * - Provide default behavior for actions that are *not* valid in the
 *   current state.
 * - Delegate state changes back to the [[GameController]].
 *
 * ## State Machine Behavior
 * Each game state may support zero or more of the following actions:
 * - `start()`
 * - `play()`
 * - `pass()`
 * - `end()`
 *
 * If an action is invoked in a state where it is not permitted, this
 * base class throws an [[InvalidTransitionException]] to prevent
 * illegal state transitions.
 *
 * ## Extending GameState
 * Concrete states should override only the methods relevant to their
 * functionality. For example:
 *
 * {{{
 * class PlayerTurn extends GameState:
 *   override def play(context: GameController): Unit =
 *     // player's move logic
 * }}}
 *
 * Attempting to call any other method (e.g., `start()`) while in
 * `PlayerTurn` will result in an error automatically.
 */
class GameState protected() {

  /**
   * Changes the current state of the game by delegating to the
   * [[GameController]].
   *
   * @param context the running game observer
   * @param state the new state to transition into
   */
  def changeState(context: GameController, state: GameState): Unit = {
    context.setState(state)
  }

  /**
   * Executes the `play` action.
   *
   * By default, this action is not valid in this state and will throw
   * an exception unless overridden by a subclass.
   *
   * @param context the running game observer
   * @throws InvalidTransitionException always, unless overridden
   */
  def play(context: GameController): Unit = {
    error("play")
  }

  /**
   * Executes the `start` action.
   *
   * Invalid by default. Concrete states may override this method if
   * they support starting the game.
   *
   * @param context the running game observer
   * @throws InvalidTransitionException always, unless overridden
   */
  def start(context: GameController): Unit = {
    error("start")
  }

  /**
   * Executes the `end` action.
   *
   * Invalid by default. Concrete states override this when supporting
   * end-of-round or end-of-game transitions.
   *
   * @param context the running game observer
   * @throws InvalidTransitionException always, unless overridden
   */
  def end(context: GameController): Unit = {
    error("end")
  }

  /**
   * Executes the `pass` action.
   *
   * Invalid by default. States that allow passing (e.g., `PlayerTurn`
   * or `ComputerTurn`) must override this method.
   *
   * @param context the running game observer
   * @throws InvalidTransitionException always, unless overridden
   */
  def pass(context: GameController): Unit = {
    error("pass")
  }

  /**
   * Helper method used to signal that an action is invalid in the
   * current state.
   *
   * @param action the attempted action
   * @throws InvalidTransitionException always
   */
  private def error(action: String): Nothing = {
    throw new InvalidTransitionException(action, "error")
  }
}
