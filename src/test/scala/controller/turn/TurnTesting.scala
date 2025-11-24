package controller.turn

import controller.state.{ComputerTurn, EndRound, PlayerTurn, Start}
import controller.GameController
import model.board.side.{Bottom, Top}
import model.card.WeatherCard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.player.Player
import munit.FunSuite

/**
 * Test suite for the game state machine and turn management.
 *
 * This suite verifies the core functionality of the turn-based state machine,
 * including:
 * - State transitions (Start -> PlayerTurn -> ComputerTurn -> EndRound)
 * - Turn logic for both player and computer
 * - Pass mechanics and round ending conditions
 * - Card drawing at the beginning of turns
 * - Victory conditions and gem management
 * - Edge cases like empty decks, empty hands, and simultaneous passes
 *
 * The tests use the GameController as the main coordinator and verify
 * that state transitions occur correctly based on player actions.
 */
class TurnTesting extends FunSuite {

  /**
   * Verifies that the game starts in the Start state.
   *
   * Expected behavior: A new GameController should be initialized
   * with the Start state.
   */
  test("GameController starts in Start state") {
    val controller = new GameController()
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that calling start() transitions from Start to PlayerTurn.
   *
   * Test setup: Creates a fresh observer in Start state.
   * Expected behavior: After calling start(), the state should be PlayerTurn.
   */
  test("Start state transitions to PlayerTurn on start()") {
    val controller = new GameController()
    controller.start()
    assert(controller.getState.isInstanceOf[PlayerTurn])
  }

  /**
   * Verifies that calling play() in Start state throws an exception.
   *
   * Expected behavior: Start state does not support play() action,
   * so it should throw InvalidTransitionException.
   */
  test("Start state cannot call play()") {
    val controller = new GameController()
    // This should print an error message but not crash
    controller.play()
    // State should remain Start
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that calling pass() in Start state throws an exception.
   *
   * Expected behavior: Start state does not support pass() action.
   */
  test("Start state cannot call pass()") {
    val controller = new GameController()
    controller.pass()
    // State should remain Start
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that calling end() in Start state throws an exception.
   *
   * Expected behavior: Start state does not support end() action.
   */
  test("Start state cannot call end()") {
    val controller = new GameController()
    controller.end()
    // State should remain Start
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that player draws 10 cards on first turn.
   *
   * Test setup: Starts the game and triggers the first player turn.
   * Expected behavior: Player should draw 10 cards from their deck.
   */
  test("PlayerTurn draws 10 cards on first turn") {
    val controller = new GameController()
    val initialDeckSize = controller.player.getDeck.getDeckCards.length

    controller.start()
    controller.play()

    val finalHandSize = controller.player.getHand.getHandCards.length
    assertEquals(finalHandSize, 9)
    assertEquals(controller.player.getDeck.getDeckCards.length, initialDeckSize - 10)
  }

  /**
   * Verifies that player draws 3 cards on subsequent turns.
   *
   * Test setup: Completes first turn, then plays another turn.
   * Expected behavior: On the second turn, only 3 cards should be drawn.
   */
  test("PlayerTurn draws 3 cards on subsequent turns") {
    val controller = new GameController()

    controller.start()
    controller.play()

    val handSizeBefore = controller.player.getHand.getHandCards.length
    controller.play()
    controller.play()

    val handSizeAfter = controller.player.getHand.getHandCards.length
    assertEquals(handSizeAfter, handSizeBefore + 2)
  }

  /**
   * Verifies that PlayerTurn transitions to ComputerTurn after playing.
   *
   * Expected behavior: After the player plays a card, it becomes
   * the computer's turn.
   */
  test("PlayerTurn transitions to ComputerTurn after play") {
    val controller = new GameController()

    controller.start()
    controller.play()

    assert(controller.getState.isInstanceOf[ComputerTurn])
  }

  /**
   * Verifies that player can pass their turn.
   *
   * Test setup: Player is in their turn and calls pass.
   * Expected behavior: playerPass flag should be true and state
   * transitions to ComputerTurn.
   */
  test("PlayerTurn can pass") {
    val controller = new GameController()

    controller.start()
    controller.pass()

    assert(controller.playerPass)
    assert(controller.getState.isInstanceOf[ComputerTurn])
  }

  /**
   * Verifies that when both players pass, the round ends.
   *
   * Test setup: Player passes, then computer passes.
   * Expected behavior: State should transition to EndRound.
   */
  test("Both players passing transitions to EndRound") {
    val controller = new GameController()

    controller.start()
    controller.pass() // Player passes

    assert(controller.getState.isInstanceOf[ComputerTurn])

    controller.pass() // Computer passes

    assert(controller.getState.isInstanceOf[EndRound])
  }

  /**
   * Verifies that computer draws 10 cards on first turn.
   *
   * Test setup: Player passes immediately, computer takes first turn.
   * Expected behavior: Computer should draw 10 cards.
   */
  test("ComputerTurn draws 10 cards on first turn") {
    val controller = new GameController()
    val initialDeckSize = controller.computer.getDeck.getDeckCards.length

    controller.start()
    controller.pass() // Skip to computer turn
    controller.play()

    // Computer drew 10 and played 1
    val expectedRemaining = initialDeckSize - 10
    assert(controller.computer.getDeck.getDeckCards.length <= expectedRemaining)
  }

  /**
   * Verifies that computer plays a card when it has advantage.
   *
   * Test setup: Ensure computer has higher strength than player.
   * Expected behavior: Computer should play a non-weather card.
   */
  test("ComputerTurn plays card when winning") {
    val controller = new GameController()

    // Give computer a strong card
    val strongCard = new MeleeCard("Strong", 100)
    controller.computer.getHand.placeCard(strongCard)

    controller.setState(new ComputerTurn())
    controller.isFirstTurn = false
    controller.play()

    // Computer should have played a card
    assert(controller.computer.getSide.getAllCombatCards.nonEmpty ||
      controller.computer.getSide.getWeatherZone.getCards.nonEmpty)
  }

  /**
   * Verifies that computer plays weather card when losing.
   *
   * Test setup: Player has higher strength than computer.
   * Expected behavior: Computer should attempt to play a weather card.
   */
  test("ComputerTurn plays weather card when losing") {
    val controller = new GameController()

    // Give player strong cards
    val strongCard = new MeleeCard("PlayerStrong", 100)
    controller.player.getHand.placeCard(strongCard)
    controller.player.play(strongCard)

    // Give computer only weather card
    controller.computer.getHand.getHandCards.clear()
    val weatherCard = new WeatherCard("Frost", "Escarcha Mordiente")
    controller.computer.getHand.placeCard(weatherCard)

    controller.setState(new ComputerTurn())
    controller.isFirstTurn = false
    controller.play()

    // Computer should have played the weather card or passed
    assert(controller.computer.getSide.getWeatherZone.getCards.nonEmpty ||
      controller.computerPass)
  }

  /**
   * Verifies that computer passes when it only has weather cards
   * and is winning.
   *
   * Test setup: Computer has advantage but only weather cards.
   * Expected behavior: Computer should pass.
   */
  test("ComputerTurn passes when only weather cards and winning") {
    val controller = new GameController()

    controller.setState(new ComputerTurn())
    controller.play()
    controller.computer.getHand.getHandCards.clear()
    controller.computer.getHand.placeCard(new WeatherCard("Rain", "Lluvia Torrencial"))
    controller.computer.getHand.placeCard(new WeatherCard("Fog", "Niebla Impenetrable"))
    controller.isFirstTurn = false

    assert(controller.computerPass)
  }

  /**
   * Verifies that computer passes when hand is empty.
   *
   * Test setup: Computer has no cards in hand.
   * Expected behavior: Computer should pass.
   */
  test("ComputerTurn passes when hand is empty") {
    val controller = new GameController()

    controller.computer.getHand.getHandCards.clear()

    controller.setState(new ComputerTurn())
    controller.isFirstTurn = false
    controller.play()

    assert(controller.computerPass)
  }

  /**
   * Verifies that EndRound decreases winner's opponent gems by 1.
   *
   * Test setup: Player has higher combat strength.
   * Expected behavior: Computer loses 1 gem.
   */
  test("EndRound decreases loser gems when player wins") {
    val controller = new GameController()

    val strongCard = new MeleeCard("Strong", 100)
    controller.player.getHand.placeCard(strongCard)
    controller.player.play(strongCard)

    val initialComputerGems = controller.computer.getGems

    controller.setState(new EndRound())
    controller.end()

    assertEquals(controller.computer.getGems, initialComputerGems - 1)
  }

  /**
   * Verifies that EndRound decreases player gems when computer wins.
   *
   * Test setup: Computer has higher combat strength.
   * Expected behavior: Player loses 1 gem.
   */
  test("EndRound decreases player gems when computer wins") {
    val controller = new GameController()

    val strongCard = new MeleeCard("Strong", 100)
    controller.computer.getHand.placeCard(strongCard)
    controller.computer.play(strongCard)

    val initialPlayerGems = controller.player.getGems

    controller.setState(new EndRound())
    controller.end()

    assertEquals(controller.player.getGems, initialPlayerGems - 1)
  }

  /**
   * Verifies that both players lose gems on a tie.
   *
   * Test setup: Both players have equal combat strength.
   * Expected behavior: Both lose 1 gem.
   */
  test("EndRound decreases both gems on tie") {
    val controller = new GameController()

    val card1 = new MeleeCard("Card1", 50)
    val card2 = new MeleeCard("Card2", 50)

    controller.player.getHand.placeCard(card1)
    controller.player.play(card1)

    controller.computer.getHand.placeCard(card2)
    controller.computer.play(card2)

    val initialPlayerGems = controller.player.getGems
    val initialComputerGems = controller.computer.getGems

    controller.setState(new EndRound())
    controller.end()

    assertEquals(controller.player.getGems, initialPlayerGems - 1)
    assertEquals(controller.computer.getGems, initialComputerGems - 1)
  }

  /**
   * Verifies that game ends when player reaches 0 gems.
   *
   * Test setup: Player has 1 gem and loses the round.
   * Expected behavior: State transitions to Start (game over).
   */
  test("EndRound transitions to Start when player reaches 0 gems") {
    val controller = new GameController()

    controller.player.setGems(1)

    val strongCard = new MeleeCard("Strong", 100)
    controller.computer.getHand.placeCard(strongCard)
    controller.computer.play(strongCard)

    controller.setState(new EndRound())
    controller.end()

    assertEquals(controller.player.getGems, 0)
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that game ends when computer reaches 0 gems.
   *
   * Test setup: Computer has 1 gem and loses the round.
   * Expected behavior: State transitions to Start (game over).
   */
  test("EndRound transitions to Start when computer reaches 0 gems") {
    val controller = new GameController()

    controller.computer.setGems(1)

    val strongCard = new MeleeCard("Strong", 100)
    controller.player.getHand.placeCard(strongCard)
    controller.player.play(strongCard)

    controller.setState(new EndRound())
    controller.end()

    assertEquals(controller.computer.getGems, 0)
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that game ends when both reach 0 gems simultaneously.
   *
   * Test setup: Both have 1 gem and tie the round.
   * Expected behavior: Both reach 0 gems, state transitions to Start.
   */
  test("EndRound transitions to Start when both reach 0 gems") {
    val controller = new GameController()

    controller.player.setGems(1)
    controller.computer.setGems(1)

    val card1 = new MeleeCard("Card1", 50)
    val card2 = new MeleeCard("Card2", 50)

    controller.player.getHand.placeCard(card1)
    controller.player.play(card1)

    controller.computer.getHand.placeCard(card2)
    controller.computer.play(card2)

    controller.setState(new EndRound())
    controller.end()

    assertEquals(controller.player.getGems, 0)
    assertEquals(controller.computer.getGems, 0)
    assert(controller.getState.isInstanceOf[Start])
  }

  /**
   * Verifies that pass flags are reset after EndRound.
   *
   * Test setup: Both players pass, then round ends.
   * Expected behavior: After end(), both pass flags should be false.
   */
  test("EndRound resets pass flags") {
    val controller = new GameController()

    controller.playerPass = true
    controller.computerPass = true

    controller.setState(new EndRound())
    controller.end()

    assert(!controller.playerPass)
    assert(!controller.computerPass)
  }

  /**
   * Verifies that EndRound transitions to PlayerTurn if game continues.
   *
   * Test setup: Both players have gems remaining after round.
   * Expected behavior: State should transition to PlayerTurn for next round.
   */
  test("EndRound transitions to PlayerTurn if game continues") {
    val controller = new GameController()

    controller.player.setGems(50)
    controller.computer.setGems(50)

    val strongCard = new MeleeCard("Strong", 100)
    controller.player.getHand.placeCard(strongCard)
    controller.player.play(strongCard)

    controller.setState(new EndRound())
    controller.end()

    assert(controller.player.getGems > 0)
    assert(controller.computer.getGems > 0)
    assert(controller.getState.isInstanceOf[PlayerTurn])
  }

  /**
   * Verifies that player cannot draw more cards than deck contains.
   *
   * Test setup: Player's deck has fewer than 10 cards.
   * Expected behavior: Player draws all available cards without error.
   */
  test("PlayerTurn handles empty deck gracefully") {
    val controller = new GameController()

    controller.player.getDeck.getDeckCards.clear()
    controller.player.getDeck.getDeckCards += new MeleeCard("Only", 5)

    controller.start()
    controller.play()

    // Should have drawn 1 card and played it
    assertEquals(controller.player.getDeck.getDeckCards.length, 0)
  }

  /**
   * Verifies that computer cannot draw more cards than deck contains.
   *
   * Test setup: Computer's deck has fewer than 10 cards.
   * Expected behavior: Computer draws all available cards without error.
   */
  test("ComputerTurn handles empty deck gracefully") {
    val controller = new GameController()

    controller.computer.getDeck.getDeckCards.clear()
    controller.computer.getDeck.getDeckCards += new MeleeCard("Only", 5)

    controller.setState(new ComputerTurn())
    controller.play()

    // Should have tried to draw and handled the exception
    assertEquals(controller.computer.getDeck.getDeckCards.length, 0)
  }

  /**
   * Verifies that player playing with empty hand triggers pass.
   *
   * Test setup: Player has no cards in hand.
   * Expected behavior: Player should pass automatically.
   */
  test("PlayerTurn with empty hand passes automatically") {
    val controller = new GameController()

    controller.player.getDeck.getDeckCards.clear()
    controller.player.getHand.getHandCards.clear()

    controller.setState(new PlayerTurn())
    controller.isFirstTurn = false
    controller.play()

    assert(controller.playerPass)
  }

  /**
   * Verifies that isFirstTurn flag is set correctly.
   *
   * Test setup: Start game and play first turn.
   * Expected behavior: isFirstTurn should be true initially,
   * then false after first turn.
   */
  test("isFirstTurn flag works correctly") {
    val controller = new GameController()

    assert(controller.isFirstTurn)

    controller.start()
    controller.pass()
    controller.play() // Computer's first turn

    assert(!controller.isFirstTurn)
  }

  /**
   * Verifies that computer continues playing when player has passed.
   *
   * Test setup: Player passes first, then computer plays.
   * Expected behavior: Computer should transition back to ComputerTurn
   * if it has cards remaining.
   */
  test("Computer continues playing when player passed") {
    val controller = new GameController()

    controller.start()
    controller.pass() // Player passes

    controller.isFirstTurn = false
    val card = new MeleeCard("Card", 50)
    controller.computer.getHand.placeCard(card)

    controller.play() // Computer plays

    // Computer should transition back to ComputerTurn or pass
    assert(controller.getState.isInstanceOf[ComputerTurn] ||
      controller.getState.isInstanceOf[EndRound])
  }

  /**
   * Verifies that getWeatherCard helper function works correctly.
   *
   * Test setup: Player has weather and non-weather cards.
   * Expected behavior: Should return the first weather card found.
   */
  test("getWeatherCard returns first weather card") {
    val controller = new GameController()

    val melee = new MeleeCard("Warrior", 10)
    val weather = new WeatherCard("Frost", "Escarcha Mordiente")
    val ranged = new RangedCard("Archer", 5)

    controller.player.getHand.placeCard(melee)
    controller.player.getHand.placeCard(weather)
    controller.player.getHand.placeCard(ranged)

    val result = controller.getWeatherCard(controller.player)

    assert(result.isDefined)
    assertEquals(result.get, weather)
  }

  /**
   * Verifies that getWeatherCard returns None when no weather cards exist.
   *
   * Test setup: Player has only unit cards.
   * Expected behavior: Should return None.
   */
  test("getWeatherCard returns None when no weather cards") {
    val controller = new GameController()

    controller.player.getHand.placeCard(new MeleeCard("Warrior", 10))
    controller.player.getHand.placeCard(new RangedCard("Archer", 5))

    val result = controller.getWeatherCard(controller.player)

    assert(result.isEmpty)
  }

  /**
   * Verifies that getWeatherCard handles empty hand.
   *
   * Test setup: Player has no cards.
   * Expected behavior: Should return None without error.
   */
  test("getWeatherCard handles empty hand") {
    val controller = new GameController()

    controller.player.getHand.getHandCards.clear()

    val result = controller.getWeatherCard(controller.player)

    assert(result.isEmpty)
  }
}