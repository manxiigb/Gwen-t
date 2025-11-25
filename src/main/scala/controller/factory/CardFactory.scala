package controller.factory

import model.card.TCard
import scala.util.Random

/**
 * Base factory trait for creating cards.
 *
 * Implementing classes define how to create specific types of cards.
 */
trait CardFactory {
  /**
   * Creates a random card based on factory-specific rules.
   *
   * @param random the random number generator to use
   * @return a newly created card
   */
  def make(random: Random): TCard
}