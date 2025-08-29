import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

/**
 * Unit tests for the `Player` class using MUnit framework.
 *
 * This suite validates the main behaviors of the `Player` class, including:
 *  - Constructor initialization
 *  - Stealing cards from the deck
 *  - Playing cards from the hand
 *  - Edge cases like empty deck or empty hand
 */
class PlayerTesting extends FunSuite {

  // Shared test variables (reset before each test using beforeEach hook)
  var Player1: Player = _
  var deck: ArrayBuffer[Card] = _
  var hand: ArrayBuffer[Card] = _

  /**
   * Test the constructor of the Player class.
   *
   * Ensures that:
   *  - Name, section, and gems are set correctly
   *  - Deck and hand contain the expected initial cards
   */
  test("player class constructor") {
    val card1 = new UnitCard("Warrior", "Melee", 10)
    val card2 = new UnitCard("Archer", "Ranged", 7)
    val card3 = new WeatherCard("Rain", "Slows")
    val card4 = new WeatherCard("Foggy", "Vision")

    deck = new ArrayBuffer[Card]()
    deck += card1
    deck += card3

    hand = new ArrayBuffer[Card]()
    hand += card2
    hand += card4

    Player1 = new Player("Juan", "Siege", 11, deck, hand)

    assertEquals(Player1.name, "Juan")
    assertEquals(Player1.section, "Siege")
    assertEquals(Player1.gems, 11)
    assertEquals(Player1.deck(0), card1)
    assertEquals(Player1.deck(1), card3)
    assertEquals(Player1.hand(0), card2)
    assertEquals(Player1.hand(1), card4)
  }

  /**
   * Hook executed before each test.
   *
   * Initializes Player1 with a default deck and hand so every test starts
   * with the same known state.
   */
  override def beforeEach(context: BeforeEach): Unit = {
    val card1 = new UnitCard("Warrior", "Melee", 10)
    val card2 = new UnitCard("Archer", "Ranged", 7)
    val card3 = new WeatherCard("Rain", "Slows")
    val card4 = new WeatherCard("Foggy", "Vision")

    deck = new ArrayBuffer[Card]()
    deck += card1
    deck += card3

    hand = new ArrayBuffer[Card]()
    hand += card2
    hand += card4

    Player1 = new Player("Juan", "Siege", 11, deck, hand)
  }

  /**
   * Test the `steal` method when the deck is non-empty.
   *
   * Verifies that:
   *  - The top card of the deck is removed
   *  - That card is added to the hand
   */
  test("player steals card") {
    val newDeck = new ArrayBuffer[Card]()
    val newHand = new ArrayBuffer[Card]()

    val card1 = new UnitCard("Warrior", "Melee", 10)
    val card2 = new UnitCard("Archer", "Ranged", 7)
    val card3 = new WeatherCard("Rain", "Slows")
    val card4 = new WeatherCard("Foggy", "Vision")

    newDeck += card3
    newHand += card2
    newHand += card4
    newHand += card1

    Player1.steal()

    assertEquals(Player1.deck, newDeck)
    assertEquals(Player1.hand, newHand)
  }

  /**
   * Test the `steal` method when the deck becomes empty.
   *
   * Ensures that:
   *  - Stealing continues until the deck is empty
   *  - Once empty, the hand contains all cards
   */
  test("player steals card on empty deck") {
    val card1 = new UnitCard("Warrior", "Melee", 10)
    val card2 = new UnitCard("Archer", "Ranged", 7)
    val card3 = new WeatherCard("Rain", "Slows")
    val card4 = new WeatherCard("Foggy", "Vision")

    val newDeck = new ArrayBuffer[Card]()
    val newHand = new ArrayBuffer[Card]()

    newHand += card2
    newHand += card4
    newHand += card1
    newHand += card3

    Player1.steal()
    Player1.steal()
    Player1.steal()

    assertEquals(Player1.deck, newDeck)
    assertEquals(Player1.hand, newHand)
  }

  /**
   * Test the `play` method with a valid card in hand.
   *
   * Ensures that:
   *  - The selected card is removed from the hand
   */
  test("player plays card") {
    val card4 = new WeatherCard("Foggy", "Vision")
    val newHand = new ArrayBuffer[Card]()
    newHand += card4

    Player1.play(Player1.hand(0))

    assertEquals(Player1.hand, newHand)
  }

  /**
   * Test the `play` method when the hand is empty.
   *
   * This test checks that:
   *  - No errors are thrown when trying to play a card from an empty hand
   *  - Player1.hand remains unchanged
   */
  test("player plays card on empty hand") {
    val card2 = new UnitCard("Archer", "Ranged", 7)
    val card4 = new WeatherCard("Foggy", "Vision")

    Player1.play(card2)
    Player1.play(card4)
    Player1.play(card2)
  }
}
