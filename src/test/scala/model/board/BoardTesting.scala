package model.board

import model.board.side.{Bottom, Top}
import model.card.WeatherCard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.player.Player
import munit.FunSuite

/**
 * Test suite for verifying the correct behavior of the PlayBoard, Player, and different card types.
 *
 * This class uses the MUnit testing framework to ensure that:
 *  - Different card types (Melee, Ranged, Siege, Weather) are placed correctly in their corresponding zones.
 *  - Players can only play cards on their own side of the board.
 *  - The top and bottom sides of the board are independent from each other.
 *  - The board correctly tracks all cards in each combat zone.
 */
class BoardTesting extends FunSuite {

  /**
   * Test: Playing a MeleeCard correctly adds it to the MeleeZone
   *
   * PURPOSE: Validates that melee cards are correctly routed to the melee zone
   * when played on the board.
   *
   * BEHAVIOR:
   * - When a MeleeCard's play() method is called with a board
   * - The card should be added to the board's MeleeZone
   * - The card should be findable in the MeleeZone's card collection
   *
   * SETUP:
   * - Create a new PlayBoard
   * - Create a MeleeCard named "Swordsman" with 5 power
   * - Call play(board) on the card
   *
   * EXPECTED RESULTS:
   * - The MeleeZone contains the played card
   * - The card can be found using getMeleeZone.getCards
   *
   * WHY THIS MATTERS:
   * This is a fundamental test that validates the card placement system works
   * correctly for the most basic case: placing a single melee card on the board.
   */
  test("Playing a MeleeCard") {
    val board = new PlayBoard
    val meleeCard = new MeleeCard("Swordsman", 5)
    meleeCard.play(board)
    assert(board.getMeleeZone.getCards.contains(meleeCard))
  }

  /**
   * Test: Playing a RangedCard correctly adds it to the RangedZone
   *
   * PURPOSE: Validates that ranged cards are correctly routed to the ranged zone
   * when played on the board.
   *
   * BEHAVIOR:
   * - When a RangedCard's play() method is called with a board
   * - The card should be added to the board's RangedZone
   * - The card should be findable in the RangedZone's card collection
   *
   * SETUP:
   * - Create a new PlayBoard
   * - Create a RangedCard named "Archer" with 4 power
   * - Call play(board) on the card
   *
   * EXPECTED RESULTS:
   * - The RangedZone contains the played card
   * - The card can be found using getRangedZone.getCards
   *
   * WHY THIS MATTERS:
   * Validates that the card routing system correctly distinguishes between
   * different card types and places them in their appropriate zones.
   */
  test("Playing a RangedCard") {
    val board = new PlayBoard
    val rangedCard = new RangedCard("Archer", 4)
    rangedCard.play(board)
    assert(board.getRangedZone.getCards.contains(rangedCard))
  }

  /**
   * Test: Playing a SiegeCard correctly adds it to the SiegeZone
   *
   * PURPOSE: Validates that siege cards are correctly routed to the siege zone
   * when played on the board.
   *
   * BEHAVIOR:
   * - When a SiegeCard's play() method is called with a board
   * - The card should be added to the board's SiegeZone
   * - The card should be findable in the SiegeZone's card collection
   *
   * SETUP:
   * - Create a new PlayBoard
   * - Create a SiegeCard named "Catapult" with 6 power
   * - Call play(board) on the card
   *
   * EXPECTED RESULTS:
   * - The SiegeZone contains the played card
   * - The card can be found using getSiegeZone.getCards
   *
   * WHY THIS MATTERS:
   * Completes the validation that all three combat card types (Melee, Ranged, Siege)
   * are correctly routed to their respective zones.
   */
  test("Playing a SiegeCard") {
    val board = new PlayBoard
    val siegeCard = new SiegeCard("Catapult", 6)
    siegeCard.play(board)
    assert(board.getSiegeZone.getCards.contains(siegeCard))
  }

