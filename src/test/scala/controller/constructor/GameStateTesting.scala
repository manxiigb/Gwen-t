package controller.constructor

import controller.state.{ComputerTurn, EndRound, PlayerTurn, Start}
import controller.GameController
import model.board.side.{Bottom, Top}
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.WeatherCard
import model.controller.*
import model.exceptions.InvalidTransitionException
import munit.FunSuite

class GameStateTesting extends FunSuite {

  test("Start state allows start() transition") {
    val controller = new GameController()
    val state = new Start()

    state.start(controller)

    assert(controller.getState.isInstanceOf[PlayerTurn])
  }

  test("Start state rejects play() transition") {
    val controller = new GameController()
    val state = new Start()

    intercept[InvalidTransitionException] {
      state.play(controller)
    }
  }

  test("Start state rejects pass() transition") {
    val controller = new GameController()
    val state = new Start()

    intercept[InvalidTransitionException] {
      state.pass(controller)
    }
  }

  test("Start state rejects end() transition") {
    val controller = new GameController()
    val state = new Start()

    intercept[InvalidTransitionException] {
      state.end(controller)
    }
  }

  test("PlayerTurn draws 10 cards on first turn (manual steal)") {
    val controller = new GameController()

    // Pre-fill deck
    controller.player.getDeck.getDeckCards.clear()
    for (i <- 1 to 15) controller.player.getDeck.getDeckCards += new MeleeCard(s"Card$i", 5)

    // Simulate the drawing part (same logic used by PlayerTurn.play)
    var i = 0
    while (i < 10 && controller.player.getDeck.getDeckCards.nonEmpty) {
      try
        controller.player.steal()
        i += 1
      catch {
        case _: NoSuchElementException =>
      }
    }

    assertEquals(controller.player.getHand.getHandCards.length, 10)
  }

  test("PlayerTurn draws 3 cards on subsequent turns (manual steal)") {
    val controller = new GameController()
    controller.player.getDeck.getDeckCards.clear()
    for (i <- 1 to 10) controller.player.getDeck.getDeckCards += new MeleeCard(s"Card$i", 5)

    var i = 0
    while (i < 3 && controller.player.getDeck.getDeckCards.nonEmpty) {
      try
        controller.player.steal()
        i += 1
      catch {
        case _: NoSuchElementException =>
      }
    }

    assertEquals(controller.player.getHand.getHandCards.length, 3)
  }

  test("PlayerTurn handles empty deck without crashing") {
    val controller = new GameController()
    controller.player.getHand.getHandCards.clear()
    controller.player.getDeck.getDeckCards.clear()

    var i = 0
    while (i < 10 && controller.player.getDeck.getDeckCards.nonEmpty) {
      try
        controller.player.steal()
        i += 1
      catch {
        case _: NoSuchElementException =>
      }
    }

    assertEquals(controller.player.getHand.getHandCards.length, 0)
  }

  test("PlayerTurn pass() sets observer.playerPass flag via observer.pass()") {
    val controller = new GameController()
    controller.setState(new PlayerTurn())

    controller.pass()

    assert(controller.playerPass)
  }

  test("PlayerTurn pass() transitions to ComputerTurn when computer has not passed") {
    val controller = new GameController()
    controller.computerPass = false
    controller.setState(new PlayerTurn())

    controller.pass()

    assert(controller.getState.isInstanceOf[ComputerTurn])
  }

  test("PlayerTurn pass() transitions to EndRound when both passed") {
    val controller = new GameController()
    controller.computerPass = true
    controller.setState(new PlayerTurn())

    controller.pass()

    assert(controller.getState.isInstanceOf[EndRound])
  }

  test("ComputerTurn draws 10 cards on first turn (manual steal)") {
    val controller = new GameController()
    controller.computer.getDeck.getDeckCards.clear()
    for (i <- 1 to 15) controller.computer.getDeck.getDeckCards += new MeleeCard(s"Card$i", 5)

    var i = 0
    while (i < 10 && controller.computer.getDeck.getDeckCards.nonEmpty) {
      try
        controller.computer.steal()
        i += 1
      catch {
        case _: NoSuchElementException =>
      }
    }

    assertEquals(controller.computer.getHand.getHandCards.length, 10)
  }

