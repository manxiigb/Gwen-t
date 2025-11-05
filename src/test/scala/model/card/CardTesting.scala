package model.card

import model.card.WeatherCard
import model.card.unitcards._
import model.board.PlayBoard
import munit.FunSuite

/**
 *
 * Comprehensive test suite for validating card creation, properties, behavior,
 * and interactions within the card game system.
 *
 * This test suite validates:
 *  - Card constructor behavior and default parameters
 *  - Card property getters and setters
 *  - Card equality and string representation
 *  - Card placement in correct board zones
 *  - Zone isolation (cards only go to their designated zone)
 *  - Ability system integration
 *
 * CARD TYPE HIERARCHY:
 * -------------------
 * AbstractCard (base class)
 * ├── UnitCard (abstract)
 * │   ├── MeleeCard    → MeleeZone
 * │   ├── RangedCard   → RangedZone
 * │   └── SiegeCard    → SiegeZone
 * └── WeatherCard      → WeatherZone
 *
 * CARD PROPERTIES:
 * ---------------
 * All Cards:
 *   - name: String (identifier)
 *   - ability: String (special effect, optional)
 *
 * Unit Cards (Melee/Ranged/Siege):
 *   - power: Int (current power value)
 *   - originalPower: Int (initial power, immutable)
 *
 * Weather Cards:
 *   - No power values (only effects)
 *
 * DEFAULT VALUES:
 * --------------
 * - MeleeCard: power = 10, ability = ""
 * - RangedCard: power = 6, ability = ""
 * - SiegeCard: power = 3, ability = ""
 * - WeatherCard: ability = ""
 *
 */
class CardTesting extends FunSuite {
  /**
   * Test: MeleeCard created with all parameters
   *
   * PURPOSE: Validates that MeleeCard constructor correctly accepts and stores
   * all three parameters: name, power, and ability.
   *
   * BEHAVIOR:
   * - Constructor accepts: name (String), power (Int), ability (String)
   * - All parameters are correctly stored and retrievable
   * - No default values are used when all parameters are provided
   *
   * SETUP:
   * - Create MeleeCard with explicit values:
   *   • Name: "Warrior"
   *   • Power: 10
   *   • Ability: "Refuerzo Moral"
   *
   * EXPECTED RESULTS:
   * - getName returns "Warrior"
   * - getPower returns 10
   * - getAbility returns "Refuerzo Moral"
   *
   * WHY THIS MATTERS:
   * Validates the full constructor works correctly, which is essential
   * for creating cards with special abilities during gameplay.
   */
  test("MeleeCard created with all parameters") {
    val card = new MeleeCard("Warrior", 10, "Refuerzo Moral")
    assertEquals(card.getName, "Warrior")
    assertEquals(card.getPower, 10)
    assertEquals(card.getAbility, "Refuerzo Moral")
  }

  /**
   * Test: MeleeCard created with default ability
   *
   * PURPOSE: Validates that MeleeCard has a default ability parameter
   * that resolves to an empty string when not provided.
   *
   * BEHAVIOR:
   * - Constructor accepts: name, power
   * - Ability defaults to empty string ""
   * - Name and power are correctly stored
   *
   * CONSTRUCTOR SIGNATURE:
   * new MeleeCard(name: String, power: Int, ability: String = "")
   *
   * SETUP:
   * - Create MeleeCard without ability parameter:
   *   • Name: "Warrior"
   *   • Power: 10
   *   • Ability: (default)
   *
   * EXPECTED RESULTS:
   * - getAbility returns "" (empty string)
   *
   * WHY THIS MATTERS:
   * Most cards don't have special abilities. The default parameter
   * allows cleaner code when creating standard units without abilities.
   */
  test("MeleeCard created with default ability") {
    val card = new MeleeCard("Warrior", 10)
    assertEquals(card.getAbility, "")
  }