  /**
   * Test: Playing a WeatherCard correctly adds it to the WeatherZone
   *
   * PURPOSE: Validates that weather cards are correctly routed to the weather zone
   * when played on the board.
   *
   * BEHAVIOR:
   * - When a WeatherCard's play() method is called with a board
   * - The card should be added to the board's WeatherZone
   * - The card should be findable in the WeatherZone's card collection
   *
   * IMPORTANT RULE:
   * The WeatherZone should only hold ONE WeatherCard at a time. When a new
   * weather card is played, it replaces the previous weather card.
   *
   * SETUP:
   * - Create a new PlayBoard
   * - Create a WeatherCard named "Rain"
   * - Call play(board) on the card
   *
   * EXPECTED RESULTS:
   * - The WeatherZone contains the played card
   * - The card can be found using getWeatherZone.getCards
   *
   * WHY THIS MATTERS:
   * Weather cards work differently from combat cards - they affect the entire
   * board and only one can be active at a time. This test validates the
   * special routing for weather cards.
   */
  test("Playing a WeatherCard") {
    val board = new PlayBoard
    val weatherCard = new WeatherCard("Rain")
    weatherCard.play(board)
    assert(board.getWeatherZone.getCards.contains(weatherCard))
  }
  
  /**
   * Test: Playing multiple cards of different types
   *
   * PURPOSE: Validates that the board can handle multiple cards being played
   * across different zones simultaneously.
   *
   * BEHAVIOR:
   * - Multiple cards of different types can be played to the same board
   * - Each card type goes to its correct zone
   * - Zone lengths (card counts) are tracked correctly
   * - Cards don't interfere with other zones
   *
   * GAME SCENARIO:
   * Simulates a typical game situation where a player plays multiple cards
   * in a single turn or across multiple turns.
   *
   * SETUP:
   * - Create a new PlayBoard
   * - Create multiple cards:
   *   • Swordsman (Melee, 5 power)
   *   • Archer (Ranged, 4 power)
   *   • Knight (Melee, 6 power)
   *   • Rain (Weather)
   * - Play all cards in sequence
   *
   * EXPECTED RESULTS:
   * - MeleeZone: 2 cards (Swordsman, Knight)
   * - RangedZone: 1 card (Archer)
   * - SiegeZone: 0 cards (none played)
   * - WeatherZone: 1 card (Rain)
   *
   * WHY THIS MATTERS:
   * Real games involve playing many cards across different zones. This test
   * validates that the board correctly handles complex multi-zone scenarios
   * and accurately tracks card counts in each zone.
   */
  test("Playing multiple cards") {
    val board = new PlayBoard
    val melee = new MeleeCard("Swordsman", 5)
    val ranged = new RangedCard("Archer", 4)
    val melee2 = new MeleeCard("Knight", 6)
    val weather = new WeatherCard("Rain")

    melee.play(board)
    ranged.play(board)
    melee2.play(board)
    weather.play(board)

    assertEquals(board.getMeleeZone.getLength, 2)
    assertEquals(board.getRangedZone.getLength, 1)
    assertEquals(board.getSiegeZone.getLength, 0)
    assertEquals(board.getWeatherZone.getLength, 1)
  }

  /**
   * Test: Player can only play cards on their own side
   *
   * PURPOSE: Validates that the player system correctly enforces side ownership.
   * Players should not be able to place cards on their opponent's side.
   *
   * BEHAVIOR:
   * - Each player is assigned a side (Top or Bottom)
   * - When a player plays a card, it appears only on their side
   * - The opponent's side remains unaffected
   * - Cards are not duplicated or shared between sides
   *
   * SECURITY IMPLICATION:
   * This test validates a critical game rule enforcement: players cannot
   * cheat by placing cards on their opponent's side or affecting zones
   * they don't control.
   *
   * SETUP:
   * Step 1: Create two players
   *   • Player1 "Juan" with Top side
   *   • Player2 "Pedro" with Bottom side
   *
   * Step 2: Give Player1 a card
   *   • Warrior (Melee, 10 power) added to Player1's hand
   *
   * Step 3: Player1 plays the card
   *
   * EXPECTED RESULTS:
   * Player1's side (Top):
   *   - MeleeZone length: 1
   *   - Contains the Warrior card
   *
   * Player2's side (Bottom):
   *   - MeleeZone length: 0
   *   - Does NOT contain the Warrior card
   *
   * WHY THIS MATTERS:
   * This is a fundamental game rule: each player controls only their own
   * side of the board. This test ensures the system enforces this boundary
   * and prevents cross-contamination between player sides.
   */
  test("player1 plays card only on their own side") {
    val player1 = new Player("Juan", new Top())
    val player2 = new Player("Pedro", new Bottom())

    val card = new MeleeCard("Warrior", 10)
    player1.getHand.getHandCards += card

    player1.play(card)

    assertEquals(player1.getSide.getMeleeZone.getLength, 1)
    assert(player1.getSide.getMeleeZone.getCards.contains(card))

    assertEquals(player2.getSide.getMeleeZone.getLength, 0)
    assert(!player2.getSide.getMeleeZone.getCards.contains(card))
  }

