package model.card

import model.board.TBoard
import model.card.unitcards.{MeleeCard, RangedCard, SiegeCard}
import model.card.effects.TCardAbility

/**
 * Represents a weather card in the game.
 *
 * Weather cards have special effects that impact entire rows of units
 * (melee, ranged, or siege). Each type of weather ability affects a 
 * specific row by reducing the power of all units in it, or by clearing 
 * all weather effects.
 *
 * The supported weather abilities are:
 *  - **"Escarcha Mordiente"** → affects melee row (reduces power to 1)
 *  - **"Niebla Impenetrable"** → affects ranged row (reduces power to 1)
 *  - **"Lluvia Torrencial"** → affects siege row (reduces power to 1)
 *  - **"Clima Despejado"** → removes all weather effects from the board
 *
 * @param name     The name of the weather card.
 * @param ability  The ability or weather effect of the card.
 */
class WeatherCard(name: String, ability: String) extends abstractCard(name, ability) {

  /**
   * Auxiliary constructor for creating a WeatherCard without an ability.
   *
   * @param name The name of the weather card.
   */
  def this(name: String) = {
    this(name, "")
  }

  /**
   * Plays the weather card on the board, placing it in the weather zone.
   *
   * @param board The game board where the card is played.
   */
  override def play(board: TBoard): Unit = {
    board.playInWeather(this)
  }

  /**
   * Accepts an ability effect that targets this weather card.
   *
   * @param ability The card ability being applied.
   * @param board   The game board context.
   */
  override def acceptAbility(ability: TCardAbility, board: TBoard): Unit = {
    ability.applyToWeatherCard(this, board)
  }

  /**
   * Executes the weather card's effect depending on its ability.
   *
   * @param board The current game board.
   */
  override def abilityEffect(board: TBoard): Unit = {
    if (ability == "Escarcha Mordiente") {
      escarchaMordiente(board)
    } else if (ability == "Niebla Impenetrable") {
      nieblaImpenetrable(board)
    } else if (ability == "Lluvia Torrencial") {
      lluviaTorrencial(board)
    } else if (ability == "Clima Despejado") {
      climaDespejado(board)
    }
  }

  /**
   * Applies the "Escarcha Mordiente" effect: reduces the power
   * of all melee cards to 1.
   *
   * @param board The current game board.
   */
  override def escarchaMordiente(board: TBoard): Unit = {
    board.getMeleeZone.getCards.foreach { card =>
      card.acceptAbility(this, board)
    }
  }

  /**
   * Applies the "Niebla Impenetrable" effect: reduces the power
   * of all ranged cards to 1.
   *
   * @param board The current game board.
   */
  override def nieblaImpenetrable(board: TBoard): Unit = {
    board.getRangedZone.getCards.foreach { card =>
      card.acceptAbility(this, board)
    }
  }

  /**
   * Applies the "Lluvia Torrencial" effect: reduces the power
   * of all siege cards to 1.
   *
   * @param board The current game board.
   */
  override def lluviaTorrencial(board: TBoard): Unit = {
    board.getSiegeZone.getCards.foreach { card =>
      card.acceptAbility(this, board)
    }
  }

  /**
   * Applies the "Clima Despejado" effect: restores the power of all
   * unit cards to their original value and removes all weather effects.
   *
   * @param board The current game board.
   */
  override def climaDespejado(board: TBoard): Unit = {
    board.getMeleeZone.getCards.foreach(_.restorePower())
    board.getRangedZone.getCards.foreach(_.restorePower())
    board.getSiegeZone.getCards.foreach(_.restorePower())

    board.getWeatherZone.getCards.clear()
  }

  /**
   * Applies the effect of "Escarcha Mordiente" to a melee card.
   *
   * @param card  The melee card affected.
   * @param board The current game board.
   */
  override def applyToMeleeCard(card: MeleeCard, board: TBoard): Unit = {
    if (ability == "Escarcha Mordiente") {
      card.setPower(1)
    }
  }

  /**
   * Applies the effect of "Niebla Impenetrable" to a ranged card.
   *
   * @param card  The ranged card affected.
   * @param board The current game board.
   */
  override def applyToRangedCard(card: RangedCard, board: TBoard): Unit = {
    if (ability == "Niebla Impenetrable") {
      card.setPower(1)
    }
  }

  /**
   * Applies the effect of "Lluvia Torrencial" to a siege card.
   *
   * @param card  The siege card affected.
   * @param board The current game board.
   */
  override def applyToSiegeCard(card: SiegeCard, board: TBoard): Unit = {
    if (ability == "Lluvia Torrencial") {
      card.setPower(1)
    }
  }

  /**
   * Applies the effect of "Clima Despejado" to another weather card,
   * removing all active weather effects from the board.
   *
   * @param card  The weather card affected.
   * @param board The current game board.
   */
  override def applyToWeatherCard(card: WeatherCard, board: TBoard): Unit = {
    if (ability == "Clima Despejado") {
      board.getWeatherZone.getCards.clear()
    }
  }

  /**
   * Returns a string representation of the weather card.
   *
   * @return A string describing the weather card.
   */
  override def toString: String = s"WeatherCard($name, $ability)"
}
