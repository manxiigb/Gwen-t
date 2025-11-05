package model.hand

import model.board.PlayBoard
import model.card.WeatherCard
import model.card.unitcards._
import munit.FunSuite

/**
 * Test suite for the Hand class.
 *
 * This suite verifies the core functionality of the Hand class, which represents
 * a player's hand of cards in the game. Key areas tested include:
 * - Hand initialization and empty state
 * - Adding cards to the hand (placeCard)
 * - Playing cards from hand to board (playCard)
 * - Card removal and validation logic
 * - Support for multiple card types (Melee, Ranged, Siege, Weather)
 * - Exception handling for invalid operations
 * - Mutability and collection management
 *
 * The Hand class acts as an intermediary between the player's deck and the
 * game board, managing which cards are currently available to play.
 */
class HandTesting extends FunSuite{

  /**
   * Verifies that a newly created Hand is empty.
   *
   * Expected behavior: A new Hand instance should contain zero cards.
   */
  test("Hand created empty") {
    val hand = new Hand()
    assertEquals(hand.getHandCards.length, 0)
  }

  /**
   * Verifies that placeCard successfully adds a card to the hand.
   *
   * Test setup: Creates an empty hand and a MeleeCard.
   * Expected behavior: 
   * - Hand size increases to 1
   * - The hand contains the added card
   */
  test("Hand placeCard adds card to hand") {
    val hand = new Hand()
    val card = new MeleeCard("Warrior", 10)

    hand.placeCard(card)

    assertEquals(hand.getHandCards.length, 1)
    assert(hand.getHandCards.contains(card))
  }

  /**
   * Verifies that multiple cards can be added to the hand sequentially.
   *
   * Test setup: Adds two different card types to the hand.
   * Expected behavior: Hand size should equal the number of cards added (2).
   */
  test("Hand placeCard can add multiple cards") {
    val hand = new Hand()
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new RangedCard("Archer", 6)

    hand.placeCard(card1)
    hand.placeCard(card2)

    assertEquals(hand.getHandCards.length, 2)
  }

  /**
   * Verifies that playCard removes the card from the hand.
   *
   * Test setup: Places a card in hand, then plays it to the board.
   * Expected behavior: 
   * - Hand becomes empty (size = 0)
   * - The card is no longer in the hand
   */
  test("Hand playCard removes card from hand") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card = new MeleeCard("Warrior", 10)

    hand.placeCard(card)
    hand.playCard(card, board)