  /**
   * Test: Both players can play cards on their own sides independently
   *
   * PURPOSE: Validates that two players can simultaneously use the board
   * without interfering with each other's zones.
   *
   * BEHAVIOR:
   * - Player1 can play cards on Top side
   * - Player2 can play cards on Bottom side
   * - Each player's cards appear only on their own side
   * - Sides remain completely isolated from each other
   * - Different card types can be played to different sides
   *
   * GAME SCENARIO:
   * Simulates a real two-player game where both players are actively
   * playing cards to their respective sides of the board.
   *
   * SETUP:
   * Step 1: Create two players
   *   • Player1 "Juan" with Top side
   *   • Player2 "Pedro" with Bottom side
   *
   * Step 2: Give each player a different card
   *   • Player1 gets Warrior (Melee, 10 power)
   *   • Player2 gets Catapult (Siege, 8 power)
   *
   * Step 3: Both players play their cards
   *
   * EXPECTED RESULTS:
   * Player1's side (Top):
   *   - MeleeZone: 1 card (Warrior)
   *   - SiegeZone: 0 cards
   *   - Does NOT contain Player2's Catapult
   *
   * Player2's side (Bottom):
   *   - MeleeZone: 0 cards
   *   - SiegeZone: 1 card (Catapult)
   *   - Does NOT contain Player1's Warrior
   *
   * CROSS-VALIDATION:
   * - Player1's SiegeZone does NOT contain Catapult
   * - Player2's MeleeZone does NOT contain Warrior
   *
   * WHY THIS MATTERS:
   * This test validates the core multiplayer functionality: two players
   * can play simultaneously without their actions affecting each other's
   * board state. This is essential for a fair, functional two-player game.
   */
  test("both players play cards on their own sides") {
    val player1 = new Player("Juan", new Top())
    val player2 = new Player("Pedro", new Bottom())

    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new SiegeCard("Catapult", 8)

    player1.getHand.getHandCards += card1
    player2.getHand.getHandCards += card2

    player1.play(card1)
    player2.play(card2)

    assertEquals(player1.getSide.getMeleeZone.getLength, 1)
    assertEquals(player1.getSide.getSiegeZone.getLength, 0)
    assert(player1.getSide.getMeleeZone.getCards.contains(card1))

    assertEquals(player2.getSide.getMeleeZone.getLength, 0)
    assertEquals(player2.getSide.getSiegeZone.getLength, 1)
    assert(player2.getSide.getSiegeZone.getCards.contains(card2))

    assert(!player1.getSide.getSiegeZone.getCards.contains(card2))
    assert(!player2.getSide.getMeleeZone.getCards.contains(card1))
  }

  /**
   * Test: Top and Bottom sides are completely independent objects
   *
   * PURPOSE: Validates that Top and Bottom sides are separate object instances,
   * not shared references. This ensures complete isolation between players.
   *
   * BEHAVIOR:
   * - Top side and Bottom side are different objects in memory
   * - Playing a card on one side does not affect the other side
   * - Each side maintains its own independent state
   * - Same card types can exist on both sides without conflict
   *
   * TECHNICAL VALIDATION:
   * This test validates proper object-oriented design: each player gets
   * their own Side instance, not a shared reference that could cause
   * unintended side effects.
   *
   * SETUP:
   * Step 1: Create two players with different sides
   *   • Juan with Top side
   *   • Pedro with Bottom side
   *
   * Step 2: Verify sides are different objects
   *
   * Step 3: Give each player a RangedCard with different names
   *   • Juan gets Archer (7 power)
   *   • Pedro gets Hunter (6 power)
   *
   * Step 4: Both players play their cards
   *
   * EXPECTED RESULTS:
   * Object Independence:
   *   - topPlayer.getSide != bottomPlayer.getSide (different objects)
   *
   * Juan's side (Top):
   *   - RangedZone: 1 card
   *   - Contains: Archer
   *   - Does NOT contain: Hunter
   *
   * Pedro's side (Bottom):
   *   - RangedZone: 1 card
   *   - Contains: Hunter
   *   - Does NOT contain: Archer
   *
   * WHY THIS MATTERS:
   * If both players shared the same Side object (a common programming bug),
   * their cards would mix together causing game-breaking issues. This test
   * catches that error by verifying object independence.
   */
  test("Top and Bottom sides are independent") {
    val topPlayer = new Player("Juan", new Top())
    val bottomPlayer = new Player("Pedro", new Bottom())

    assert(topPlayer.getSide != bottomPlayer.getSide)

    val topCard = new RangedCard("Archer", 7)
    val bottomCard = new RangedCard("Hunter", 6)

    topPlayer.getHand.getHandCards += topCard
    bottomPlayer.getHand.getHandCards += bottomCard

    topPlayer.play(topCard)
    bottomPlayer.play(bottomCard)

    assertEquals(topPlayer.getSide.getRangedZone.getLength, 1)
    assertEquals(bottomPlayer.getSide.getRangedZone.getLength, 1)

    assert(topPlayer.getSide.getRangedZone.getCards.contains(topCard))
    assert(!topPlayer.getSide.getRangedZone.getCards.contains(bottomCard))

    assert(bottomPlayer.getSide.getRangedZone.getCards.contains(bottomCard))
    assert(!bottomPlayer.getSide.getRangedZone.getCards.contains(topCard))
  }
  
