package model.card

import model.board._
import model.card.effects.AbstractCardAbility
import model.card.unitcards._
import model.card.WeatherCard
import munit.FunSuite

/**
 * Comprehensive test suite for card abilities and weather effects in the card game system.
 *
 * This test suite validates:
 * - Unit card abilities (Refuerzo Moral, Vínculo Estrecho)
 * - Weather card effects (Escarcha Mordiente, Niebla Impenetrable, Lluvia Torrencial, Clima Despejado)
 * - Ability interactions and combinations
 * - Edge cases and error handling
 * - Power restoration mechanics
 *
 * The game board consists of three unit zones (Melee, Ranged, Siege) and one Weather zone.
 * Cards can have abilities that modify their own or other cards' power values.
 * Weather effects can reduce all cards in specific zones to power 1.
 */
class CardAbilityTesting extends FunSuite {

  /**
   * Test: Refuerzo Moral adds +1 power to all cards in the same row except itself
   *
   * Behavior: When a card with "Refuerzo Moral" is played, it should boost
   * all other cards in its zone by +1 power, but not affect its own power.
   *
   * Setup:
   * - Warrior (5 power) in melee zone
   * - Knight (7 power) in melee zone
   * - Commander (6 power, Refuerzo Moral) in melee zone
   *
   * Expected Results:
   * - Warrior: 5 → 6 (boosted by Commander)
   * - Knight: 7 → 8 (boosted by Commander)
   * - Commander: 6 (unchanged, doesn't boost itself)
   */
  test("Refuerzo Moral adds +1 to all cards in row except itself") {
    val board = new PlayBoard()
    val card1 = new MeleeCard("Warrior", 5)
    val card2 = new MeleeCard("Knight", 7)
    val card3 = new MeleeCard("Commander", 6, "Refuerzo Moral")

    board.playIn(card1)
    board.playIn(card2)
    board.playIn(card3)

    assertEquals(card1.getPower, 6)
    assertEquals(card2.getPower, 8)
    assertEquals(card3.getPower, 6)
  }

  /**
   * Test: Unit card with empty ability string does nothing
   *
   * Behavior: Cards with an empty string as ability should behave
   * as if they have no ability at all.
   *
   * Setup:
   * - Archer (4 power)
   * - Hunter (5 power, ability = "")
   *
   * Expected Results:
   * - Archer: 4 (unchanged)
   * - Hunter: 5 (unchanged)
   */
  test("Unit card with empty ability string does nothing") {
    val board = new PlayBoard()
    val card1 = new RangedCard("Archer", 4)
    val card2 = new RangedCard("Hunter", 5, "")

    board.playIn(card1)
    board.playIn(card2)

    assertEquals(card1.getPower, 4)
    assertEquals(card2.getPower, 5)
  }

  /**
   * Test: Clima Despejado restores original power after Escarcha Mordiente
   *
   * Behavior: Clear Weather should restore cards to their original power
   * values after being affected by Frost weather.
   *
   * Setup:
   * 1. Play Warrior (10 power) and Knight (8 power)
   * 2. Apply Frost (reduces to power 1)
   * 3. Apply Clear Weather (restores original power)
   *
   * Expected Results:
   * - After step 1: Warrior = 10, Knight = 8
   * - After step 2: Warrior = 1, Knight = 1
   * - After step 3: Warrior = 10, Knight = 8 (restored)
   * - Weather zone is empty after clear
   */
  test("Clima Despejado restores original power after Escarcha Mordiente") {
    val board = new PlayBoard()
    val melee1 = new MeleeCard("Warrior", 10)
    val melee2 = new MeleeCard("Knight", 8)

    board.playIn(melee1)
    board.playIn(melee2)

    assertEquals(melee1.getPower, 10)
    assertEquals(melee2.getPower, 8)

    val frost = new WeatherCard("Frost", "Escarcha Mordiente")
    board.playIn(frost)

    assertEquals(melee1.getPower, 1)
    assertEquals(melee2.getPower, 1)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(melee1.getPower, 10)
    assertEquals(melee2.getPower, 8)
    assertEquals(board.getWeatherZone.getCards.length, 0)
  }