  /**
   * Test: MeleeCard created with default power and ability
   *
   * PURPOSE: Validates that MeleeCard has default values for both
   * power and ability parameters.
   *
   * BEHAVIOR:
   * - Constructor accepts: name only
   * - Power defaults to 10 (standard melee unit power)
   * - Ability defaults to empty string ""
   *
   * CONSTRUCTOR SIGNATURE:
   * new MeleeCard(name: String, power: Int = 10, ability: String = "")
   *
   * SETUP:
   * - Create MeleeCard with only name:
   *   • Name: "Warrior"
   *   • Power: (default)
   *   • Ability: (default)
   *
   * EXPECTED RESULTS:
   * - getPower returns 10 (default melee power)
   * - getAbility returns "" (default no ability)
   *
   * WHY THIS MATTERS:
   * Allows rapid prototyping and testing with minimal card configuration.
   * Useful for creating standard units quickly during development.
   */
  test("MeleeCard created with default power and ability") {
    val card = new MeleeCard("Warrior")
    assertEquals(card.getPower, 10)
    assertEquals(card.getAbility, "")
  }
  /**
   * Test: RangedCard created with all parameters
   *
   * PURPOSE: Validates that RangedCard constructor correctly accepts and stores
   * all three parameters: name, power, and ability.
   *
   * BEHAVIOR:
   * - Constructor accepts: name (String), power (Int), ability (String)
   * - All parameters are correctly stored and retrievable
   *
   * SETUP:
   * - Create RangedCard with explicit values:
   *   • Name: "Archer"
   *   • Power: 6
   *   • Ability: "Vínculo Estrecho"
   *
   * EXPECTED RESULTS:
   * - getName returns "Archer"
   * - getPower returns 6
   * - getAbility returns "Vínculo Estrecho"
   *
   * WHY THIS MATTERS:
   * Validates the full constructor for ranged units, ensuring they can
   * be created with custom abilities for strategic gameplay.
   */
  test("RangedCard created with all parameters") {
    val card = new RangedCard("Archer", 6, "Vínculo Estrecho")
    assertEquals(card.getName, "Archer")
    assertEquals(card.getPower, 6)
    assertEquals(card.getAbility, "Vínculo Estrecho")
  }

  /**
   * Test: RangedCard created with default ability
   *
   * PURPOSE: Validates that RangedCard has a default ability parameter.
   *
   * BEHAVIOR:
   * - Constructor accepts: name, power
   * - Ability defaults to empty string ""
   *
   * SETUP:
   * - Create RangedCard without ability:
   *   • Name: "Archer"
   *   • Power: 6
   *
   * EXPECTED RESULTS:
   * - getAbility returns ""
   *
   * WHY THIS MATTERS:
   * Simplifies creation of standard ranged units without special abilities.
   */
  test("RangedCard created with default ability") {
    val card = new RangedCard("Archer", 6)
    assertEquals(card.getAbility, "")
  }

  /**
   * Test: RangedCard created with default power and ability
   *
   * PURPOSE: Validates that RangedCard has default values for power and ability.
   *
   * BEHAVIOR:
   * - Constructor accepts: name only
   * - Power defaults to 6 (standard ranged unit power)
   * - Ability defaults to empty string ""
   *
   * SETUP:
   * - Create RangedCard with only name:
   *   • Name: "Archer"
   *
   * EXPECTED RESULTS:
   * - getPower returns 6 (default ranged power)
   * - getAbility returns ""
   *
   * WHY THIS MATTERS:
   * Ranged units have lower default power (6) compared to melee units (10),
   * reflecting their tactical role. This test validates the game balance.
   */
  test("RangedCard created with default power and ability") {
    val card = new RangedCard("Archer")
    assertEquals(card.getPower, 6)
    assertEquals(card.getAbility, "")
  }
  /**
   * Test: SiegeCard created with all parameters
   *
   * PURPOSE: Validates that SiegeCard constructor correctly accepts and stores
   * all three parameters: name, power, and ability.
   *
   * BEHAVIOR:
   * - Constructor accepts: name (String), power (Int), ability (String)
   * - All parameters are correctly stored and retrievable
   *
   * SETUP:
   * - Create SiegeCard with explicit values:
   *   • Name: "Catapult"
   *   • Power: 8
   *   • Ability: "Refuerzo Moral"
   *
   * EXPECTED RESULTS:
   * - getName returns "Catapult"
   * - getPower returns 8
   * - getAbility returns "Refuerzo Moral"
   *
   * WHY THIS MATTERS:
   * Validates the full constructor for siege units, ensuring they can
   * be created with custom power values and abilities.
   */
  test("SiegeCard created with all parameters") {
    val card = new SiegeCard("Catapult", 8, "Refuerzo Moral")
    assertEquals(card.getName, "Catapult")
    assertEquals(card.getPower, 8)
    assertEquals(card.getAbility, "Refuerzo Moral")
  }

