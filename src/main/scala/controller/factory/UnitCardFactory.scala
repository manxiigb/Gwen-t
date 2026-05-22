package controller.factory

import model.card._
import model.card.unitcards._
import scala.util.Random

/**
 * Factory for generating unit cards (Melee, Ranged, Siege).
 *
 * Cards are created with:
 * - Random names (per type)
 * - Random power values
 * - Optional abilities (Moral Boost, Tight Bond)
 */
class UnitCardFactory extends CardFactory {

  private val meleeNames = Array(
    "Infantry", "Swordsman", "Warrior", "Knight", "Berserker",
  )

  private val rangedNames = Array(
    "Archer", "Crossbowman", "Longbowman", "Sniper", "Hunter",
  )

  private val siegeNames = Array(
    "Catapult", "Trebuchet", "Ballista", "Cannon", "Ram",
  )

  /**
   * Creates a random unit card of any type.
   */
  override def make(random: Random): TCard = {
    random.nextInt(3) match {
      case 0 => createMeleeCard(random)
      case 1 => createRangedCard(random)
      case 2 => createSiegeCard(random)
    }
  }

  /**
   * Builds a melee card with random name, power, and optional ability.
   */
  private def createMeleeCard(random: Random): MeleeCard = {
    val name = meleeNames(random.nextInt(meleeNames.length))
    val power = random.nextInt(10) + 1
    val ability = getRandomUnitAbility(random)
    if ability.isEmpty then new MeleeCard(name, power)
    else new MeleeCard(name, power, ability)
  }

  /**
   * Builds a ranged card with random name, power, and optional ability.
   */
  private def createRangedCard(random: Random): RangedCard = {
    val name = rangedNames(random.nextInt(rangedNames.length))
    val power = random.nextInt(8) + 1
    val ability = getRandomUnitAbility(random)
    if ability.isEmpty then new RangedCard(name, power)
    else new RangedCard(name, power, ability)
  }

  /**
   * Builds a siege card with random name, power, and optional ability.
   */
  private def createSiegeCard(random: Random): SiegeCard = {
    val name = siegeNames(random.nextInt(siegeNames.length))
    val power = random.nextInt(6) + 1
    val ability = getRandomUnitAbility(random)
    if ability.isEmpty then new SiegeCard(name, power)
    else new SiegeCard(name, power, ability)
  }

  /**
   * Randomly selects a unit-card ability, or returns empty string (no ability).
   */
  private def getRandomUnitAbility(random: Random): String = {
    random.nextInt(4) match {
      case 0 => "Refuerzo Moral"
      case 1 => "Vinculo Estrecho"
      case _ => ""
    }
  }
}