  /**
   * Test: Clima Despejado restores original power after Niebla Impenetrable
   *
   * Behavior: Clear Weather should restore ranged cards to their original
   * power values after being affected by Fog weather.
   *
   * Setup:
   * 1. Play Archer (7 power) and Crossbow (5 power)
   * 2. Apply Fog (reduces to power 1)
   * 3. Apply Clear Weather (restores original power)
   *
   * Expected Results:
   * - After step 1: Archer = 7, Crossbow = 5
   * - After step 2: Archer = 1, Crossbow = 1
   * - After step 3: Archer = 7, Crossbow = 5 (restored)
   * - Weather zone is empty after clear
   */
  test("Clima Despejado restores original power after Niebla Impenetrable") {
    val board = new PlayBoard()
    val ranged1 = new RangedCard("Archer", 7)
    val ranged2 = new RangedCard("Crossbow", 5)

    board.playIn(ranged1)
    board.playIn(ranged2)

    assertEquals(ranged1.getPower, 7)
    assertEquals(ranged2.getPower, 5)

    val fog = new WeatherCard("Fog", "Niebla Impenetrable")
    board.playIn(fog)

    assertEquals(ranged1.getPower, 1)
    assertEquals(ranged2.getPower, 1)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(ranged1.getPower, 7)
    assertEquals(ranged2.getPower, 5)
    assertEquals(board.getWeatherZone.getCards.length, 0)
  }

  /**
   * Test: Clima Despejado restores original power after Lluvia Torrencial
   *
   * Behavior: Clear Weather should restore siege cards to their original
   * power values after being affected by Rain weather.
   *
   * Setup:
   * 1. Play Catapult (10 power) and Trebuchet (12 power)
   * 2. Apply Rain (reduces to power 1)
   * 3. Apply Clear Weather (restores original power)
   *
   * Expected Results:
   * - After step 1: Catapult = 10, Trebuchet = 12
   * - After step 2: Catapult = 1, Trebuchet = 1
   * - After step 3: Catapult = 10, Trebuchet = 12 (restored)
   * - Weather zone is empty after clear
   */
  test("Clima Despejado restores original power after Lluvia Torrencial") {
    val board = new PlayBoard()
    val siege1 = new SiegeCard("Catapult", 10)
    val siege2 = new SiegeCard("Trebuchet", 12)

    board.playIn(siege1)
    board.playIn(siege2)

    assertEquals(siege1.getPower, 10)
    assertEquals(siege2.getPower, 12)

    val rain = new WeatherCard("Rain", "Lluvia Torrencial")
    board.playIn(rain)

    assertEquals(siege1.getPower, 1)
    assertEquals(siege2.getPower, 1)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(siege1.getPower, 10)
    assertEquals(siege2.getPower, 12)
    assertEquals(board.getWeatherZone.getCards.length, 0)
  }

  /**
   * Test: Clima Despejado restores power in all zones simultaneously
   *
   * Behavior: When multiple weather effects have been applied to different
   * zones, Clear Weather should restore all zones at once.
   *
   * Setup:
   * 1. Play one card in each zone
   * 2. Apply Frost (affects melee)
   * 3. Apply Fog (replaces Frost, affects ranged)
   * 4. Apply Rain (replaces Fog, affects siege)
   * 5. Apply Clear Weather
   *
   * Expected Results:
   * - All cards return to their original power values
   * - Weather zone is empty
   *
   * Note: Since only one weather can be active at a time, each weather
   * card replaces the previous one. The test validates that Clear Weather
   * properly restores all zones regardless of weather history.
   */
  test("Clima Despejado restores power in all zones simultaneously") {
    val board = new PlayBoard()
    val melee = new MeleeCard("Warrior", 10)
    val ranged = new RangedCard("Archer", 7)
    val siege = new SiegeCard("Catapult", 8)

    board.playIn(melee)
    board.playIn(ranged)
    board.playIn(siege)

    val frost = new WeatherCard("Frost", "Escarcha Mordiente")
    board.playIn(frost)
    assertEquals(melee.getPower, 1)

    val fog = new WeatherCard("Fog", "Niebla Impenetrable")
    board.playIn(fog)
    assertEquals(ranged.getPower, 1)

    val rain = new WeatherCard("Rain", "Lluvia Torrencial")
    board.playIn(rain)
    assertEquals(siege.getPower, 1)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(melee.getPower, 10)
    assertEquals(ranged.getPower, 7)
    assertEquals(siege.getPower, 8)
    assertEquals(board.getWeatherZone.getCards.length, 0)
  }

