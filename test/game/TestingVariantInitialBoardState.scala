package game

import game.pieces.Piece

/**
 * The initial board state for a testing variant. The sides are Dark Gray and
 * Light Gray. Each side gets one each of an emperor, an empress, a pointy hat
 * guy, a horse and a tower, and five pawns.
 */
object TestingVariantInitialBoardState extends BoardState(RegularBoard, DarkGray,
  Map(RegularPosition("d8") -> game.pieces.darkgray.Empress,
    RegularPosition("e8") -> game.pieces.darkgray.Emperor,
    RegularPosition("f8") -> game.pieces.darkgray.PointyHatGuy,
    RegularPosition("g8") -> game.pieces.darkgray.Horse,
    RegularPosition("h8") -> game.pieces.darkgray.Tower,
    RegularPosition("d7") -> game.pieces.darkgray.EmpressesPawn,
    RegularPosition("e7") -> game.pieces.darkgray.EmperorsPawn,
    RegularPosition("f7") -> game.pieces.darkgray.PointyHatGuysPawn,
    RegularPosition("g7") -> game.pieces.darkgray.HorsesPawn,
    RegularPosition("h7") -> game.pieces.darkgray.TowersPawn,
    RegularPosition("a2") -> game.pieces.lightgray.TowersPawn,
    RegularPosition("b2") -> game.pieces.lightgray.HorsesPawn,
    RegularPosition("c2") -> game.pieces.lightgray.PointyHatGuysPawn,
    RegularPosition("d2") -> game.pieces.lightgray.EmpressesPawn,
    RegularPosition("e2") -> game.pieces.lightgray.EmperorsPawn,
    RegularPosition("a1") -> game.pieces.lightgray.Tower,
    RegularPosition("b1") -> game.pieces.lightgray.Horse,
    RegularPosition("c1") -> game.pieces.lightgray.PointyHatGuy,
    RegularPosition("d1") -> game.pieces.lightgray.Empress,
    RegularPosition("e1") -> game.pieces.lightgray.Emperor), null) {

  override def isInitial: Boolean = true

  /**
   * Gives the number of plies in the game so far.
   * @return Always 0, since this is an initial board state.
   */
  override def plyCount: Int = 0

  /**
   * Gives the number of moves in the game so far.
   * @return Always 0, since this is an initial board state.
   */
  override def moveCount: Int = 0

  override def hasMovedFromInitial(piece: Piece): Boolean = false

}

