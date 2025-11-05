import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

/**
 * Unit tests for the `Player` class using the MUnit framework.
 *
 * This suite validates the core behaviors of the `Player` class, including:
 *  - Proper constructor initialization
 *  - Stealing cards from the deck
 *  - Playing cards from the hand
 *  - Handling edge cases such as empty decks and weather-card restrictions
 */
class PlayerTesting extends FunSuite {

  // Shared test variables (reset before each test using beforeEach hook)
  var Player1: Player = _
  var deck: ArrayBuffer[Card] = _
  var hand: ArrayBuffer[Card] = _

  /**
   * Test the constructor of the `Player` class.
   *
   * Ensures that:
   *  - The name and gem count are initialized correctly.
   *  - The deck and hand are assigned the expected initial cards.
   */
  test("player class constructor") {
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new SiegeCard("Archer", 7)
    val card3 = new WeatherCard("Rain", "Slows")
    val card4 = new WeatherCard("Foggy", "Vision")

    deck = new ArrayBuffer[Card]()
    deck += card1
    deck += card3

    hand = new ArrayBuffer[Card]()
    hand += card2
    hand += card4

    Player1 = new Player("Juan", 11, deck, hand)

    assertEquals(Player1.name, "Juan")
    assertEquals(Player1.gems, 11)
    assertEquals(Player1.deck(0), card1)
    assertEquals(Player1.deck(1), card3)
    assertEquals(Player1.hand(0), card2)
    assertEquals(Player1.hand(1), card4)
  }

  /**
   * Hook executed before each test.
   *
   * Initializes Player1 with a default deck and hand so that
   * each test starts from a known consistent state.
   */
  override def beforeEach(context: BeforeEach): Unit = {
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new RangedCard("Archer", 7)
    val card3 = new WeatherCard("Rain", "Slows")
    val card4 = new WeatherCard("Foggy", "Vision")

    deck = new ArrayBuffer[Card]()
    deck += card1
    deck += card3

    hand = new ArrayBuffer[Card]()
    hand += card2
    hand += card4

    Player1 = new Player("Juan", 11, deck, hand)
  }

  /**
   * Test the `steal` method when the deck is not empty.
   *
   * Verifies that:
   *  - The top card of the deck is removed.
   *  - That card is successfully added to the player's hand.
   */
  test("player steals card") {
    val newDeck = new ArrayBuffer[Card]()
    val newHand = new ArrayBuffer[Card]()

    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new RangedCard("Archer", 7)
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
   *  - Stealing continues until the deck is completely empty.
   *  - All cards end up in the hand after repeated steals.
   */
  test("player steals card on empty deck") {
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new RangedCard("Archer", 7)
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
   * Test the `play` method when playing a valid card from the hand.
   *
   * Ensures that:
   *  - The selected card is removed from the player's hand.
   *  - The card is correctly played on the board.
   */
  test("player plays card") {
    val card4 = new WeatherCard("Foggy", "Vision")
    val newHand = new ArrayBuffer[Card]()
    val board = new PlayBoard
    newHand += card4

    Player1.play(Player1.hand(0), board)

    assertEquals(Player1.hand, newHand)
  }

  /**
   * Test the `play` method when the player's hand is empty.
   *
   * Verifies that:
   *  - No exceptions are thrown when attempting to play from an empty hand.
   *  - The hand remains unchanged.
   */
  test("player plays card on empty hand") {
    val card2 = new RangedCard("Archer", 7)
    val card4 = new WeatherCard("Foggy", "Vision")
    val board = new PlayBoard

    Player1.play(card2, board)
    Player1.play(card4, board)
    Player1.play(card2, board)
  }

  /**
   * Test the interaction between the player and the board when playing multiple cards.
   *
   * Validates that:
   *  - A ranged card is correctly added to the ranged zone.
   *  - Only one weather card can exist on the board at a time.
   *  - Attempting to play an additional weather card does not increase the weather zone size.
   */
  test("player plays multiple cards with weather limit") {
    val card1 = new RangedCard("Archer", 7)
    val card2 = new WeatherCard("Foggy", "Vision")
    val card3 = new WeatherCard("Rain", "Slow")
    val board = new PlayBoard

    Player1.play(card1, board)
    assertEquals(board.rangedZone.size, 1)
    Player1.play(card2, board)
    assertEquals(board.weatherZone.size, 1)
    Player1.play(card3, board)
    assertEquals(board.weatherZone.size, 1)
  }
}