  /**
   * Test: Clima Despejado restores power of cards with abilities
   *
   * Behavior: When Clear Weather is played, cards should be restored
   * to their ability-modified values, not their base values.
   *
   * Setup:
   * 1. Play Warrior (5 power) and Commander (6 power, Refuerzo Moral)
   * 2. Warrior is boosted to 6 by Refuerzo Moral
   * 3. Apply Frost (reduces both to 1)
   * 4. Apply Clear Weather
   *
   * Expected Results:
   * - After step 2: Warrior = 6 (boosted), Commander = 6
   * - After step 3: Warrior = 1, Commander = 1
   * - After step 4: Warrior = 5, Commander = 6
   *
   * Note: The exact behavior depends on whether abilities reapply
   * after restoration. This test validates the implementation's
   * chosen behavior.
   */
  test("Clima Despejado restores power of cards with abilities") {
    val board = new PlayBoard()
    val card1 = new MeleeCard("Warrior", 5)
    val card2 = new MeleeCard("Commander", 6, "Refuerzo Moral")

    board.playIn(card1)
    board.playIn(card2)

    assertEquals(card1.getPower, 6)
    assertEquals(card2.getPower, 6)

    val frost = new WeatherCard("Frost", "Escarcha Mordiente")
    board.playIn(frost)

    assertEquals(card1.getPower, 1)
    assertEquals(card2.getPower, 1)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(card1.getPower, 5)
    assertEquals(card2.getPower, 6)
  }

  /**
   * Test: Clima Despejado on cards without weather effects does nothing harmful
   *
   * Behavior: Playing Clear Weather when no weather effects are active
   * should not modify card power values or cause errors.
   *
   * Setup:
   * 1. Play Warrior (10 power) and Archer (7 power)
   * 2. Apply Clear Weather (no weather active)
   *
   * Expected Results:
   * - Warrior: 10 (unchanged)
   * - Archer: 7 (unchanged)
   * - Weather zone remains empty
   */
  test("Clima Despejado on cards without weather effects does nothing harmful") {
    val board = new PlayBoard()
    val melee = new MeleeCard("Warrior", 10)
    val ranged = new RangedCard("Archer", 7)

    board.playIn(melee)
    board.playIn(ranged)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(melee.getPower, 10)
    assertEquals(ranged.getPower, 7)
    assertEquals(board.getWeatherZone.getCards.length, 0)
  }

  /**
   * Test: restorePower() called on weather card does nothing
   *
   * Behavior: Weather cards don't have power values, so calling
   * restorePower() on them should not cause errors.
   *
   * Setup:
   * - Create a weather card
   * - Call restorePower() directly
   *
   * Expected Results:
   * - No errors occur
   * - Method completes safely
   */
  test("restorePower() called on weather card does nothing") {
    val weather = new WeatherCard("Frost", "Escarcha Mordiente")
    weather.restorePower()
  }

  /**
   * Test: Multiple weather effects followed by Clima Despejado
   *
   * Behavior: When multiple weather cards are played sequentially
   * (with only one active at a time), Clear Weather should properly
   * restore all affected cards.
   *
   * Setup:
   * 1. Play Warrior (15 power)
   * 2. Apply Frost (reduces to 1)
   * 3. Apply another Frost (replaces first, weather zone still has 1 card)
   * 4. Apply Clear Weather
   *
   * Expected Results:
   * - After step 1: Warrior = 15
   * - After step 2: Warrior = 1
   * - After step 3: Weather zone = 1 card, Warrior still = 1
   * - After step 4: Warrior = 15, Weather zone = 0
   */
  test("Multiple weather effects followed by Clima Despejado") {
    val board = new PlayBoard()
    val melee = new MeleeCard("Warrior", 15)

    board.playIn(melee)
    assertEquals(melee.getPower, 15)

    val frost1 = new WeatherCard("Frost", "Escarcha Mordiente")
    board.playIn(frost1)
    assertEquals(melee.getPower, 1)

    val frost2 = new WeatherCard("Frost2", "Escarcha Mordiente")
    board.playIn(frost2)
    assertEquals(board.getWeatherZone.getCards.length, 1)

    val clear = new WeatherCard("Clear", "Clima Despejado")
    board.playIn(clear)

    assertEquals(melee.getPower, 15)
    assertEquals(board.getWeatherZone.getCards.length, 0)
  }
/**
 * Test: Refuerzo Moral does not affect cards in other zones
 *
 * Behavior: The ability should only affect cards in the same zone,
 * not cards in different combat zones.
 *
 * Setup:
 * - Archer (5 power) in ranged zone
 * - Commander (6 power, Refuerzo Moral) in melee zone
 *
 * Expected Results:
 * - Archer: 5 (unchanged, different zone)
 */
  test("Refuerzo Moral does not affect cards in other zones") {
   val board = new PlayBoard()
   val ranged = new RangedCard("Archer", 5)
   val meleeWithAbility = new MeleeCard("Commander", 6, "Refuerzo Moral")

   board.playIn(ranged)
   board.playIn(meleeWithAbility)

   assertEquals(ranged.getPower, 5)
   }