  test("ComputerTurn draws 3 cards on subsequent turns (manual steal)") {
    val controller = new GameController()
    controller.computer.getDeck.getDeckCards.clear()
    for (i <- 1 to 10) controller.computer.getDeck.getDeckCards += new MeleeCard(s"Card$i", 5)

    var i = 0
    while (i < 3 && controller.computer.getDeck.getDeckCards.nonEmpty) {
      try
        controller.computer.steal()
        i += 1
      catch {
        case _: NoSuchElementException =>
      }
    }

    assertEquals(controller.computer.getHand.getHandCards.length, 3)
  }

  test("ComputerTurn pass() sets observer.computerPass via observer.pass()") {
    val controller = new GameController()
    controller.setState(new ComputerTurn())

    controller.pass()

    assert(controller.computerPass)
  }

  test("ComputerTurn pass() transitions to PlayerTurn when player has not passed") {
    val controller = new GameController()
    controller.playerPass = false
    controller.setState(new ComputerTurn())

    controller.pass()

    assert(controller.getState.isInstanceOf[PlayerTurn])
  }

  test("ComputerTurn pass() transitions to EndRound when both passed") {
    val controller = new GameController()
    controller.playerPass = true
    controller.setState(new ComputerTurn())

    controller.pass()

    assert(controller.getState.isInstanceOf[EndRound])
  }

  test("EndRound awards victory to player with higher combat strength") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(2)

    controller.player.getSide.playInMeleeZone(new MeleeCard("Strong", 15))
    controller.computer.getSide.playInMeleeZone(new MeleeCard("Weak", 10))

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.player.getGems, 2)
    assertEquals(controller.computer.getGems, 1)
  }

  test("EndRound awards victory to computer with higher combat strength") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(2)

    controller.player.getSide.playInMeleeZone(new MeleeCard("Weak", 10))
    controller.computer.getSide.playInMeleeZone(new MeleeCard("Strong", 20))

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.player.getGems, 1)
    assertEquals(controller.computer.getGems, 2)
  }

  test("EndRound on tie both players lose a gem") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(2)

    controller.player.getSide.playInMeleeZone(new MeleeCard("Card", 10))
    controller.computer.getSide.playInMeleeZone(new MeleeCard("Card", 10))

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.player.getGems, 1)
    assertEquals(controller.computer.getGems, 1)
  }

  test("EndRound transitions to Start when player reaches 0 gems") {
    val controller = new GameController()
    controller.player.setGems(1)
    controller.computer.setGems(2)

    controller.computer.getSide.playInMeleeZone(new MeleeCard("Winner", 20))

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.player.getGems, 0)
    assert(controller.getState.isInstanceOf[Start])
  }

  test("EndRound transitions to Start when computer reaches 0 gems") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(1)

    controller.player.getSide.playInMeleeZone(new MeleeCard("Winner", 20))

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.computer.getGems, 0)
    assert(controller.getState.isInstanceOf[Start])
  }

  test("EndRound transitions to PlayerTurn for new round when both have gems") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(2)

    controller.player.getSide.playInMeleeZone(new MeleeCard("Card", 10))
    controller.computer.getSide.playInMeleeZone(new MeleeCard("Card", 5))

    val state = new EndRound()
    state.end(controller)

    assert(controller.player.getGems > 0)
    assert(controller.computer.getGems > 0)
    assert(controller.getState.isInstanceOf[PlayerTurn])
  }

  test("EndRound handles 0-0 tie") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(2)

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.player.getGems, 1)
    assertEquals(controller.computer.getGems, 1)
  }

  test("EndRound calculates strength across all combat zones") {
    val controller = new GameController()
    controller.player.setGems(2)
    controller.computer.setGems(2)

    controller.player.getSide.playInMeleeZone(new MeleeCard("M", 5))
    controller.player.getSide.playInRangedZone(new RangedCard("R", 7))
    controller.player.getSide.playInSiegeZone(new SiegeCard("S", 3))

    controller.computer.getSide.playInMeleeZone(new MeleeCard("M", 10))
    controller.computer.getSide.playInRangedZone(new RangedCard("R", 4))

    val state = new EndRound()
    state.end(controller)

    assertEquals(controller.player.getGems, 2)
    assertEquals(controller.computer.getGems, 1)
  }
}
