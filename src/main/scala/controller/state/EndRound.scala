package controller.state

import controller.GameController

/**
 * Represents the end of a round within the game flow.
 *
 * The `EndRound` state is responsible for:
 *
 * ## Responsibilities
 * - Resetting pass states for both players.
 * - Calculating and comparing combat strength for player and computer.
 * - Updating each player's gem count according to round outcome.
 * - Determining whether the game should restart (`Start`) or continue into a new round (`PlayerTurn`).
 *
 * ## Round Resolution Logic
 * - If the player has higher strength → the computer loses 1 gem.
 * - If the computer has higher strength → the player loses 1 gem.
 * - If tied → both players lose 1 gem.
 *
 * ## Transition Rules
 * - If either player reaches 0 gems → the game resets (state becomes `Start`).
 * - Otherwise → a new round begins with the human player's turn (`PlayerTurn`).
 */
class EndRound extends GameState {

  /**
   * Ends the current round and determines the next state.
   *
   * Steps:
   * 1. Compute and compare total board strength.
   * 2. Adjust gem counts based on the outcome.
   * 3. Transition to:
   *    - `Start` if someone has 0 gems.
   *    - `PlayerTurn` otherwise.
   *
   * @param context the central game observer handling players, states, and board state.
   */
  override def end(context: GameController): Unit = {
    context.isFirstTurn = true
    val playerStrength = context.combatStrength(context.player)
    val computerStrength = context.combatStrength(context.computer)

    if playerStrength > computerStrength then
      val newComputerGems = context.computer.getGems - 1
      context.computer.setGems(newComputerGems)
    else if computerStrength > playerStrength then
      val newPlayerGems = context.player.getGems - 1
      context.player.setGems(newPlayerGems)
    else
      val newComputerGems = context.computer.getGems - 1
      val newPlayerGems = context.player.getGems - 1
      context.computer.setGems(newComputerGems)
      context.player.setGems(newPlayerGems)

    if context.player.getGems == 0 || context.computer.getGems == 0 then
      context.setState(new Start)
    else
      context.player.getSide.getMeleeZone.getCards.clear()
      context.player.getSide.getRangedZone.getCards.clear()
      context.player.getSide.getSiegeZone.getCards.clear()
      context.player.getSide.getWeatherZone.getCards.clear()
      context.computer.getSide.getMeleeZone.getCards.clear()
      context.computer.getSide.getRangedZone.getCards.clear()
      context.computer.getSide.getSiegeZone.getCards.clear()
      context.computer.getSide.getWeatherZone.getCards.clear()
      context.setState(new PlayerTurn)
  }
}