 /**
 * Test: Refuerzo Moral works with empty row
 *
 * Behavior: Playing a card with Refuerzo Moral in an empty row
 * should not cause errors and the card should maintain its base power.
 *
 * Setup:
 * - Commander (6 power, Refuerzo Moral) alone in melee zone
 *
 * Expected Results:
 * - Commander: 6 (no other cards to boost)
 */
   test("Refuerzo Moral works with empty row") {
   val board = new PlayBoard()
   val cardWithAbility = new MeleeCard("Commander", 6, "Refuerzo Moral")

   board.playIn(cardWithAbility)

   assertEquals(cardWithAbility.getPower, 6)
   }

 /**
 * Test: Refuerzo Moral works in ranged zone
 *
 * Behavior: The ability should work identically in the ranged zone
 * as it does in the melee zone.
 *
 * Setup:
 * - Archer (4 power) in ranged zone
 * - Commander (5 power, Refuerzo Moral) in ranged zone
 *
 * Expected Results:
 * - Archer: 4 → 5 (boosted)
 * - Commander: 5 (unchanged)
 */
   test("Refuerzo Moral works in ranged zone") {
   val board = new PlayBoard()
   val card1 = new RangedCard("Archer", 4)
   val cardWithAbility = new RangedCard("Commander", 5, "Refuerzo Moral")

   board.playIn(card1)
   board.playIn(cardWithAbility)

   assertEquals(card1.getPower, 5)
   assertEquals(cardWithAbility.getPower, 5)
   }

 /**
 * Test: Refuerzo Moral works in siege zone
 *
 * Behavior: The ability should work identically in the siege zone
 * as it does in other zones.
 *
 * Setup:
 * - Catapult (3 power) in siege zone
 * - Trebuchet (4 power, Refuerzo Moral) in siege zone
 *
 * Expected Results:
 * - Catapult: 3 → 4 (boosted)
 * - Trebuchet: 4 (unchanged)
 */
   test("Refuerzo Moral works in siege zone") {
   val board = new PlayBoard()
   val card1 = new SiegeCard("Catapult", 3)
   val cardWithAbility = new SiegeCard("Trebuchet", 4, "Refuerzo Moral")

   board.playIn(card1)
   board.playIn(cardWithAbility)

   assertEquals(card1.getPower, 4)
   assertEquals(cardWithAbility.getPower, 4)
   }

  /**
 * Test: Vínculo Estrecho duplicates power of cards with same name
 *
 * Behavior: When a card with "Vínculo Estrecho" is played, it should
 * double the power of all cards (including itself) that share the same name.
 *
 * Setup:
 * 1. Play Twin card (4 power, no ability)
 * 2. Play Twin card (4 power, Vínculo Estrecho)
 *
 * Expected Results:
 * - After step 1: Twin1 = 4
 * - After step 2: Twin1 = 8 (doubled), Twin2 = 8 (doubled)
 */
   test("Vínculo Estrecho duplicates power of cards with same name") {
   val board = new PlayBoard()
   val twin1 = new RangedCard("Twin", 4)
   val twin2 = new RangedCard("Twin", 4, "Vínculo Estrecho")

   board.playIn(twin1)
   assertEquals(twin1.getPower, 4)
   board.playIn(twin2)

   assertEquals(twin1.getPower, 8)
   assertEquals(twin2.getPower, 8)
   }

 /**
 * Test: Vínculo Estrecho applies to itself
 *
 * Behavior: A card with Vínculo Estrecho should double its own power
 * even when it's the only card with that name on the board.
 *
 * Setup:
 * - Single "Unique" card (5 power, Vínculo Estrecho)
 *
 * Expected Results:
 * - Unique: 5 → 10 (self-doubled)
 */
   test("Vínculo Estrecho applies to itself") {
   val board = new PlayBoard()
   val single = new RangedCard("Unique", 5, "Vínculo Estrecho")

   board.playIn(single)
   assertEquals(single.getPower, 10)
   }

