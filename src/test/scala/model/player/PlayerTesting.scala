package model.player

import model.board.PlayBoard
import model.board.side.Top
import model.card.unitcards.{MeleeCard, RangedCard}
import munit.FunSuite

/**
 * Test suite for the Player class.
 *
 * This suite verifies the complete functionality of the Player class, which represents
 * a game participant with their own deck, hand, board side, and resources (gems).
 *
 * Key areas tested include:
 * - Player initialization with various configurations
 * - Resource management (gems with validation)
 * - Card flow: Deck → Hand → Board
 * - Component isolation (each player has independent deck, hand, and board)
 * - Exception handling for invalid operations
 * - Edge cases (empty names, large values, special characters)
 * - State consistency across multiple operations
 *
 * The Player class serves as the main aggregator of game components, coordinating
 * between the player's deck, hand, and their side of the play board.
 */
class PlayerTesting extends FunSuite {

  /**
   * Verifies that a player can be created with a name and specific board side.
   *
   * Test setup: Creates a player with name "Juan" and a Top side.
   * Expected behavior:
   * - Player name is correctly stored
   * - Player's side is the exact instance provided (reference equality)
   */
  test("Player created with name and side") {
    val side = new Top()
    val player = new Player("Juan", side)

    assertEquals(player.getName, "Juan")
    assert(player.getSide eq side)
  }

  /**
   * Verifies that a player created without specifying a side gets a default PlayBoard.
   *
   * Test setup: Creates a player with only a name.
   * Expected behavior:
   * - Player name is correctly stored
   * - Player's side is automatically initialized as a PlayBoard instance
   */
  test("Player created with default side") {
    val player = new Player("Pepe")

    assertEquals(player.getName, "Pepe")
    assert(player.getSide.isInstanceOf[PlayBoard])
  }

  /**
   * Verifies that a new player starts with the default gem count of 100.
   *
   * Expected behavior: Initial gem count should be 100.
   *
   * Note: Gems likely represent a currency or resource used in gameplay,
   * possibly for purchasing cards or special abilities.
   */
  test("Player starts with 100 gems") {
    val player = new Player("Juan")
    assertEquals(player.getGems, 100)
  }

  /**
   * Verifies that a new player starts with an empty deck.
   *
   * Expected behavior: Player's deck should contain zero cards initially.
   *
   * Note: The deck must be populated separately, likely during game setup.
   */
  test("Player starts with empty deck") {
    val player = new Player("Juan")
    assertEquals(player.getDeck.getDeckCards.length, 0)
  }

  /**
   * Verifies that a new player starts with an empty hand.
   *
   * Expected behavior: Player's hand should contain zero cards initially.
   *
   * Note: Players draw cards from deck to hand during gameplay.
   */
  test("Player starts with empty hand") {
    val player = new Player("Juan")
    assertEquals(player.getHand.getHandCards.length, 0)
  }

  /**
   * Verifies that setGems successfully updates the player's gem count.
   *
   * Test setup: Player starts with 100 gems, then sets to 50.
   * Expected behavior: Gem count should be updated to 50.
   */
  test("Player setGems changes gems value") {
    val player = new Player("Juan")
    player.setGems(50)
    assertEquals(player.getGems, 50)
  }

  /**
   * Verifies that setGems with negative values clamps to 0 instead of going negative.
   *
   * Test setup: Attempts to set gems to -10.
   * Expected behavior: Gems should be set to 0 (preventing negative resources).
   *
   * Note: This is a defensive programming pattern to prevent invalid game states.
   */
  test("Player setGems with negative value sets gems to 0") {
    val player = new Player("Juan")
    player.setGems(-10)
    assertEquals(player.getGems, 0)
  }

  /**
   * Verifies that setGems can explicitly set gems to 0.
   *
   * Expected behavior: Player can have exactly 0 gems.
   */
  test("Player setGems with zero sets gems to 0") {
    val player = new Player("Juan")
    player.setGems(0)
    assertEquals(player.getGems, 0)
  }

  /**
   * Verifies that gems can be increased beyond the starting value.
   *
   * Test setup: Sets gems to 150 (50 more than the initial 100).
   * Expected behavior: Gem count should accept values higher than initial amount.
   *
   * Note: Players can earn gems during gameplay.
   */
  test("Player can increase gems") {
    val player = new Player("Juan")
    player.setGems(150)
    assertEquals(player.getGems, 150)
  }