  /**
   * Test: SiegeCard created with default ability
   *
   * PURPOSE: Validates that SiegeCard has a default ability parameter.
   *
   * BEHAVIOR:
   * - Constructor accepts: name, power
   * - Ability defaults to empty string ""
   *
   * SETUP:
   * - Create SiegeCard without ability:
   *   • Name: "Catapult"
   *   • Power: 8
   *
   * EXPECTED RESULTS:
   * - getAbility returns ""
   *
   * WHY THIS MATTERS:
   * Simplifies creation of standard siege units without special abilities.
   */
  test("SiegeCard created with default ability") {
    val card = new SiegeCard("Catapult", 8)
    assertEquals(card.getAbility, "")
  }

  /**
   * Test: SiegeCard created with default power and ability
   *
   * PURPOSE: Validates that SiegeCard has default values for power and ability.
   *
   * BEHAVIOR:
   * - Constructor accepts: name only
   * - Power defaults to 3 (lowest default power)
   * - Ability defaults to empty string ""
   *
   * SETUP:
   * - Create SiegeCard with only name:
   *   • Name: "Catapult"
   *
   * EXPECTED RESULTS:
   * - getPower returns 3 (default siege power)
   * - getAbility returns ""
   *
   * WHY THIS MATTERS:
   * Siege units have the lowest default power (3), making them the weakest
   * unit type by default. This reflects their specialized tactical role
   * and encourages players to use custom power values.
   */
  test("SiegeCard created with default power and ability") {
    val card = new SiegeCard("Catapult")
    assertEquals(card.getPower, 3)
    assertEquals(card.getAbility, "")
  }
  /**
   * Test: WeatherCard created with name and ability
   *
   * PURPOSE: Validates that WeatherCard constructor correctly accepts and
   * stores name and ability parameters.
   *
   * BEHAVIOR:
   * - Constructor accepts: name (String), ability (String)
   * - Weather cards do NOT have power values
   * - Both parameters are correctly stored and retrievable
   *
   * SETUP:
   * - Create WeatherCard with explicit values:
   *   • Name: "Frost"
   *   • Ability: "Escarcha Mordiente" (Biting Frost)
   *
   * EXPECTED RESULTS:
   * - getName returns "Frost"
   * - getAbility returns "Escarcha Mordiente"
   *
   * WHY THIS MATTERS:
   * Weather cards are fundamentally different from unit cards - they have
   * no power and exist only to apply effects. This test validates this
   * distinct card type.
   */
  test("WeatherCard created with name and ability") {
    val card = new WeatherCard("Frost", "Escarcha Mordiente")
    assertEquals(card.getName, "Frost")
    assertEquals(card.getAbility, "Escarcha Mordiente")
  }

