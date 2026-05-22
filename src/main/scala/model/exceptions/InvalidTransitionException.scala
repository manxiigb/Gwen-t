package model.exceptions

import controller.state.GameState

/**
 * Exception thrown when an invalid state-machine transition is attempted.
 *
 * In this game, actions such as `play()`, `pass()`, `start()`, or `end()`
 * are only valid in specific [[GameState]] implementations.
 * If the observer tries to perform an action that the current state does not
 * support, this exception is raised to signal a logic error.
 *
 * ## Example Scenario
 * - Calling `play()` while in the `Start` state.
 * - Calling `start()` while already in `PlayerTurn`.
 * - Calling `end()` when the state doesn't define end-of-round logic.
 *
 * These errors usually indicate:
 * - A bug in state transition logic, or
 * - A test intentionally checking illegal behavior.
 *
 * @param action the action that was attempted (e.g., `"play"`, `"pass"`)
 * @param state the name of the state from which the invalid transition originated
 */
class InvalidTransitionException(action: String, state: String)
  extends Exception(
    s"Invalid transition: cannot '$action' when in state '$state'"
  )