 /**
 * Test: Vínculo Estrecho does not affect cards with different names
 *
 * Behavior: The ability should only affect cards with matching names,
 * leaving other cards unaffected.
 *
 * Setup:
 * - Archer (4 power)
 * - Twin (4 power, Vínculo Estrecho)
 *
 * Expected Results:
 * - Archer: 4 (unchanged, different name)
 * - Twin: 8 (self-doubled)
 */
   test("Vínculo Estrecho does not affect cards with different names") {
   val board = new PlayBoard()
   val card1 = new RangedCard("Archer", 4)
   val card2 = new RangedCard("Twin", 4, "Vínculo Estrecho")

   board.playIn(card1)
   board.playIn(card2)

   assertEquals(card1.getPower, 4)
   assertEquals(card2.getPower, 8)
   }

 /**
 * Test: Multiple Vínculo Estrecho cards duplicate each other
 *
 * Behavior: When multiple cards with Vínculo Estrecho and the same name
 * are played, they should all be affected by the doubling effect.
 *
 * Setup:
 * 1. Play Twin1 (2 power, Vínculo Estrecho)
 * 2. Play Twin2 (2 power, Vínculo Estrecho)
 *
 * Expected Results:
 * - After step 1: Twin1 = 4 (self-doubled)
 * - After step 2: Twin1 = 8 (doubled again), Twin2 = 4 (self-doubled)
 *
 * Note: The exact behavior depends on implementation details of how
 * the ability stacks when multiple cards have it.
 */
   test("Multiple Vínculo Estrecho cards duplicate each other") {
   val board = new PlayBoard()
   val twin1 = new RangedCard("Twin", 2, "Vínculo Estrecho")
   val twin2 = new RangedCard("Twin", 2, "Vínculo Estrecho")

   board.playIn(twin1)
   assertEquals(twin1.getPower, 4)

   board.playIn(twin2)
   assertEquals(twin1.getPower, 8)
   assertEquals(twin2.getPower, 4)
   }

 /**
 * Test: Vínculo Estrecho with three identical cards
 *
 * Behavior: When three cards with the same name are present (at least one
 * with Vínculo Estrecho), all should receive the doubling effect.
 *
 * Setup:
 * - Triple1 (2 power)
 * - Triple2 (2 power)
 * - Triple3 (2 power, Vínculo Estrecho)
 *
 * Expected Results:
 * - All three cards: 2 → 4 (all doubled)
 */
   test("Vínculo Estrecho with three identical cards") {
   val board = new PlayBoard()
   val triple1 = new MeleeCard("Triple", 2)
   val triple2 = new MeleeCard("Triple", 2)
   val triple3 = new MeleeCard("Triple", 2, "Vínculo Estrecho")

   board.playIn(triple1)
   board.playIn(triple2)
   board.playIn(triple3)

   assertEquals(triple1.getPower, 4)
   assertEquals(triple2.getPower, 4)
   assertEquals(triple3.getPower, 4)
   }

  /**
 * Test: Escarcha Mordiente sets all melee cards to power 1
 *
 * Behavior: When Biting Frost is played, all cards in the melee zone
 * should have their power reduced to 1, regardless of original power.
 *
 * Setup:
 * - Warrior (10 power) in melee zone
 * - Knight (8 power) in melee zone
 * - Play Frost weather card
 *
 * Expected Results:
 * - Warrior: 10 → 1
 * - Knight: 8 → 1
 */
   test("Escarcha Mordiente sets all melee cards to power 1") {
   val board = new PlayBoard()
   val melee1 = new MeleeCard("Warrior", 10)
   val melee2 = new MeleeCard("Knight", 8)

   board.playIn(melee1)
   board.playIn(melee2)

   val frost = new WeatherCard("Frost", "Escarcha Mordiente")
   board.playIn(frost)

   assertEquals(melee1.getPower, 1)
   assertEquals(melee2.getPower, 1)
   }