  /**
   * Test: WeatherCard created with default ability
   *
   * PURPOSE: Validates that WeatherCard has a default ability parameter.
   *
   * BEHAVIOR:
   * - Constructor accepts: name only
   * - Ability defaults to empty string ""
   *
   * CONSTRUCTOR SIGNATURE:
   * new WeatherCard(name: String, ability: String = "")
   *
   * SETUP:
   * - Create WeatherCard without ability:
   *   • Name: "Clear"
   *
   * EXPECTED RESULTS:
   * - getAbility returns ""
   *
   * WHY THIS MATTERS:
   * Allows creation of placeholder weather cards during development
   * or for weather cards whose effects are determined by their name.
   */
  test("WeatherCard created with default ability") {
    val card = new WeatherCard("Clear")
    assertEquals(card.getAbility, "")
  }
  /**
   * Test: Card with empty name
   *
   * PURPOSE: Validates that the system handles edge case of empty string names
   * without crashing.
   *
   * BEHAVIOR:
   * - Cards can be created with empty string names
   * - No validation errors occur
   * - Empty name is stored and retrievable
   *
   * SETUP:
   * - Create MeleeCard with empty name:
   *   • Name: "" (empty string)
   *   • Power: 10
   *
   * EXPECTED RESULTS:
   * - getName returns "" (empty string)
   * - No exceptions thrown
   *
   * WHY THIS MATTERS:
   * Defensive programming: the system should handle malformed data gracefully.
   * This might occur from corrupted save files or data entry errors.
   */
  test("Card with empty name") {
    val card = new MeleeCard("", 10)
    assertEquals(card.getName, "")
  }
  /**
   * Test: Card power can be set to zero
   *
   * PURPOSE: Validates that setPower accepts zero as a valid power value.
   *
   * BEHAVIOR:
   * - setPower(0) is a valid operation
   * - Power can be reduced to 0 (card is "defeated" but still on board)
   * - No minimum power restrictions
   *
   * GAME MECHANIC:
   * Cards with 0 power are effectively neutralized but remain on the board.
   * This can occur from negative ability effects or weather interactions.
   *
   * SETUP:
   * - Create MeleeCard with power 10
   * - Set power to 0
   *
   * EXPECTED RESULTS:
   * - getPower returns 0
   *
   * WHY THIS MATTERS:
   * Validates that the power system supports the full range of game
   * mechanics, including cards being reduced to zero effectiveness.
   */
  test("Card power can be set to zero") {
    val card = new MeleeCard("Warrior", 10)
    card.setPower(0)
    assertEquals(card.getPower, 0)
  }

  /**
   * Test: Card power changes when setPower is called
   *
   * PURPOSE: Validates that setPower correctly modifies the card's current
   * power value.
   *
   * BEHAVIOR:
   * - setPower modifies the current power
   * - New power value is immediately retrievable via getPower
   * - Power can be increased or decreased
   *
   * USE CASE:
   * Power modification is used for:
   * - Ability effects (buffs/debuffs)
   * - Weather effects (reducing to 1)
   * - Game calculations
   *
   * SETUP:
   * - Create MeleeCard with initial power 10
   * - Set power to 5
   *
   * EXPECTED RESULTS:
   * - getPower returns 5 (new value)
   *
   * WHY THIS MATTERS:
   * Power modification is a core game mechanic. This test validates
   * the setter works correctly for dynamic gameplay.
   */
  test("Card power changes when setPower is called") {
    val card = new MeleeCard("Warrior", 10)
    card.setPower(5)
    assertEquals(card.getPower, 5)
  }

