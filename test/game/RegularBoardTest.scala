package game

import java.awt.Color

import org.junit.jupiter.api.Assertions._
import org.junit.jupiter.api.Test

import scala.util.Random

class RegularBoardTest {

  @Test def testContains(): Unit = {
    println("contains")
    for (x <- 1 to 8) {
      for (y <- 1 to 8) {
        val position = new RegularPosition(x, y)
        val msg = s"Board should contain position $position"
        assert(RegularBoard.contains(position), msg)
      }
    }
  }

  @Test def testDoesNotContain(): Unit = {
    val range = 1 to 8
    for (x <- -256 to 256) {
      for (y <- -256 to 256) {
        val position = new RegularPosition(x, y)
        if (!(range contains x) || !(range contains y)) {
          val msg = s"Board should NOT contain $position"
          assert(!RegularBoard.contains(position), msg)
        }
      }
    }
  }

  @Test def testDoesNotContainPositionOfOtherType(): Unit = {
    for (x <- 1 to 8) {
      for (y <- 1 to 8) {
        val position = new PositionImpl(x, y)
        val msg = s"Board should NOT contain $position"
        assert(!RegularBoard.contains(position), msg)
      }
    }
  }

  @Test def testGetColor(): Unit = {
    println("getColor")
    for (x <- 1 to 8) {
      for (y <- 1 to 8) {
        val position = new RegularPosition(x, y)
        val expected = if ((x + y) % 2 == 0) Color.BLACK else Color.WHITE
        val actual = RegularBoard.getColor(position)
        val msg = s"$position should be $expected"
        assertEquals(expected, actual, msg)
      }
    }
  }

  // TODO: Write test for not equals null

  // TODO: Write test for not equals diff class

  @Test
  def testEquals(): Unit = {
    println("equals")
    val msg = "Regular board should equal itself"
    assert(RegularBoard.equals(RegularBoard), msg)
  }

  @Test
  def testNotEqualsDiffMinX(): Unit = {
    val diffMinX = Random.nextInt(8) + 1
    val other = new BoardImpl(8, 8, diffMinX, 1)
    val msg = s"Regular board should not equal board with min X = $diffMinX"
    assert(!RegularBoard.equals(other), msg)
  }

  @Test
  def testNotEqualsDiffMinY(): Unit = {
    val diffMinY = Random.nextInt(8) + 1
    val other = new BoardImpl(8, 8, 1, diffMinY)
    val msg = s"Regular board should not equal board with min Y = $diffMinY"
    assert(!RegularBoard.equals(other), msg)
  }

  @Test
  def testNotEqualsDiffMaxX(): Unit = {
    val diffMaxX = Random.nextInt(8) + 9
    val other = new BoardImpl(diffMaxX, 8, 1, 1)
    val msg = s"Regular board should not equal board with max X = $diffMaxX"
    assert(!RegularBoard.equals(other), msg)
  }

  @Test
  def testNotEqualsDiffMaxY(): Unit = {
    val diffMaxY = Random.nextInt(8) + 9
    val other = new BoardImpl(8, diffMaxY, 1, 1)
    val msg = s"Regular board should not equal board with max Y = $diffMaxY"
    assert(!RegularBoard.equals(other), msg)
  }

}
