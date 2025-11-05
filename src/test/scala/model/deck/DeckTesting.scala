package model.deck

import model.card.unitcards._
import model.deck.Deck
import munit.FunSuite

/**
 * Test suite for the Deck class.
 *
 * This suite verifies the core functionality of the Deck class, including:
 * - Deck initialization and empty state behavior
 * - Card stealing (removal) operations
 * - Exception handling for invalid operations
 * - Mutability and external access to deck contents
 *
 * The tests use MeleeCard instances as test fixtures, but the behavior
 * should be consistent across all card types.
 */
class DeckTesting extends FunSuite {

  /**
   * Verifies that a newly created Deck is empty.
   *
   * Expected behavior: A new Deck instance should contain zero cards.
   */
  test("Deck created empty") {
    val deck = new Deck()
    assertEquals(deck.getDeckCards.length, 0)
  }

  /**
   * Verifies that stealing a card from an empty deck throws an exception.
   *
   * Expected behavior: Calling stealCard() on an empty deck should throw
   * a NoSuchElementException since there are no cards to steal.
   */
  test("Deck stealCard throws exception when empty") {
    val deck = new Deck()
    intercept[NoSuchElementException] {
      deck.stealCard()
    }
  }

  /**
   * Verifies that stealCard removes and returns the first card in the deck.
   *
   * Test setup: Creates a deck with two cards (card1, card2) in order.
   * Expected behavior: 
   * - stealCard() returns card1 (the first card added)
   * - Deck size decreases from 2 to 1
   * - card1 is no longer in the deck
   */
  test("Deck stealCard removes first card") {
    val deck = new Deck()
    val card1 = new MeleeCard("Card1", 5)
    val card2 = new MeleeCard("Card2", 7)

    deck.getDeckCards += card1
    deck.getDeckCards += card2

    val stolen = deck.stealCard()
    assertEquals(stolen, card1)
    assertEquals(deck.getDeckCards.length, 1)
    assert(!deck.getDeckCards.contains(card1))
  }

  /**
   * Verifies that the card returned by stealCard has the correct properties.
   *
   * Test setup: Creates a deck with a single "Warrior" card with power 10.
   * Expected behavior: The stolen card should maintain its name property.
   */
  test("Deck stealCard returns correct card") {
    val deck = new Deck()
    val card = new MeleeCard("Warrior", 10)
    deck.getDeckCards += card

    val stolen = deck.stealCard()
    assertEquals(stolen.getName, "Warrior")
  }

  /**
   * Verifies that repeatedly stealing cards can completely empty a deck.
   *
   * Test setup: Creates a deck with two cards.
   * Expected behavior: After stealing both cards, the deck should be empty.
   */
  test("Deck can be emptied by stealing all cards") {
    val deck = new Deck()
    deck.getDeckCards += new MeleeCard("Card1", 5)
    deck.getDeckCards += new MeleeCard("Card2", 7)

    deck.stealCard()
    deck.stealCard()

    assertEquals(deck.getDeckCards.length, 0)
  }

  /**
   * Verifies that an exception is thrown when trying to steal from a newly emptied deck.
   *
   * Test setup: Creates a deck with one card, then steals it.
   * Expected behavior: The next stealCard() call should throw NoSuchElementException.
   */
  test("Deck throws exception after being emptied") {
    val deck = new Deck()
    deck.getDeckCards += new MeleeCard("Card1", 5)

    deck.stealCard()

    intercept[NoSuchElementException] {
      deck.stealCard()
    }
  }

  /**
   * Verifies that getDeckCards returns a mutable reference to the deck's collection.
   *
   * Test setup: Adds a card through the getDeckCards reference.
   * Expected behavior: The card should be successfully added to the deck.
   *
   * Note: This behavior exposes internal state and may be a design concern.
   */
  test("Deck getDeckCards returns mutable reference") {
    val deck = new Deck()
    val card = new MeleeCard("Warrior", 10)

    deck.getDeckCards += card

    assertEquals(deck.getDeckCards.length, 1)
    assert(deck.getDeckCards.contains(card))
  }

  /**
   * Verifies that stealing the only card in a deck leaves it empty.
   *
   * Test setup: Creates a deck with exactly one card.
   * Expected behavior: After stealCard(), the deck should contain zero cards.
   */
  test("Deck stealCard with single card empties deck") {
    val deck = new Deck()
    val card = new MeleeCard("Only", 5)
    deck.getDeckCards += card

    deck.stealCard()

    assertEquals(deck.getDeckCards.length, 0)
  }

  /**
   * Verifies that a deck can contain multiple cards with identical properties.
   *
   * Test setup: Adds two separate MeleeCard instances with the same name and power.
   * Expected behavior: Both cards should be added successfully (deck size = 2).
   *
   * Note: This tests object identity vs. equality - two distinct objects are allowed.
   */
  test("Deck can have duplicate cards") {
    val deck = new Deck()
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new MeleeCard("Warrior", 10)

    deck.getDeckCards += card1
    deck.getDeckCards += card2

    assertEquals(deck.getDeckCards.length, 2)
  }

  /**
   * Verifies that the collection returned by getDeckCards can be modified externally.
   *
   * Test setup: Obtains the deck's card collection and modifies it directly.
   * Expected behavior: External modifications should affect the deck's internal state.
   *
   * Note: This confirms the mutable reference behavior and potential encapsulation issue.
   */
  test("Deck getDeckCards can be modified externally") {
    val deck = new Deck()
    val originalLength = deck.getDeckCards.length

    deck.getDeckCards += new MeleeCard("Test", 5)

    assertEquals(deck.getDeckCards.length, originalLength + 1)
  }
}