    assertEquals(hand.getHandCards.length, 0)
    assert(!hand.getHandCards.contains(card))
  }

  /**
   * Verifies that playCard transfers the card to the appropriate board zone.
   *
   * Test setup: Places a MeleeCard in hand and plays it.
   * Expected behavior: The card should appear in the board's melee zone.
   */
  test("Hand playCard adds card to board") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card = new MeleeCard("Warrior", 10)

    hand.placeCard(card)
    hand.playCard(card, board)

    assert(board.getMeleeZone.getCards.contains(card))
  }

  /**
   * Verifies that attempting to play a card not in hand throws an exception.
   *
   * Test setup: Tries to play a card that was never added to the hand.
   * Expected behavior: NoSuchElementException should be thrown.
   */
  test("Hand playCard throws exception when card not in hand") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card = new MeleeCard("Warrior", 10)

    intercept[NoSuchElementException] {
      hand.playCard(card, board)
    }
  }

  /**
   * Verifies that playing a card from an empty hand throws an exception.
   *
   * Test setup: Attempts to play a card without adding any cards to hand first.
   * Expected behavior: NoSuchElementException should be thrown.
   *
   * Note: This is essentially the same as the previous test but emphasizes
   * the empty hand scenario explicitly.
   */
  test("Hand playCard throws exception when hand is empty") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card = new MeleeCard("Warrior", 10)

    intercept[NoSuchElementException] {
      hand.playCard(card, board)
    }
  }

  /**
   * Verifies that playCard correctly handles different unit card types.
   *
   * Test setup: Adds Ranged and Siege cards, then plays both.
   * Expected behavior: 
   * - Both cards are removed from hand
   * - Each card appears in its corresponding board zone (Ranged/Siege)
   */
  test("Hand playCard works with different card types") {
    val hand = new Hand()
    val board = new PlayBoard()
    val ranged = new RangedCard("Archer", 6)
    val siege = new SiegeCard("Catapult", 8)

    hand.placeCard(ranged)
    hand.placeCard(siege)

    hand.playCard(ranged, board)
    hand.playCard(siege, board)

    assertEquals(hand.getHandCards.length, 0)
    assert(board.getRangedZone.getCards.contains(ranged))
    assert(board.getSiegeZone.getCards.contains(siege))
  }

  /**
   * Verifies that a card cannot be played twice from the same hand.
   *
   * Test setup: Places a card, plays it once, then attempts to play it again.
   * Expected behavior: 
   * - First playCard succeeds
   * - Second playCard throws NoSuchElementException (card no longer in hand)
   */
  test("Hand can play same card only once") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card = new MeleeCard("Warrior", 10)

    hand.placeCard(card)
    hand.playCard(card, board)

    intercept[NoSuchElementException] {
      hand.playCard(card, board)
    }
  }

  /**
   * Verifies that getHandCards returns a mutable reference to the hand's collection.
   *
   * Test setup: Directly modifies the collection returned by getHandCards.
   * Expected behavior: The card should be added to the hand.
   *
   * Note: This exposes internal state and may be a design concern similar
   * to the Deck class. Consider returning an immutable view instead.
   */
  test("Hand getHandCards returns mutable reference") {
    val hand = new Hand()
    val card = new MeleeCard("Warrior", 10)

    hand.getHandCards += card

    assertEquals(hand.getHandCards.length, 1)
  }

  /**
   * Verifies that playCard only removes the specified card when multiple exist.
   *
   * Test setup: Adds two different cards to hand, plays only one.
   * Expected behavior: 
   * - Hand size decreases from 2 to 1
   * - Only the played card is removed
   * - The unplayed card remains in hand
   */
  test("Hand playCard with multiple cards removes only specified card") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new MeleeCard("Knight", 8)

    hand.placeCard(card1)
    hand.placeCard(card2)

    hand.playCard(card1, board)

    assertEquals(hand.getHandCards.length, 1)
    assert(hand.getHandCards.contains(card2))
    assert(!hand.getHandCards.contains(card1))
  }

  /**
   * Verifies that a hand can contain multiple cards with identical properties.
   *
   * Test setup: Adds two separate card instances with the same name and power.
   * Expected behavior: Both cards should be stored (hand size = 2).
   *
   * Note: Tests object identity vs. value equality - duplicates are allowed
   * because they are distinct object references.
   */
  test("Hand can contain duplicate named cards") {
    val hand = new Hand()
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new MeleeCard("Warrior", 10)

    hand.placeCard(card1)
    hand.placeCard(card2)

    assertEquals(hand.getHandCards.length, 2)
  }

  /**
   * Verifies that playCard validates card existence before attempting removal.
   *
   * Test setup: Adds card1 to hand, then attempts to play card2 (not in hand).
   * Expected behavior: 
   * - Exception is thrown for card2
   * - Hand remains unchanged (still contains card1)
   * - No side effects occur from the failed operation
   */
  test("Hand playCard checks card exists before removing") {
    val hand = new Hand()
    val board = new PlayBoard()
    val card1 = new MeleeCard("InHand", 10)
    val card2 = new MeleeCard("NotInHand", 8)

    hand.placeCard(card1)

    intercept[NoSuchElementException] {
      hand.playCard(card2, board)
    }

    assertEquals(hand.getHandCards.length, 1)
    assert(hand.getHandCards.contains(card1))
  }

  /**
   * Verifies that weather cards can be played from hand to board.
   *
   * Test setup: Places a WeatherCard in hand and plays it.
   * Expected behavior: 
   * - Card is removed from hand
   * - Card appears in the board's weather zone
   *
   * Note: Weather cards are handled differently from unit cards as they
   * affect multiple zones rather than occupying a single combat zone.
   */
  test("Hand playCard with weather card works correctly") {
    val hand = new Hand()
    val board = new PlayBoard()
    val weather = new WeatherCard("Frost", "Escarcha Mordiente")

    hand.placeCard(weather)
    hand.playCard(weather, board)

    assertEquals(hand.getHandCards.length, 0)
    assert(board.getWeatherZone.getCards.contains(weather))
  }

  /**
   * Verifies that a hand can hold a mixture of all available card types.
   *
   * Test setup: Adds Melee, Ranged, Siege, and Weather cards to hand.
   * Expected behavior: All 4 cards should be stored successfully.
   *
   * Note: Demonstrates that the Hand class is polymorphic and can manage
   * any card type that implements the card interface/hierarchy.
   */
  test("Hand can hold mix of different card types") {
    val hand = new Hand()
    val melee = new MeleeCard("Warrior", 10)
    val ranged = new RangedCard("Archer", 6)
    val siege = new SiegeCard("Catapult", 8)
    val weather = new WeatherCard("Rain")

    hand.placeCard(melee)
    hand.placeCard(ranged)
    hand.placeCard(siege)
    hand.placeCard(weather)

    assertEquals(hand.getHandCards.length, 4)
  }
}