  /**
   * Test: Card getOriginalPower returns initial power
   *
   * PURPOSE: Validates that cards remember their original power value
   * even after modifications.
   *
   * BEHAVIOR:
   * - originalPower is set during construction
   * - originalPower never changes after construction
   * - originalPower is independent of current power
   *
   * USE CASE:
   * Original power is critical for:
   * - Restoring power after weather effects
   * - Calculating percentage-based effects
   * - Debugging and display purposes
   *
   * SETUP:
   * - Create MeleeCard with initial power 10
   * - Modify current power to 5
   * - Check original power
   *
   * EXPECTED RESULTS:
   * - getOriginalPower returns 10 (unchanged)
   * - getPower returns 5 (modified)
   *
   * WHY THIS MATTERS:
   * This is essential for the power restoration system. When weather
   * effects are cleared, cards must restore to their original power,
   * not their current modified power.
   */
  test("Card getOriginalPower returns initial power") {
    val card = new MeleeCard("Warrior", 10)
    card.setPower(5)
    assertEquals(card.getOriginalPower, 10)
  }
  /**
   * Test: Card equality based on name
   *
   * PURPOSE: Validates that card equality is determined by name only,
   * not by power or other attributes.
   *
   * BEHAVIOR:
   * - Two cards with the same name are considered equal
   * - Power differences are ignored in equality comparison
   * - Ability differences are ignored in equality comparison
   *
   * DESIGN DECISION:
   * Name-based equality allows:
   * - Finding cards by name in collections
   * - Identifying duplicate cards
   * - Supporting abilities like "Vínculo Estrecho" that find matching names
   *
   * SETUP:
   * - Create two cards with same name but different power:
   *   • Warrior (power 10)
   *   • Warrior (power 5)
   *
   * EXPECTED RESULTS:
   * - card1.equals(card2) returns true
   *
   * WHY THIS MATTERS:
   * This equality definition is crucial for abilities like "Vínculo Estrecho"
   * (Tight Bond) which doubles the power of cards with matching names.
   */
  test("Card equality based on name") {
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new MeleeCard("Warrior", 5)
    assert(card1.equals(card2))
  }

  /**
   * Test: Card inequality with different names
   *
   * PURPOSE: Validates that cards with different names are not considered equal.
   *
   * BEHAVIOR:
   * - Cards with different names are not equal
   * - Power values are irrelevant for equality
   *
   * SETUP:
   * - Create two cards with different names but same power:
   *   • Warrior (power 10)
   *   • Knight (power 10)
   *
   * EXPECTED RESULTS:
   * - card1.equals(card2) returns false
   *
   * WHY THIS MATTERS:
   * Ensures that abilities targeting cards "with the same name" work
   * correctly and don't accidentally affect different card types.
   */
  test("Card inequality with different names") {
    val card1 = new MeleeCard("Warrior", 10)
    val card2 = new MeleeCard("Knight", 10)
    assert(!card1.equals(card2))
  }
  /**
   * Test: MeleeCard toString returns formatted string
   *
   * PURPOSE: Validates that MeleeCard has a human-readable string representation.
   *
   * BEHAVIOR:
   * - toString returns formatted string with name and power
   * - Format: "Name (Power: X)"
   *
   * USE CASE:
   * Used for:
   * - Debugging output
   * - Logging game state
   * - Display in UI (potentially)
   * - Testing and development
   *
   * SETUP:
   * - Create MeleeCard "Warrior" with power 10
   *
   * EXPECTED RESULTS:
   * - toString returns "Warrior (Power: 10)"
   *
   * WHY THIS MATTERS:
   * Good toString implementations make debugging and logging much easier.
   * This format clearly shows both the card identity and current state.
   */
  test("MeleeCard toString returns formatted string") {
    val card = new MeleeCard("Warrior", 10)
    assertEquals(card.toString, "Warrior (Power: 10)")
  }

  /**
   * Test: RangedCard toString returns formatted string
   *
   * PURPOSE: Validates that RangedCard has a human-readable string representation.
   *
   * BEHAVIOR:
   * - toString returns formatted string with name and power
   * - Format: "Name (Power: X)"
   * - Same format as MeleeCard for consistency
   *
   * SETUP:
   * - Create RangedCard "Archer" with power 6
   *
   * EXPECTED RESULTS:
   * - toString returns "Archer (Power: 6)"
   *
   * WHY THIS MATTERS:
   * Consistent toString formatting across card types makes logs and
   * debug output easier to read and understand.
   */
  test("RangedCard toString returns formatted string") {
    val card = new RangedCard("Archer", 6)
    assertEquals(card.toString, "Archer (Power: 6)")
  }

