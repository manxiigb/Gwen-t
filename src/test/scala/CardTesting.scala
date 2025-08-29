import munit.FunSuite

/**
 * Unit tests for the `UnitCard` and `WeatherCard` classes using MUnit.
 *
 * This suite validates:
 *  - Correct construction of cards
 *  - Attribute assignments (name, range, force, power)
 *  - That incorrect values do not match expected ones
 */
class CardTesting extends FunSuite {

  /**
   * Test the constructor of `UnitCard`.
   *
   * Ensures that:
   *  - The attributes `name`, `range`, and `force` are correctly assigned
   *  - Wrong values do not match (`assertNotEquals` cases)
   */
  test("UnitCard test constructor") {
    val Card1 = new UnitCard("Berserker", "Melee", 18)

    // Expected values
    assertEquals(Card1.name, "Berserker")
    assertEquals(Card1.range, "Melee")
    assertEquals(Card1.force, 18)

    // Negative tests (ensuring values are not mismatched)
    assertNotEquals(Card1.name, "Warrior")
    assertNotEquals(Card1.force, 39)
  }

  /**
   * Test the constructor of `WeatherCard`.
   *
   * Ensures that:
   *  - The attributes `name` and `power` are correctly assigned
   *  - Wrong values do not match (`assertNotEquals` cases)
   */
  test("WeatherCard test constructor") {
    val Card1 = new WeatherCard("Thunder", "Explosion")

    // Expected values
    assertEquals(Card1.name, "Thunder")
    assertEquals(Card1.power, "Explosion")

    // Negative tests
    assertNotEquals(Card1.name, "Sunny")
    assertNotEquals(Card1.power, "Blindness")
  }

  /**
   * Hook executed before each test.
   *
   * Currently does nothing, but can be used to reset state
   * or initialize shared objects if future tests require setup.
   */
  override def beforeEach(context: BeforeEach): Unit = {
    // No setup required for these simple constructor tests
  }
}
