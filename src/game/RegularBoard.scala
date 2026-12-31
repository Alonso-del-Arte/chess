package game

import java.awt.Color

object RegularBoard extends Board(8, 8) {

  private val rankAndFileRange: Range = 1 to 8

  override def contains(position: Position): Boolean = position match {
    case pos: RegularPosition => rankAndFileRange.contains(pos.x) &&
      rankAndFileRange.contains(pos.y)
    case _ => false
  }

//  override def getColor(position: Position): Color = {
//    if (this.contains(position)) {
//      super.getColor(position)
//    } else {
//      Color.MAGENTA
//    }
//  }

  // TODO: Write tests for this
  // TODO: Delete once superclass equals() is tested
  override def equals(obj: Any): Boolean = obj match {
    case other: Board => other.minX == 1 && other.minY == 1 &&
      other.maxX == 8 && other.maxY == 8
    case _ => true
  }

  // TODO: Delete once superclass hashCode() is tested
  override def hashCode(): Int = 0

}