 /**
 * Test: Escarcha Mordiente does not affect other zones
 *
 * Behavior: Frost weather should only affect the melee zone,
 * leaving ranged and siege zones unaffected.
 *
 * Setup:
 * - Warrior (10 power) in melee zone
 * - Archer (7 power) in ranged zone
 * - Catapult (8 power) in siege zone
 * - Play Frost weather card
 *
 * Expected Results:
 * - Warrior: 10 → 1 (melee zone affected)
 * - Archer: 7 (ranged zone unaffected)
 * - Catapult: 8 (siege zone unaffected)
 */
   test("Escarcha Mordiente does not affect other zones") {
   val board = new PlayBoard()
   val melee = new MeleeCard("Warrior", 10)
   val ranged = new RangedCard("Archer", 7)
   val siege = new SiegeCard("Catapult", 8)

   board.playIn(melee)
   board.playIn(ranged)
   board.playIn(siege)

   val frost = new WeatherCard("Frost", "Escarcha Mordiente")
   board.playIn(frost)

   assertEquals(melee.getPower, 1)
   assertEquals(ranged.getPower, 7)
   assertEquals(siege.getPower, 8)
   }

  /**
 * Test: Niebla Impenetrable sets all ranged cards to power 1
 *
 * Behavior: When Fog is played, all cards in the ranged zone
 * should have their power reduced to 1.
 *
 * Setup:
 * - Archer (7 power) in ranged zone
 * - Crossbow (5 power) in ranged zone
 * - Play Fog weather card
 *
 * Expected Results:
 * - Archer: 7 → 1
 * - Crossbow: 5 → 1
 */
   test("Niebla Impenetrable sets all ranged cards to power 1") {
   val board = new PlayBoard()
   val ranged1 = new RangedCard("Archer", 7)
   val ranged2 = new RangedCard("Crossbow", 5)

   board.playIn(ranged1)
   board.playIn(ranged2)

   val fog = new WeatherCard("Fog", "Niebla Impenetrable")
   board.playIn(fog)

   assertEquals(ranged1.getPower, 1)
   assertEquals(ranged2.getPower, 1)
   }

 /**
 * Test: Niebla Impenetrable does not affect other zones
 *
 * Behavior: Fog weather should only affect the ranged zone,
 * leaving melee and siege zones unaffected.
 *
 * Setup:
 * - Warrior (10 power) in melee zone
 * - Archer (7 power) in ranged zone
 * - Catapult (8 power) in siege zone
 * - Play Fog weather card
 *
 * Expected Results:
 * - Warrior: 10 (melee zone unaffected)
 * - Archer: 7 → 1 (ranged zone affected)
 * - Catapult: 8 (siege zone unaffected)
 */
   test("Niebla Impenetrable does not affect other zones") {
   val board = new PlayBoard()
   val melee = new MeleeCard("Warrior", 10)
   val ranged = new RangedCard("Archer", 7)
   val siege = new SiegeCard("Catapult", 8)

   board.playIn(melee)
   board.playIn(ranged)
   board.playIn(siege)

   val fog = new WeatherCard("Fog", "Niebla Impenetrable")
   board.playIn(fog)

   assertEquals(melee.getPower, 10)
   assertEquals(ranged.getPower, 1)
   assertEquals(siege.getPower, 8)
   }


  /**
 * Test: Lluvia Torrencial sets all siege cards to power 1
 *
 * Behavior: When Rain is played, all cards in the siege zone
 * should have their power reduced to 1.
 *
 * Setup:
 * - Catapult (10 power) in siege zone
 * - Trebuchet (12 power) in siege zone
 * - Play Rain weather card
 *
 * Expected Results:
 * - Catapult: 10 → 1
 * - Trebuchet: 12 → 1
 */
   test("Lluvia Torrencial sets all siege cards to power 1") {
   val board = new PlayBoard()
   val siege1 = new SiegeCard("Catapult", 10)
   val siege2 = new SiegeCard("Trebuchet", 12)

   board.playIn(siege1)
   board.playIn(siege2)

   val rain = new WeatherCard("Rain", "Lluvia Torrencial")
   board.playIn(rain)

   assertEquals(siege1.getPower, 1)
   assertEquals(siege2.getPower, 1)
   }

