package model.card.effects

import model.board.TBoard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}

/**
 * Represents the "Moral Boost" card ability.
 *
 * This ability increases the power of all allied unit cards in the same row
 * (melee, ranged, or siege) by +1 for each card that provides this effect.
 *
 * The effect is cumulative — multiple "Moral Boost" cards in the same row
 * will stack, providing additional bonuses.
 *
 * For example:
 * - If two cards with "Moral Boost" are in the same row,
 *   each other card in that row gains +2 total power.
 */
class RefuerzoMoral extends AbstractCardAbility {

  /**
   * Applies the "Moral Boost" effect to a melee card.
   * Increases the card's power by +1.
   *
   * @param card the melee card receiving the boost.
   * @param board the current game board (unused directly but required for interface consistency).
   */
  override def applyToMeleeCard(card: MeleeCard, board: TBoard): Unit = {
    card.setPower(card.getPower + 1)
  }

  /**
   * Applies the "Moral Boost" effect to a ranged card.
   * Increases the card's power by +1.
   *
   * @param card the ranged card receiving the boost.
   * @param board the current game board (unused directly but required for interface consistency).
   */
  override def applyToRangedCard(card: RangedCard, board: TBoard): Unit = {
    card.setPower(card.getPower + 1)
  }

  /**
   * Applies the "Moral Boost" effect to a siege card.
   * Increases the card's power by +1.
   *
   * @param card the siege card receiving the boost.
   * @param board the current game board (unused directly but required for interface consistency).
   */
  override def applyToSiegeCard(card: SiegeCard, board: TBoard): Unit = {
    card.setPower(card.getPower + 1)
  }
}
