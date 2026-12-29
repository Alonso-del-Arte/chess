package game

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions._

class InitialBoardStateTest {

  @Test def testBoard(): Unit = {
    println("board")
    assertEquals(RegularBoard, InitialBoardState.board)
  }

  @Test def testNextToPlay(): Unit = {
    println("nextToPlay")
    assertEquals(White, InitialBoardState.nextToPlay)
  }

  @Test def testPositionedPieces(): Unit = {
    println("positionedPieces")
    val expected = Map(RegularPosition("a8") -> game.pieces.black.QueenSideRook,
      RegularPosition("b8") -> game.pieces.black.QueenSideKnight,
      RegularPosition("c8") -> game.pieces.black.QueenSideBishop,
      RegularPosition("d8") -> game.pieces.black.Queen,
      RegularPosition("e8") -> game.pieces.black.King,
      RegularPosition("f8") -> game.pieces.black.KingSideBishop,
      RegularPosition("g8") -> game.pieces.black.KingSideKnight,
      RegularPosition("h8") -> game.pieces.black.KingSideRook,
      RegularPosition("a7") -> game.pieces.black.QueenSideRookPawn,
      RegularPosition("b7") -> game.pieces.black.QueenSideKnightPawn,
      RegularPosition("c7") -> game.pieces.black.QueenSideBishopPawn,
      RegularPosition("d7") -> game.pieces.black.QueenPawn,
      RegularPosition("e7") -> game.pieces.black.KingPawn,
      RegularPosition("f7") -> game.pieces.black.KingSideBishopPawn,
      RegularPosition("g7") -> game.pieces.black.KingSideKnightPawn,
      RegularPosition("h7") -> game.pieces.black.KingSideRookPawn,
      RegularPosition("a2") -> game.pieces.white.QueenSideRookPawn,
      RegularPosition("b2") -> game.pieces.white.QueenSideKnightPawn,
      RegularPosition("c2") -> game.pieces.white.QueenSideBishopPawn,
      RegularPosition("d2") -> game.pieces.white.QueenPawn,
      RegularPosition("e2") -> game.pieces.white.KingPawn,
      RegularPosition("f2") -> game.pieces.white.KingSideBishopPawn,
      RegularPosition("g2") -> game.pieces.white.KingSideKnightPawn,
      RegularPosition("h2") -> game.pieces.white.KingSideRookPawn,
      RegularPosition("a1") -> game.pieces.white.QueenSideRook,
      RegularPosition("b1") -> game.pieces.white.QueenSideKnight,
      RegularPosition("c1") -> game.pieces.white.QueenSideBishop,
      RegularPosition("d1") -> game.pieces.white.Queen,
      RegularPosition("e1") -> game.pieces.white.King,
      RegularPosition("f1") -> game.pieces.white.KingSideBishop,
      RegularPosition("g1") -> game.pieces.white.KingSideKnight,
      RegularPosition("h1") -> game.pieces.white.KingSideRook)
    val actual = InitialBoardState.positionedPieces
    assertEquals(expected, actual)
  }

  @Test def testPrevState(): Unit = {
    println("prevState")
    val msg = "Initial board state should have null previous state"
    assertNull(InitialBoardState.prevState, msg)
  }

  @Test def testCapturedPieces(): Unit = {
    println("capturedPieces")
    val msg = "Initial board state should have no captured pieces"
    assert(InitialBoardState.capturedPieces.isEmpty, msg)
  }

  @Test def testIsInitial(): Unit = {
    println("isInitial")
    assert(InitialBoardState.isInitial, "Initial board state should be initial")
  }

  @Test def testPlyCount(): Unit = {
    println("plyCount")
    val expected = 0
    val actual = InitialBoardState.plyCount
    val msg = s"Ply count for initial board state should be $expected"
    assertEquals(expected, actual, msg)
  }

  @Test def testMoveCount(): Unit = {
    println("moveCount")
    val expected = 0
    val actual = InitialBoardState.moveCount
    val msg = s"Move count for initial board state should be $expected"
    assertEquals(expected, actual, msg)
  }