  /**
   * Verifies that steal() draws a card from the player's deck to their hand.
   *
   * Test setup: Adds a card to the deck, then calls steal().
   * Expected behavior:
   * - Card moves from deck to hand
   * - Deck size decreases by 1
   * - Hand size increases by 1
   * - The specific card is now in the hand
   *
   * Note: "steal" is an interesting naming choice - might refer to drawing
   * cards from the deck (stealing from your own deck), or could be thematic.
   */
  test("Player steal draws card from deck to hand") {
    val player = new Player("Juan")
    val card = new MeleeCard("Warrior", 10)

    player.getDeck.getDeckCards += card
    player.steal()

    assertEquals(player.getHand.getHandCards.length, 1)
    assertEquals(player.getDeck.getDeckCards.length, 0)
    assert(player.getHand.getHandCards.contains(card))
  }

  /**
   * Verifies that attempting to steal from an empty deck throws an exception.
   *
   * Test setup: Calls steal() with no cards in deck.
   * Expected behavior: NoSuchElementException should be thrown.
   *
   * Note: This prevents drawing when no cards are available.
   */
  test("Player steal throws exception with empty deck") {
    val player = new Player("Juan")

    intercept[NoSuchElementException] {
      player.steal()
    }
  }

  /**
   * Verifies that play() removes a card from hand and places it on the board.
   *
   * Test setup: Adds a card to hand, then plays it.
   * Expected behavior:
   * - Card is removed from hand
   * - Card appears in the appropriate board zone (melee zone for MeleeCard)
   *
   * Note: The play method handles the complete card transition from hand to board.
   */
  test("Player play removes card from hand and adds to board") {
    val player = new Player("Juan")
    val card = new MeleeCard("Warrior", 10)

    player.getHand.placeCard(card)
    player.play(card)

    assertEquals(player.getHand.getHandCards.length, 0)
    assert(player.getSide.getMeleeZone.getCards.contains(card))
  }

  /**
   * Verifies that attempting to play a card not in hand throws an exception.
   *
   * Test setup: Attempts to play a card that was never added to the hand.
   * Expected behavior: NoSuchElementException should be thrown.
   *
   * Note: Validates that players can only play cards they actually have.
   */
  test("Player play throws exception when card not in hand") {
    val player = new Player("Juan")
    val card = new MeleeCard("Warrior", 10)
    intercept[NoSuchElementException] {
      player.play(card)
    }
  }

  /**
   * Verifies that players can be created with empty string names.
   *
   * Expected behavior: Empty name is accepted (no validation requirement).
   *
   * Note: Consider whether empty names should be allowed in production.
   */
  test("Player with empty name") {
    val player = new Player("")
    assertEquals(player.getName, "")
  }

  /**
   * Verifies that getDeck returns a consistent reference to the same deck instance.
   *
   * Test setup: Calls getDeck() twice.
   * Expected behavior: Both calls return the exact same object (reference equality).
   *
   * Note: Ensures deck is not recreated on each access.
   */
  test("Player getDeck returns same deck instance") {
    val player = new Player("Juan")
    val deck1 = player.getDeck
    val deck2 = player.getDeck
    assert(deck1 eq deck2)
  }

  /**
   * Verifies that getHand returns a consistent reference to the same hand instance.
   *
   * Test setup: Calls getHand() twice.
   * Expected behavior: Both calls return the exact same object (reference equality).
   *
   * Note: Ensures hand is not recreated on each access.
   */
  test("Player getHand returns same hand instance") {
    val player = new Player("Juan")
    val hand1 = player.getHand
    val hand2 = player.getHand
    assert(hand1 eq hand2)
  }

  /**
   * Verifies that the player's deck is accessible and properly initialized.
   *
   * Expected behavior:
   * - getDeck() returns a non-null deck
   * - The deck starts empty
   *
   * Note: Test name suggests checking for "cannot directly access" but actually
   * confirms the deck IS accessible. May need clarification.
   */
  test("Player cannot directly access deck cards") {
    val player = new Player("Juan")
    val deck = player.getDeck
    assert(deck != null)
    assertEquals(deck.getDeckCards.length, 0)
  }

  /**
   * Verifies that the player's name cannot be changed after creation.
   *
   * Expected behavior: Multiple calls to getName return the same value.
   *
   * Note: This test doesn't actually attempt to change the name (no setter tested).
   * It just confirms the getter returns consistent values.
   */
  test("Player name is immutable") {
    val player = new Player("Juan")
    val originalName = player.getName
    assertEquals(player.getName, originalName)
  }

  /**
   * Verifies that multiple steal operations correctly empty the deck into the hand.
   *
   * Test setup: Adds 3 cards to deck, then steals 3 times.
   * Expected behavior:
   * - Deck becomes empty (0 cards)
   * - Hand contains all 3 cards
   *
   * Note: Demonstrates the complete card flow from deck to hand.
   */
  test("Player steal multiple times empties deck") {
    val player = new Player("Juan")
    player.getDeck.getDeckCards += new MeleeCard("Card1", 5)
    player.getDeck.getDeckCards += new MeleeCard("Card2", 7)
    player.getDeck.getDeckCards += new MeleeCard("Card3", 9)

    player.steal()
    player.steal()
    player.steal()

    assertEquals(player.getDeck.getDeckCards.length, 0)
    assertEquals(player.getHand.getHandCards.length, 3)
  }

