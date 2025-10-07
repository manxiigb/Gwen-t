import munit.FunSuite
import scala.collection.mutable.ArrayBuffer

/**
 * Unit tests for the PlayBoard and card classes.
 *
 * This class uses MUnit to verify the behavior of the game board
 * when different types of cards are played. It tests that cards
 * are correctly added to their respective zones and that
 * multiple cards can be played simultaneously without errors.
 */
class BoardTesting extends FunSuite {

  /**
   * Test that playing a MeleeCard adds it to the melee zone.
   */
  test("Playing a MeleeCard") {
    val board = new PlayBoard
    val meleeCard = new MeleeCard("Swordsman", 5)
    meleeCard.play(board)
    assert(board.meleeZone.contains(meleeCard))
  }

  /**
   * Test that playing a RangedCard adds it to the ranged zone.
   */
  test("Playing a RangedCard") {
    val board = new PlayBoard
    val rangedCard = new RangedCard("Archer", 4)
    rangedCard.play(board)
    assert(board.rangedZone.contains(rangedCard))
  }

  /**
   * Test that playing a SiegeCard adds it to the siege zone.
   */
  test("Playing a SiegeCard") {
    val board = new PlayBoard
    val siegeCard = new SiegeCard("Catapult", 6)
    siegeCard.play(board)
    assert(board.siegeZone.contains(siegeCard))
  }

  /**
   * Test that playing a WeatherCard adds it to the weather zone.
   */
  test("Playing a WeatherCard") {
    val board = new PlayBoard
    val weatherCard = new WeatherCard("Rain", "Wet")
    weatherCard.play(board)
    assert(board.weatherZone.contains(weatherCard))
  }

  /**
   * Test that playing multiple cards updates all zones correctly.
   *
   * Verifies that:
   * - Multiple melee cards can be played.
   * - Each card type is added to its respective zone.
   * - Zones with no cards remain empty.
   */
  test("Playing multiple cards") {
    val board = new PlayBoard
    val melee = new MeleeCard("Swordsman", 5)
    val ranged = new RangedCard("Archer", 4)
    val melee2 = new MeleeCard("Knight", 6)
    val weather = new WeatherCard("Rain", "Wet")

    melee.play(board)
    ranged.play(board)
    melee2.play(board)
    weather.play(board)

    assertEquals(board.meleeZone.size, 2)
    assertEquals(board.rangedZone.size, 1)
    assertEquals(board.siegeZone.size, 0)
    assertEquals(board.weatherZone.size, 1)
  }
}