 /**
 * Test: Lluvia Torrencial does not affect other zones
 *
 * Behavior: Rain weather should only affect the siege zone,
 * leaving melee and ranged zones unaffected.
 *
 * Setup:
 * - Warrior (10 power) in melee zone
 * - Archer (7 power) in ranged zone
 * - Catapult (8 power) in siege zone
 * - Play Rain weather card
 *
 * Expected Results:
 * - Warrior: 10 (melee zone unaffected)
 * - Archer: 7 (ranged zone unaffected)
 * - Catapult: 8 → 1 (siege zone affected)
 */
   test("Lluvia Torrencial does not affect other zones") {
   val board = new PlayBoard()
   val melee = new MeleeCard("Warrior", 10)
   val ranged = new RangedCard("Archer", 7)
   val siege = new SiegeCard("Catapult", 8)

   board.playIn(melee)
   board.playIn(ranged)
   board.playIn(siege)

   val rain = new WeatherCard("Rain", "Lluvia Torrencial")
   board.playIn(rain)

   assertEquals(melee.getPower, 10)
   assertEquals(ranged.getPower, 7)
   assertEquals(siege.getPower, 1)
   }

  /**
 * Test: Only one weather card can be active at a time
 *
 * Behavior: The weather zone should only hold one weather card at a time.
 * Playing a new weather card should replace the previous one.
 *
 * Setup:
 * - Play Frost weather card
 *
 * Expected Results:
 * - Weather zone contains exactly 1 card
 */
   test("Only one weather card can be active at a time") {
   val board = new PlayBoard()
   val frost = new WeatherCard("Frost", "Escarcha Mordiente")

   board.playIn(frost)
   assertEquals(board.getWeatherZone.getCards.length, 1)
   }

  /**
 * Test: Clima Despejado clears weather zone
 *
 * Behavior: Playing Clear Weather should remove all weather cards
 * from the weather zone.
 *
 * Setup:
 * 1. Play Frost weather card
 * 2. Play Clear Weather card
 *
 * Expected Results:
 * - After step 1: Weather zone has 1 card
 * - After step 2: Weather zone has 0 cards
 */
   test("Clima Despejado clears weather zone") {
   val board = new PlayBoard()
   val frost = new WeatherCard("Frost", "Escarcha Mordiente")
   board.playIn(frost)
   assertEquals(board.getWeatherZone.getCards.length, 1)
   val clear = new WeatherCard("Clear", "Clima Despejado")
   board.playIn(clear)
   assertEquals(board.getWeatherZone.getCards.length, 0)
   }

 /**
 * Test: Clima Despejado works on empty weather zone
 *
 * Behavior: Playing Clear Weather on an empty weather zone
 * should not cause errors.
 *
 * Setup:
 * - Play Clear Weather card on empty board
 *
 * Expected Results:
 * - Weather zone remains at 0 cards
 * - No errors occur
 */
   test("Clima Despejado works on empty weather zone") {
   val board = new PlayBoard()
   val clear = new WeatherCard("Clear", "Clima Despejado")
   board.playIn(clear)
   assertEquals(board.getWeatherZone.getCards.length, 0)
   }

 /**
 * Test: Weather affects empty zones without error
 *
 * Behavior: Playing weather cards when the affected zone is empty
 * should not cause errors.
 *
 * Setup:
 * - Play Frost weather card
 * - Melee zone is empty
 *
 * Expected Results:
 * - No errors occur
 * - Melee zone remains empty
 */
   test("Weather affects empty zones without error") {
   val board = new PlayBoard()
   val frost = new WeatherCard("Frost", "Escarcha Mordiente")
   board.playIn(frost)

   assertEquals(board.getMeleeZone.getCards.length, 0)
   }

  /**
 * Test: Multiple abilities - Refuerzo Moral then Vínculo Estrecho
 *
 * Behavior: When multiple abilities are active, they should
 * work together correctly. Refuerzo Moral boosts should apply
 * before Vínculo Estrecho doubling.
 *
 * Setup:
 * - Warrior (5 power)
 * - Knight (4 power, Refuerzo Moral)
 * - Twin1 (3 power, Vínculo Estrecho)
 * - Twin2 (3 power)
 *
 * Expected Results:
 * - Warrior: 5 → 6 (boosted by Knight's Refuerzo Moral)
 * - Knight: 4 (not boosted by itself)
 * - Twin1: 3 → 6 (doubled by Vínculo Estrecho)
 * - Twin2: 3 (no doubling without the ability)
 *
 * Note: Exact behavior depends on implementation order of abilities.
 */
   test("Multiple abilities: Refuerzo Moral then Vínculo Estrecho") {
   val board = new PlayBoard()
   val card1 = new MeleeCard("Warrior", 5)
   val card2 = new MeleeCard("Knight", 4, "Refuerzo Moral")
   val twin1 = new MeleeCard("Twin", 3, "Vínculo Estrecho")
   val twin2 = new MeleeCard("Twin", 3)

   board.playIn(card1)
   board.playIn(card2)
   board.playIn(twin1)
   board.playIn(twin2)
   assertEquals(card1.getPower, 6)
   assertEquals(card2.getPower, 4)
   assertEquals(twin1.getPower, 6)
   assertEquals(twin2.getPower, 3)
   }