  /**
   * Test: WeatherCard toString returns formatted string
   *
   * PURPOSE: Validates that WeatherCard has a human-readable string representation.
   *
   * BEHAVIOR:
   * - toString returns formatted string with name and ability
   * - Format: "WeatherCard(Name, Ability)"
   * - Different format from unit cards (no power)
   *
   * SETUP:
   * - Create WeatherCard "Frost" with ability "Escarcha Mordiente"
   *
   * EXPECTED RESULTS:
   * - toString returns "WeatherCard(Frost, Escarcha Mordiente)"
   *
   * WHY THIS MATTERS:
   * Weather cards don't have power, so their toString shows ability instead.
   * This provides useful debugging information specific to weather cards.
   */
  test("WeatherCard toString returns formatted string") {
    val card = new WeatherCard("Frost", "Escarcha Mordiente")
    assertEquals(card.toString, "WeatherCard(Frost, Escarcha Mordiente)")
  }

  /**
   * Test: WeatherCard with empty ability
   *
   * PURPOSE: Validates that WeatherCard correctly handles empty ability strings.
   *
   * BEHAVIOR:
   * - WeatherCard can have an empty ability string
   * - No errors occur when ability is empty
   *
   * SETUP:
   * - Create WeatherCard with empty ability:
   *   • Name: "Clear"
   *   • Ability: "" (empty string)
   *
   * EXPECTED RESULTS:
   * - getAbility returns ""
   *
   * WHY THIS MATTERS:
   * Some weather cards (like "Clear Weather") might determine their
   * effect from their name rather than an explicit ability string.
   */
  test("WeatherCard with empty ability") {
    val card = new WeatherCard("Clear", "")
    assertEquals(card.getAbility, "")
  }
  /**
   * Test: All card types are added to correct zones
   *
   * PURPOSE: Validates that each card type is routed to its correct zone
   * when played on the board.
   *
   * BEHAVIOR:
   * - MeleeCard → MeleeZone
   * - RangedCard → RangedZone
   * - SiegeCard → SiegeZone
   * - WeatherCard → WeatherZone
   *
   * GAME MECHANIC:
   * Cards know which zone they belong to via polymorphism. Each card type
   * implements the play() method to route itself to the appropriate zone.
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create one card of each type
   * - Play all cards to the board
   *
   * EXPECTED RESULTS:
   * - MeleeZone contains the melee card
   * - RangedZone contains the ranged card
   * - SiegeZone contains the siege card
   * - WeatherZone contains the weather card
   *
   * WHY THIS MATTERS:
   * This is an integration test that validates the entire card routing
   * system works correctly for all card types in a single scenario.
   */
  test("All card types are added to correct zones") {
    val board = new PlayBoard()
    val melee = new MeleeCard("Warrior", 5)
    val ranged = new RangedCard("Archer", 4)
    val siege = new SiegeCard("Catapult", 6)
    val weather = new WeatherCard("Rain")

    melee.play(board)
    ranged.play(board)
    siege.play(board)
    weather.play(board)

    assert(board.getMeleeZone.getCards.contains(melee))
    assert(board.getRangedZone.getCards.contains(ranged))
    assert(board.getSiegeZone.getCards.contains(siege))
    assert(board.getWeatherZone.getCards.contains(weather))
  }
  /**
   * Test: MeleeCard only goes to melee zone
   *
   * PURPOSE: Validates that MeleeCard appears ONLY in the melee zone
   * and does not leak into other zones.
   *
   * BEHAVIOR:
   * - MeleeCard appears in MeleeZone ✓
   * - MeleeCard does NOT appear in RangedZone ✗
   * - MeleeCard does NOT appear in SiegeZone ✗
   * - MeleeCard does NOT appear in WeatherZone ✗
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create and play a MeleeCard
   * - Check all four zones
   *
   * EXPECTED RESULTS:
   * - Card found in MeleeZone only
   * - Card not found in any other zone
   *
   * WHY THIS MATTERS:
   * Ensures strict zone isolation. Cards must not accidentally be added
   * to multiple zones, which would break game calculations and logic.
   */
  test("MeleeCard only goes to melee zone") {
    val board = new PlayBoard()
    val card = new MeleeCard("Warrior", 5)
    card.play(board)

    assert(board.getMeleeZone.getCards.contains(card))
    assert(!board.getRangedZone.getCards.contains(card))
    assert(!board.getSiegeZone.getCards.contains(card))
    assert(!board.getWeatherZone.getCards.contains(card))
  }