  @Test def testHasMovedFromInitial(): Unit = {
    println("hasMovedFromInitial")
    val pieces = InitialBoardState.positionedPieces.values
    pieces.foreach(piece => {
      val message = s"Piece $piece should not be moved from initial position"
      assert(!InitialBoardState.hasMovedFromInitial(piece), message)
    })
  }

  @Test def testReferentialEquality(): Unit = {
    assert(InitialBoardState.equals(InitialBoardState),
      "Initial board state should be equal to itself")
  }

  @Test def testNotEqualsNull(): Unit = {
    assertNotEquals(InitialBoardState, null)
  }

  @Test def testNotEqualsDiffClass(): Unit = {
    val obj = BoardStateTest.passThrough(this)
    val msg = s"Initial board state should not equal ${this.toString}"
    assert(!InitialBoardState.equals(obj), msg)
  }

  @Test def testNotEqualsDiffState(): Unit = {
    val msg = "Regular initial should not match testing variant initial"
    assert(!InitialBoardState.equals(TestingVariantInitialBoardState), msg)
  }

  // TODO: Write more tests for equals()

  @Test def testHashCode(): Unit = {
    val expected = 0
    val actual = InitialBoardState.hashCode
    assertEquals(expected, actual)
  }

  private object MockInitialBoardState extends BoardState(RegularBoard, Black,
    Map(new RegularPosition(1, 1) -> game.pieces.white.QueenSideRook,
      new RegularPosition(2, 1) -> game.pieces.white.QueenSideKnight,
      new RegularPosition(3, 1) -> game.pieces.white.QueenSideBishop,
      new RegularPosition(4, 1) -> game.pieces.white.Queen,
      new RegularPosition(5, 1) -> game.pieces.white.King,
      new RegularPosition(6, 1) -> game.pieces.white.KingSideBishop,
      new RegularPosition(7, 1) -> game.pieces.white.KingSideKnight,
      new RegularPosition(8, 1) -> game.pieces.white.KingSideRook,
      new RegularPosition(1, 2) -> game.pieces.white.QueenSideRookPawn,
      new RegularPosition(2, 2) -> game.pieces.white.QueenSideKnightPawn,
      new RegularPosition(3, 2) -> game.pieces.white.QueenSideBishopPawn,
      new RegularPosition(4, 2) -> game.pieces.white.QueenPawn,
      new RegularPosition(5, 2) -> game.pieces.white.KingPawn,
      new RegularPosition(6, 2) -> game.pieces.white.KingSideBishopPawn,
      new RegularPosition(7, 2) -> game.pieces.white.KingSideKnightPawn,
      new RegularPosition(8, 2) -> game.pieces.white.KingSideRookPawn,
      new RegularPosition(1, 7) -> game.pieces.black.QueenSideRookPawn,
      new RegularPosition(2, 7) -> game.pieces.black.QueenSideKnightPawn,
      new RegularPosition(3, 7) -> game.pieces.black.QueenSideBishopPawn,
      new RegularPosition(4, 7) -> game.pieces.black.QueenPawn,
      new RegularPosition(5, 7) -> game.pieces.black.KingPawn,
      new RegularPosition(6, 7) -> game.pieces.black.KingSideBishopPawn,
      new RegularPosition(7, 7) -> game.pieces.black.KingSideKnightPawn,
      new RegularPosition(8, 7) -> game.pieces.black.KingSideRookPawn,
      new RegularPosition(1, 8) -> game.pieces.black.QueenSideRook,
      new RegularPosition(2, 8) -> game.pieces.black.QueenSideKnight,
      new RegularPosition(3, 8) -> game.pieces.black.QueenSideBishop,
      new RegularPosition(4, 8) -> game.pieces.black.Queen,
      new RegularPosition(5, 8) -> game.pieces.black.King,
      new RegularPosition(6, 8) -> game.pieces.black.KingSideBishop,
      new RegularPosition(7, 8) -> game.pieces.black.KingSideKnight,
      new RegularPosition(8, 8) -> game.pieces.black.KingSideRook), null) {

    override def isInitial: Boolean = true

    override def plyCount: Int = 0

    override def moveCount: Int = 0

  }

}
