package model.board.side

import model.board.PlayBoard

/**
 * Represents the **top side** of the game board.
 *
 * This class defines the area where the **opponent’s cards** are played during the match.
 * It inherits all core functionality from [[PlayBoard]], which manages card zones such as
 * melee, ranged, siege, and weather zones.
 *
 * The `Top` board mirrors the [[Bottom]] side, ensuring both players
 * have symmetrical play areas for fair gameplay.
 */
class Top extends PlayBoard {

}
