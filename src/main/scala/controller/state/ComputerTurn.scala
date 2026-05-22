package controller.state

import controller.GameController
import model.card.WeatherCard

/**
 * Represents the computer-controlled player's turn within the game’s state machine.
 *
 * This state models all AI behaviour for a single computer turn, including drawing cards,
 * comparing combat strength, choosing which card to play, deciding when to pass,
 * and transitioning into the next appropriate game state.
 *
 * ## Responsibilities
 * - Draw 10 cards on the first turn of the round, otherwise draw 3 cards.
 * - Compute and compare combat strengths between computer and player.
 * - Choose actions based on board advantage, available cards, and strategic conditions.
 * - Attempt to play weather cards when losing.
 * - Pass when no viable card can be played.
 * - Transition to the correct next game state depending on pass flags and hand status.
 *
 * ## Decision Logic
 * - **If the computer's (board + hand) strength exceeds the player's board strength:**
 *   - Attempts to play a random card.
 *   - If it draws a weather card while its hand contains only weather cards, it passes.
 *   - Otherwise, it plays the card and transitions depending on whether the player has passed.
 *
 * - **If the computer is losing:**
 *   - Attempts to retrieve a weather card to disrupt the opponent.
 *   - If none exists, it passes.
 *
 * ## State Transitions
 * - `ComputerTurn → PlayerTurn` when the computer finishes an action and the player has not passed.
 * - `ComputerTurn → ComputerTurn` when the player has passed and the computer continues.
 * - `ComputerTurn → EndRound` when both players have passed.
 *
 * This state encapsulates all logic for an autonomous AI turn.
 */
class ComputerTurn extends GameState {

  /**
   * Executes all behaviour associated with the computer’s active turn.
   *
   * Behaviour sequence:
   *   - Draws cards: 10 on the first turn of the round, otherwise 3.
   *     Any `NoSuchElementException` is ignored when drawing from an empty deck.
   *
   *   - Calculates:
   *       - `computerStrength = boardStrength + handStrength`
   *       - `playerStrength  = boardStrength`
   *
   *   - **If the computer is winning (computerStrength > playerStrength):**
   *       - Attempts to get a random card from hand.
   *       - `Some(weatherCard)`:
   *            - If the computer has only weather cards, or the computers board has one played, it passes.
   *            - Otherwise plays the weather card, then transitions
   *              either to `ComputerTurn` (if player passed) or `PlayerTurn`.
   *       - `Some(card)`:
   *            - Plays the card.
   *            - If the player has passed and the computer has no cards left, it passes.
   *            - Otherwise transitions to the appropriate turn.
   *       - `None`: no card available → passes.
   *
   *   - **If the computer is losing (computerStrength ≤ playerStrength):**
   *       - Attempts to retrieve a weather card via `getWeatherCard`.
   *       - If present: plays it and transitions accordingly.
   *       - If absent or already one on board: passes.
   *
   * @param context the central game observer managing state transitions,
   *                decks, players, and combat calculations
   */
  override def play(context: GameController): Unit = {
    context.computerPass = false
    if context.computer.getDeck.getDeckCards.nonEmpty then {
      if context.isFirstTurn then
        var i = 0
        while i < 10 do {
          try
            context.computer.steal()
            i += 1
          catch
            case _: NoSuchElementException =>
              i += 1
        }
        context.isFirstTurn = false
      else
        var i = 0
        while i < 3 do {
          try
            context.computer.steal()
            i += 1
          catch
            case _: NoSuchElementException =>
              i += 1
        }
    }
    val computerStrength =
      context.combatStrength(context.computer) + context.handStrength(context.computer)
    val playerStrength = context.combatStrength(context.player)

    if computerStrength > playerStrength then
      val card = context.randomCard(context.computer)
      card match {
        case Some(w: WeatherCard) =>
          if context.onlyWeather(context.computer) then
            pass(context)
          if context.weatherActive(context.computer) then
            pass(context)
          else
            context.computer.play(w)
            context.setState(new PlayerTurn)

        case Some(c) =>
          context.computer.play(c)
          context.setState(new PlayerTurn)

        case None =>
          pass(context)
      }

    else
      context.getWeatherCard(context.computer) match {
        case Some(w) =>
          if context.weatherActive(context.computer) then
            pass(context)
          else
            context.computer.play(w)
            context.setState(new PlayerTurn)

        case None =>
          pass(context)
      }
  }

  /**
   * Declares that the computer-controlled player has passed its turn.
   *
   * Behaviour:
   *   - Marks `computerPass = true` in the game context.
   *   - If both players have passed, transitions to `EndRound`.
   *   - Otherwise transitions to the player's turn (`PlayerTurn`).
   *
   * @param context the main game observer responsible for state management
   */
  override def pass(context: GameController): Unit = {
    context.computerPass = true
    if context.playerPass then
      context.setState(new EndRound)
    else
      context.setState(new PlayerTurn)
  }
}
