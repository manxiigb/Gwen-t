package model.card.effects

import model.board.TBoard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.WeatherCard

/**
 * Represents a general interface for all card abilities in the game.
 *
 * This trait defines the structure for how abilities interact with
 * different types of cards (unit cards and weather cards) and how
 * they apply their effects to the game board.
 *
 * Implementations of this trait define specific behaviors, such as
 * weather effects or unit-boosting effects, depending on the ability type.
 */
trait TCardAbility {

  /**
   * Executes the main effect of the ability on the given board.
   *
   * @param board the game board where the ability is applied.
   */
  def abilityEffect(board: TBoard): Unit

  /**
   * Applies the ability to a melee card.
   *
   * @param card the melee card being affected.
   * @param board the current game board.
   */
  def applyToMeleeCard(card: MeleeCard, board: TBoard): Unit

  /**
   * Applies the ability to a ranged card.
   *
   * @param card the ranged card being affected.
   * @param board the current game board.
   */
  def applyToRangedCard(card: RangedCard, board: TBoard): Unit

  /**
   * Applies the ability to a siege card.
   *
   * @param card the siege card being affected.
   * @param board the current game board.
   */
  def applyToSiegeCard(card: SiegeCard, board: TBoard): Unit

  /**
   * Applies the ability to a weather card.
   *
   * @param card the weather card being affected.
   * @param board the current game board.
   */
  def applyToWeatherCard(card: WeatherCard, board: TBoard): Unit

  /**
   * Executes the "Biting Frost" weather effect.
   *
   * Typically reduces the power of all melee units on the board to 1.
   *
   * @param board the current game board.
   */
  def escarchaMordiente(board: TBoard): Unit

  /**
   * Executes the "Impenetrable Fog" weather effect.
   *
   * Typically reduces the power of all ranged units on the board to 1.
   *
   * @param board the current game board.
   */
  def nieblaImpenetrable(board: TBoard): Unit

  /**
   * Executes the "Torrential Rain" weather effect.
   *
   * Typically reduces the power of all siege units on the board to 1.
   *
   * @param board the current game board.
   */
  def lluviaTorrencial(board: TBoard): Unit

  /**
   * Executes the "Clear Weather" effect.
   *
   * Restores the original power of all units and clears all weather cards
   * from the weather zone.
   *
   * @param board the current game board.
   */
  def climaDespejado(board: TBoard): Unit

  /**
   * Executes the "Moral Boost" effect.
   *
   * Increases the power of all friendly units in the same row
   * (except the card providing the boost).
   *
   * @param board the current game board.
   */
  def refuerzoMoral(board: TBoard): Unit

  /**
   * Executes the "Tight Bond" effect.
   *
   * Doubles the power of all cards with the same name
   * as the triggering card in the same row.
   *
   * @param board the current game board.
   */
  def vinculoEstrecho(board: TBoard): Unit
}
