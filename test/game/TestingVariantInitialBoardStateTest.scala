package game

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions._

class TestingVariantInitialBoardStateTest {

  @Test def testBoard(): Unit = {
    println("board")
    assertEquals(RegularBoard, TestingVariantInitialBoardState.board)
  }

  @Test def testNextToPlay(): Unit = {
    println("nextToPlay")
    assertEquals(DarkGray, TestingVariantInitialBoardState.nextToPlay)
  }

  @Test def testPositionedPieces(): Unit = {
    println("positionedPieces")
    val expected = Map(RegularPosition("d8") -> game.pieces.darkgray.Empress,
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
      RegularPosition("e1") -> game.pieces.lightgray.Emperor)
    val actual = TestingVariantInitialBoardState.positionedPieces
    assertEquals(expected, actual)
  }

  @Test def testPrevState(): Unit = {
    println("prevState")
    val msg = "Initial board state should have null previous state"
    assertNull(TestingVariantInitialBoardState.prevState, msg)
  }

  @Test def testCapturedPieces(): Unit = {
    println("capturedPieces")
    val msg = "Initial board state should have no captured pieces"
    assert(TestingVariantInitialBoardState.capturedPieces.isEmpty, msg)
  }

  @Test def testIsInitial(): Unit = {
    println("isInitial")
    assert(TestingVariantInitialBoardState.isInitial,
      "Initial board state should be initial")
  }

  @Test def testPlyCount(): Unit = {
    println("plyCount")
    val expected = 0
    val actual = TestingVariantInitialBoardState.plyCount
    val msg = s"Ply count for initial board state should be $expected"
    assertEquals(expected, actual, msg)
  }

  @Test def testMoveCount(): Unit = {
    println("moveCount")
    val expected = 0
    val actual = TestingVariantInitialBoardState.moveCount
    val msg = s"Move count for initial board state should be $expected"
    assertEquals(expected, actual, msg)
  }

  @Test def testHasMovedFromInitial(): Unit = {
    println("hasMovedFromInitial")
    val pieces = TestingVariantInitialBoardState.positionedPieces.values
    pieces.foreach(piece => {
      val message = s"Piece $piece should not be moved from initial position"
      assert(!TestingVariantInitialBoardState.hasMovedFromInitial(piece),
        message)
    })
  }

}
