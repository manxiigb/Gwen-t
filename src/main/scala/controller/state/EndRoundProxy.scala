package controller.state

import controller.GameController
import controller.Main

/**
 * Proxy used to extend the behavior of EndRound without modifying
 * the original EndRound state.
 *
 * Prints round results before delegating to the controller's `end`
 * method to apply gem updates and transition to the next state.
 */
class EndRoundProxy(private val controller: GameController):

  /**
   * Handles additional round-end behavior:
   * - Computes board strengths
   * - Prints round summary using `Main.printRoundResult`
   * - Prints new round header
   * - Delegates to `controller.end()` to update gems and set next state
   */
  def endRoundState(): Unit =
    val playerStrength = controller.combatStrength(controller.player)
    val computerStrength = controller.combatStrength(controller.computer)

    Main.printRoundResult(controller, playerStrength, computerStrength)
    println("-" * 26 + "New Round" + "-" * 26)

    controller.end()
