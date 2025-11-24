package controller.constructor

import controller.state.{PlayerTurn, Start}
import controller.GameController
import model.board.side.{Bottom, Top}
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.{TCard, WeatherCard}
import munit.FunSuite

class ControllerTesting extends FunSuite {

  test("GameController initializes with Start state") {
    val controller = new GameController()

    assert(controller.getState.isInstanceOf[Start])
    assert(controller.player != null)
    assert(controller.computer != null)
    assert(controller.player.getSide.isInstanceOf[Top])
    assert(controller.computer.getSide.isInstanceOf[Bottom])
  }

  test("Start state transitions to PlayerTurn on start()") {
    val controller = new GameController()

    controller.start()

    assert(controller.getState.isInstanceOf[PlayerTurn])
  }

  test("handStrength calculates total power of unit cards in hand") {
    val controller = new GameController()

    val meleeCard = new MeleeCard("Warrior", 10)
    val rangedCard = new RangedCard("Archer", 6)
    val weatherCard = new WeatherCard("Rain")

    controller.player.getHand.placeCard(meleeCard)
    controller.player.getHand.placeCard(rangedCard)
    controller.player.getHand.placeCard(weatherCard)

    val strength = controller.handStrength(controller.player)

    assertEquals(strength, 16)
  }

  test("handStrength returns 0 for empty hand") {
    val controller = new GameController()

    val strength = controller.handStrength(controller.player)

    assertEquals(strength, 0)
  }

  test("handStrength returns 0 for hand with only weather cards") {
    val controller = new GameController()

    controller.player.getHand.placeCard(new WeatherCard("Rain"))
    controller.player.getHand.placeCard(new WeatherCard("Fog"))

    val strength = controller.handStrength(controller.player)

    assertEquals(strength, 0)
  }

  test("combatStrength calculates total power on board") {
    val controller = new GameController()

    val melee = new MeleeCard("Warrior", 10)
    val ranged = new RangedCard("Archer", 7)
    val siege = new SiegeCard("Catapult", 8)

    controller.player.getSide.playInMeleeZone(melee)
    controller.player.getSide.playInRangedZone(ranged)
    controller.player.getSide.playInSiegeZone(siege)

    val strength = controller.combatStrength(controller.player)

    assertEquals(strength, 25)
  }

  test("combatStrength returns 0 for empty board") {
    val controller = new GameController()

    val strength = controller.combatStrength(controller.player)

    assertEquals(strength, 0)
  }

  test("randomCard returns Some when hand is not empty") {
    val controller = new GameController()

    val card = new MeleeCard("Warrior", 10)
    controller.player.getHand.placeCard(card)

    val result = controller.randomCard(controller.player)

    assert(result.isDefined)
    assertEquals(result.get, card)
  }

  test("randomCard returns None when hand is empty") {
    val controller = new GameController()

    val result = controller.randomCard(controller.player)

    assert(result.isEmpty)
  }

  test("randomCard returns a card from hand with multiple cards") {
    val controller = new GameController()

    val card1 = new MeleeCard("Card1", 5)
    val card2 = new MeleeCard("Card2", 7)
    val card3 = new MeleeCard("Card3", 9)

    controller.player.getHand.placeCard(card1)
    controller.player.getHand.placeCard(card2)
    controller.player.getHand.placeCard(card3)

    val result = controller.randomCard(controller.player)

    assert(result.isDefined)
    val cards = List(card1, card2, card3)
    assert(cards.contains(result.get))
  }

  test("setState changes game state") {
    val controller = new GameController()
    val newState = new PlayerTurn()

    controller.setState(newState)

    assert(controller.getState eq newState)
  }

  test("Invalid transition from Start to play() does not crash") {
    val controller = new GameController()

    controller.play()

    assert(controller.getState.isInstanceOf[Start])
  }

  test("Invalid transition from Start to pass() does not crash") {
    val controller = new GameController()

    controller.pass()

    assert(controller.getState.isInstanceOf[Start])
  }

  test("Invalid transition from Start to end() does not crash") {
    val controller = new GameController()

    controller.end()

    assert(controller.getState.isInstanceOf[Start])
  }

  test("Player and computer independent strength") {
    val controller = new GameController()

    val playerCard = new MeleeCard("PlayerWarrior", 10)
    val computerCard = new MeleeCard("ComputerWarrior", 15)

    controller.player.getSide.playInMeleeZone(playerCard)
    controller.computer.getSide.playInMeleeZone(computerCard)

    val playerStrength = controller.combatStrength(controller.player)
    val computerStrength = controller.combatStrength(controller.computer)

    assertEquals(playerStrength, 10)
    assertEquals(computerStrength, 15)
  }

  test("combatStrength sums all three combat zones") {
    val controller = new GameController()

    controller.player.getSide.playInMeleeZone(new MeleeCard("M", 5))
    controller.player.getSide.playInRangedZone(new RangedCard("R", 7))
    controller.player.getSide.playInSiegeZone(new SiegeCard("S", 3))

    val strength = controller.combatStrength(controller.player)

    assertEquals(strength, 15)
  }

  test("handStrength handles wide power range") {
    val controller = new GameController()

    controller.player.getHand.placeCard(new MeleeCard("Weak", 1))
    controller.player.getHand.placeCard(new RangedCard("Strong", 100))
    controller.player.getHand.placeCard(new SiegeCard("VeryStrong", 999))

    val strength = controller.handStrength(controller.player)

    assertEquals(strength, 1100)
  }

  test("State transitions maintain observer flags after start()") {
    val controller = new GameController()

    controller.start()

    // After start, observer.isFirstTurn should be true (game begins)
    assert(controller.isFirstTurn)
    assert(!controller.playerPass)
    assert(!controller.computerPass)
  }
}