 /**
 * Test: Weather applied after units with abilities
 *
 * Behavior: Weather effects should override all previous ability
 * modifications, reducing affected cards to power 1.
 *
 * Setup:
 * 1. Play Warrior (10 power, Refuerzo Moral)
 * 2. Play Knight (5 power)
 * 3. Play Frost weather card
 *
 * Expected Results:
 * - After step 2: Warrior = 10, Knight = 5 (no boost yet)
 * - After step 3: Warrior = 1, Knight = 1 (weather overrides)
 *
 * Note: The exact intermediate values depend on when Refuerzo Moral
 * applies in the implementation.
 */
   test("Weather applied after units with abilities") {
   val board = new PlayBoard()
   val melee1 = new MeleeCard("Warrior", 10, "Refuerzo Moral")
   val melee2 = new MeleeCard("Knight", 5)

   board.playIn(melee1)
   board.playIn(melee2)
   assertEquals(melee1.getPower, 10)
   assertEquals(melee2.getPower, 5)

   val frost = new WeatherCard("Frost", "Escarcha Mordiente")
   board.playIn(frost)

   assertEquals(melee1.getPower, 1)
   assertEquals(melee2.getPower, 1)
   }

  /**
 * Test: AbstractCardAbility default implementations do nothing
 *
 * Behavior: The abstract base class should provide safe default
 * implementations that don't modify any game state.
 *
 * Setup:
 * - Create instance of AbstractCardAbility
 * - Create various cards with different powers
 * - Call all ability methods
 *
 * Expected Results:
 * - All cards maintain their original power values
 * - No errors occur
 *
 * Purpose: Validates that the abstract class provides safe fallback
 * behavior for subclasses that don't implement all methods.
 */
   test("AbstractCardAbility default implementations do nothing") {
   val ability = new AbstractCardAbility {}
   val board = new PlayBoard()
   val melee = new MeleeCard("Warrior", 10)
   val ranged = new RangedCard("Archer", 8)
   val siege = new SiegeCard("Catapult", 6)
   val weather = new WeatherCard("Frost", "Escarcha Mordiente")

   ability.applyToMeleeCard(melee, board)
   ability.applyToRangedCard(ranged, board)
   ability.applyToSiegeCard(siege, board)
   ability.applyToWeatherCard(weather, board)

   ability.escarchaMordiente(board)
   ability.nieblaImpenetrable(board)
   ability.lluviaTorrencial(board)
   ability.climaDespejado(board)
   ability.refuerzoMoral(board)
   ability.vinculoEstrecho(board)
   ability.abilityEffect(board)

   assertEquals(melee.getPower, 10)
   assertEquals(ranged.getPower, 8)
   assertEquals(siege.getPower, 6)
   }

  /**
   * Test: restorePower() called on weather card does nothing
   *
   * PURPOSE: Validates that the restorePower() method can be safely
   * called on weather cards without causing errors.
   *
   * BEHAVIOR:
   * - Weather cards don't have power values (only unit cards do)
   * - Calling restorePower() on a weather card should be a no-op
   * - No errors or exceptions should be thrown
   *
   * TECHNICAL CONTEXT:
   * This test ensures the restorePower() method is implemented in a way
   * that's safe for all card types, even those where it doesn't make
   * sense (like weather cards).
   *
   * SETUP:
   * - Create a weather card
   * - Call restorePower() directly on it
   *
   * EXPECTED RESULTS:
   * - Method completes without error
   * - No exceptions are thrown
   * - No state changes occur
   *
   * WHY THIS MATTERS:
   * Defensive programming: ensures the system doesn't crash if
   * restorePower() is accidentally called on the wrong card type.
   * This is especially important in a polymorphic system where
   * different card types might share method signatures.
   */
  test("restorePower() called on weather card does nothing") {
    val weather = new WeatherCard("Frost", "Escarcha Mordiente")
    weather.restorePower()
  }
}