  /**
   * Test: RangedCard only goes to ranged zone
   *
   * PURPOSE: Validates that RangedCard appears ONLY in the ranged zone.
   *
   * BEHAVIOR:
   * - RangedCard appears in RangedZone ✓
   * - RangedCard does NOT appear in other zones ✗
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create and play a RangedCard
   * - Check all four zones
   *
   * EXPECTED RESULTS:
   * - Card found in RangedZone only
   *
   * WHY THIS MATTERS:
   * Validates zone isolation for ranged units.
   */
  test("RangedCard only goes to ranged zone") {
    val board = new PlayBoard()
    val card = new RangedCard("Archer", 5)
    card.play(board)

    assert(!board.getMeleeZone.getCards.contains(card))
    assert(board.getRangedZone.getCards.contains(card))
    assert(!board.getSiegeZone.getCards.contains(card))
    assert(!board.getWeatherZone.getCards.contains(card))
  }

  /**
   * Test: SiegeCard only goes to siege zone
   *
   * PURPOSE: Validates that SiegeCard appears ONLY in the siege zone.
   *
   * BEHAVIOR:
   * - SiegeCard appears in SiegeZone ✓
   * - SiegeCard does NOT appear in other zones ✗
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create and play a SiegeCard
   * - Check all four zones
   *
   * EXPECTED RESULTS:
   * - Card found in SiegeZone only
   *
   * WHY THIS MATTERS:
   * Validates zone isolation for siege units.
   */
  test("SiegeCard only goes to siege zone") {
    val board = new PlayBoard()
    val card = new SiegeCard("Catapult", 8)
    card.play(board)

    assert(!board.getMeleeZone.getCards.contains(card))
    assert(!board.getRangedZone.getCards.contains(card))
    assert(board.getSiegeZone.getCards.contains(card))
    assert(!board.getWeatherZone.getCards.contains(card))
  }

  /**
   * Test: WeatherCard only goes to weather zone
   *
   * PURPOSE: Validates that WeatherCard appears ONLY in the weather zone.
   *
   * BEHAVIOR:
   * - WeatherCard appears in WeatherZone ✓
   * - WeatherCard does NOT appear in combat zones ✗
   *
   * CRITICAL DISTINCTION:
   * Weather cards are fundamentally different from unit cards. They never
   * participate in combat calculations and exist only to apply effects.
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create and play a WeatherCard with ability
   * - Check all four zones
   *
   * EXPECTED RESULTS:
   * - Card found in WeatherZone only
   * - Card not found in any combat zone
   *
   * WHY THIS MATTERS:
   * Weather cards must be strictly isolated from combat zones to prevent
   * them from being counted in power calculations or affected by unit
   * abilities.
   */
  test("WeatherCard only goes to weather zone") {
    val board = new PlayBoard()
    val card = new WeatherCard("Frost", "Escarcha Mordiente")
    card.play(board)

    assert(!board.getMeleeZone.getCards.contains(card))
    assert(!board.getRangedZone.getCards.contains(card))
    assert(!board.getSiegeZone.getCards.contains(card))
    assert(board.getWeatherZone.getCards.contains(card))
  }
  /**
   * Test: Multiple cards can be in same zone
   *
   * PURPOSE: Validates that zones can hold multiple cards simultaneously.
   *
   * BEHAVIOR:
   * - Zones are collections that can hold multiple cards
   * - Multiple cards of the same type can coexist in one zone
   * - Zone length correctly tracks the number of cards
   * - All cards remain accessible and distinct
   *
   * GAME MECHANIC:
   * Players typically play multiple cards to the same zone during a game.
   * Each zone must be able to hold an arbitrary number of cards without
   * losing track of any of them.
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create two MeleeCards with different names and powers:
   * • Warrior (power 5)
   * • Knight (power 7)
   * - Play both cards using board.playIn()
   *
   * EXPECTED RESULTS:
   * - MeleeZone length: 2
   * - MeleeZone contains Warrior card
   * - MeleeZone contains Knight card
   * - Both cards are distinct and retrievable
   *
   * WHY THIS MATTERS:
   * This is fundamental to gameplay - players need to build armies by
   * playing multiple units to the same zone. This test validates the
   * zone's ability to manage multiple cards correctly.
   *
   * NOTE: This test uses board.playIn() instead of card.play(). Both
   * methods should work, but playIn() is an alternative API for adding
   * cards to the board.
   */
  test("Multiple cards can be in same zone") {
    val board = new PlayBoard()
    val card1 = new MeleeCard("Warrior", 5)
    val card2 = new MeleeCard("Knight", 7)

    board.playIn(card1)
    board.playIn(card2)

    assertEquals(board.getMeleeZone.getCards.length, 2)
    assert(board.getMeleeZone.getCards.contains(card1))
    assert(board.getMeleeZone.getCards.contains(card2))
  }
  