  /**
   * Verifies that multiple cards can be played sequentially from hand to board.
   *
   * Test setup: Places 3 cards in hand, then plays all 3.
   * Expected behavior:
   * - Hand becomes empty
   * - All 3 cards appear in the melee zone
   *
   * Note: Demonstrates typical gameplay flow of playing multiple cards per turn.
   */
  test("Player can play multiple cards from hand in sequence") {
    val player = new Player("Juan")
    val card1 = new MeleeCard("Card1", 5)
    val card2 = new MeleeCard("Card2", 7)
    val card3 = new MeleeCard("Card3", 9)

    player.getHand.placeCard(card1)
    player.getHand.placeCard(card2)
    player.getHand.placeCard(card3)

    player.play(card1)
    player.play(card2)
    player.play(card3)

    assertEquals(player.getHand.getHandCards.length, 0)
    assertEquals(player.getSide.getMeleeZone.getLength, 3)
  }

  /**
   * Verifies that extremely long player names are supported.
   *
   * Test setup: Creates a player with a 1000-character name.
   * Expected behavior: The full name is stored and retrieved correctly.
   *
   * Note: Tests robustness - no length limit is enforced.
   */
  test("Player with very long name") {
    val longName = "A" * 1000
    val player = new Player(longName)
    assertEquals(player.getName, longName)
  }

  /**
   * Verifies that player names can contain special characters.
   *
   * Test setup: Creates a player with accented characters, hyphens, underscores, and numbers.
   * Expected behavior: Special characters are preserved in the name.
   *
   * Note: Important for internationalization and flexible naming.
   */
  test("Player with special characters in name") {
    val player = new Player("José-María_123")
    assertEquals(player.getName, "José-María_123")
  }

  /**
   * Verifies that gems can be set to the maximum integer value.
   *
   * Test setup: Sets gems to Int.MaxValue (2,147,483,647).
   * Expected behavior: Large gem values are supported without overflow.
   *
   * Note: Tests boundary condition for resource management.
   */
  test("Player setGems with very large value") {
    val player = new Player("Juan")
    player.setGems(Int.MaxValue)
    assertEquals(player.getGems, Int.MaxValue)
  }

  /**
   * Verifies that a player's board side is properly initialized.
   *
   * Expected behavior:
   * - Side is not null
   * - Side is an instance of PlayBoard
   *
   * Note: Ensures the player has a valid playing surface.
   */
  test("Player has a board side that is initialized") {
    val player = new Player("Juan")
    assert(player.getSide != null)
    assert(player.getSide.isInstanceOf[PlayBoard])
  }

  /**
   * Verifies that all board zones start empty when a player is created.
   *
   * Expected behavior: All four zones (Melee, Ranged, Siege, Weather) have length 0.
   *
   * Note: Confirms clean initial state for gameplay.
   */
  test("Player side has empty zones on initialization") {
    val player = new Player("Juan")
    assertEquals(player.getSide.getMeleeZone.getLength, 0)
    assertEquals(player.getSide.getRangedZone.getLength, 0)
    assertEquals(player.getSide.getSiegeZone.getLength, 0)
    assertEquals(player.getSide.getWeatherZone.getLength, 0)
  }

  /**
   * Verifies that multiple players have completely independent decks.
   *
   * Test setup: Creates two players, adds a card to player1's deck.
   * Expected behavior:
   * - Player1's deck contains the card
   * - Player2's deck remains empty
   *
   * Note: Critical for multiplayer functionality - no shared state between players.
   */
  test("Multiple players have independent decks") {
    val player1 = new Player("Juan")
    val player2 = new Player("Pedro")

    player1.getDeck.getDeckCards += new MeleeCard("Card1", 5)

    assertEquals(player1.getDeck.getDeckCards.length, 1)
    assertEquals(player2.getDeck.getDeckCards.length, 0)
  }

  /**
   * Verifies that multiple players have completely independent hands.
   *
   * Test setup: Creates two players, adds a card to player1's hand.
   * Expected behavior:
   * - Player1's hand contains the card
   * - Player2's hand remains empty
   *
   * Note: Confirms player isolation - each player's hand is separate.
   */
  test("Multiple players have independent hands") {
    val player1 = new Player("Juan")
    val player2 = new Player("Pedro")

    player1.getHand.placeCard(new MeleeCard("Card1", 5))

    assertEquals(player1.getHand.getHandCards.length, 1)
    assertEquals(player2.getHand.getHandCards.length, 0)
  }
}