package model.card.effects

import model.board.TBoard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}

/**
 * Represents the "Tight Bond" (Vínculo Estrecho) ability.
 *
 * This ability doubles the power of all unit cards that share the same name
 * as the card that triggered the effect. It is typically used to strengthen
 * cards when multiple copies of the same unit are on the battlefield.
 *
 * The effect applies to all unit card types (melee, ranged, and siege).
 *
 * @param name the name of the card that triggered the Tight Bond ability.
 */
class VinculoEstrecho(name: String) extends AbstractCardAbility {

  /**
   * Applies the Tight Bond effect to a melee card.
   *
   * If the melee card has the same name as the triggering card,
   * its power is doubled.
   *
   * @param card the melee card being affected.
   * @param board the current game board.
   */
  override def applyToMeleeCard(card: MeleeCard, board: TBoard): Unit = {
    if (card.getName == name) {
      card.setPower(card.getPower * 2)
    }
  }

  /**
   * Applies the Tight Bond effect to a ranged card.
   *
   * If the ranged card has the same name as the triggering card,
   * its power is doubled.
   *
   * @param card the ranged card being affected.
   * @param board the current game board.
   */
  override def applyToRangedCard(card: RangedCard, board: TBoard): Unit = {
    if (card.getName == name) {
      card.setPower(card.getPower * 2)
    }
  }

  /**
   * Applies the Tight Bond effect to a siege card.
   *
   * If the siege card has the same name as the triggering card,
   * its power is doubled.
   *
   * @param card the siege card being affected.
   * @param board the current game board.
   */
  override def applyToSiegeCard(card: SiegeCard, board: TBoard): Unit = {
    if (card.getName == name) {
      card.setPower(card.getPower * 2)
    }
  }
}
