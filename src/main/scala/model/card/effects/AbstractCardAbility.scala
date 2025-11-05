package model.card.effects

import model.board.TBoard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.WeatherCard

/**
 * Base class for all card ability implementations.
 *
 * This abstract class provides default (empty) implementations for all methods
 * defined in the [[TCardAbility]] trait. It serves as a convenient superclass
 * for concrete ability classes, allowing them to override only the methods
 * that are relevant to their specific behavior.
 *
 * For example:
 * - [[RefuerzoMoral]] overrides only methods that affect unit cards.
 * - [[VinculoEstrecho]] overrides methods to double the power of specific units.
 *
 * Subclasses should implement only the necessary logic while inheriting
 * this structure to maintain consistency across all ability types.
 */
abstract class AbstractCardAbility extends TCardAbility {

  /** Default implementation — does nothing. */
  override def abilityEffect(board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def applyToMeleeCard(card: MeleeCard, board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def applyToRangedCard(card: RangedCard, board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def applyToSiegeCard(card: SiegeCard, board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def applyToWeatherCard(card: WeatherCard, board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def escarchaMordiente(board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def nieblaImpenetrable(board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def lluviaTorrencial(board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def climaDespejado(board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def refuerzoMoral(board: TBoard): Unit = {}

  /** Default implementation — does nothing. */
  override def vinculoEstrecho(board: TBoard): Unit = {}
}