  /**
   * Test: acceptAbility methods exist for all unit cards
   *
   * PURPOSE: Validates that all unit card types implement the acceptAbility
   * method required for the Visitor pattern in the ability system.
   *
   * BEHAVIOR:
   * - All unit cards (Melee, Ranged, Siege) have acceptAbility method
   * - acceptAbility accepts: a card (with ability) and a board
   * - Method calls don't throw errors (basic functionality check)
   * - Weather cards can be passed as ability sources
   *
   * DESIGN PATTERN: VISITOR PATTERN
   * The acceptAbility method is part of the Visitor design pattern used
   * for implementing card abilities:
   *
   * Flow:
   * 1. An ability card (e.g., WeatherCard) is played
   * 2. Target cards call acceptAbility(abilityCard, board)
   * 3. The ability card's methods are invoked on the target
   * 4. Effects are applied based on card types
   *
   * This pattern allows:
   * - Adding new abilities without modifying card classes
   * - Type-safe ability application
   * - Separation of ability logic from card logic
   *
   * SETUP:
   * - Create a PlayBoard
   * - Create a WeatherCard with "Escarcha Mordiente" ability
   * - Create one card of each unit type:
   * • MeleeCard "Warrior" (10 power)
   * • RangedCard "Archer" (6 power)
   * • SiegeCard "Catapult" (8 power)
   * - Call acceptAbility on each unit card with the weather card
   *
   * EXPECTED RESULTS:
   * - All three acceptAbility calls complete without errors
   * - No exceptions are thrown
   * - Methods exist and are callable
   *
   * WHY THIS MATTERS:
   * This test validates that the ability system's infrastructure is in
   * place for all card types. It ensures that:
   *
   * 1. All unit cards can receive ability effects
   * 2. The Visitor pattern is correctly implemented
   * 3. Weather cards can interact with all unit types
   * 4. The ability system is ready for complex interactions
   *
   * IMPORTANT NOTE:
   * This test only validates that the methods exist and are callable.
   * It does NOT test the actual effects of abilities - those are tested
   * in CardAbilityTesting suite. This is a structural/interface test.
   *
   * FUTURE EXTENSIBILITY:
   * New card types added to the game must also implement acceptAbility
   * to participate in the ability system. This test would catch any
   * missing implementations.
   */
  test("acceptAbility methods exist for all unit cards") {
    val board = new PlayBoard()
    val weather = new WeatherCard("Frost", "Escarcha Mordiente")

    val melee = new MeleeCard("Warrior", 10)
    val ranged = new RangedCard("Archer", 6)
    val siege = new SiegeCard("Catapult", 8)

    melee.acceptAbility(weather, board)
    ranged.acceptAbility(weather, board)
    siege.acceptAbility(weather, board)
  }
}