  /**
   * Test: getAllCombatCards returns only cards from player's own side
   *
   * PURPOSE: Validates that the getAllCombatCards method correctly retrieves
   * all combat cards (Melee, Ranged, Siege) from a specific player's side,
   * excluding weather cards and opponent's cards.
   *
   * BEHAVIOR:
   * - getAllCombatCards returns cards from all three combat zones
   * - Only cards from the player's own side are included
   * - Cards from the opponent's side are NOT included
   * - Weather cards are NOT included (they're not combat cards)
   * - The method aggregates across Melee, Ranged, and Siege zones
   *
   * USE CASE:
   * This method is commonly used for:
   * - Calculating total board power
   * - Applying effects to all combat units
   * - Determining win conditions
   * - Displaying board state to players
   *
   * SETUP:
   * Step 1: Create two players
   *   • Player1 "Juan" with Top side
   *   • Player2 "Pedro" with Bottom side
   *
   * Step 2: Distribute cards to players
   *   • Player1 gets: Warrior (Melee, 10), Archer (Ranged, 7)
   *   • Player2 gets: Catapult (Siege, 8)
   *
   * Step 3: All players play their cards
   *
   * Step 4: Retrieve combat cards from each player's side
   *
   * EXPECTED RESULTS:
   * Player1's combat cards:
   *   - Total count: 2
   *   - Contains: Warrior ✓
   *   - Contains: Archer ✓
   *   - Does NOT contain: Catapult ✗
   *
   * Player2's combat cards:
   *   - Total count: 1
   *   - Contains: Catapult ✓
   *   - Does NOT contain: Warrior ✗
   *   - Does NOT contain: Archer ✗
   *
   * WHY THIS MATTERS:
   * getAllCombatCards is a critical method for game logic that needs to
   * process all of a player's units at once. This test ensures it correctly
   * filters by player ownership and card type, preventing bugs where
   * opponent's cards might be incorrectly included in calculations.
   */
  test("getAllCombatCards returns only cards from player's own side") {
    val player1 = new Player("Juan", new Top())
    val player2 = new Player("Pedro", new Bottom())

    val meleeCard1 = new MeleeCard("Warrior", 10)
    val rangedCard1 = new RangedCard("Archer", 7)
    val siegeCard2 = new SiegeCard("Catapult", 8)

    player1.getHand.getHandCards += meleeCard1
    player1.getHand.getHandCards += rangedCard1
    player2.getHand.getHandCards += siegeCard2

    player1.play(meleeCard1)
    player1.play(rangedCard1)
    player2.play(siegeCard2)

    val player1Cards = player1.getSide.getAllCombatCards
    val player2Cards = player2.getSide.getAllCombatCards

    assertEquals(player1Cards.length, 2)
    assert(player1Cards.contains(meleeCard1))
    assert(player1Cards.contains(rangedCard1))
    assert(!player1Cards.contains(siegeCard2))

    assertEquals(player2Cards.length, 1)
    assert(player2Cards.contains(siegeCard2))
    assert(!player2Cards.contains(meleeCard1))
    assert(!player2Cards.contains(rangedCard1))
  }
}