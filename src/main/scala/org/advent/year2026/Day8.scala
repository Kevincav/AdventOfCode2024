package org.advent.year2026

import org.advent.utils.Problem

import scala.annotation.tailrec

case class PassPasswordWord(word: String, startingPosition: Long, length: Long)

object Day8 extends Problem[PassPasswordWord](2026, 8) {
  private def getLetterByIndex(seed: String, startingIndex: Long): Char = {
    @tailrec
    def loop(index: Long, seed: Long, iteration: Long): Long = if (index < seed) index else {
      val newindex = seed + (iteration * (iteration - 1)) / 2
      loop(if (index < newindex) index else newindex + 2 * iteration - 2 - index, seed, iteration - 1)
    }

    seed(loop(startingIndex, seed.length, Math.ceil((Math.sqrt(1 + 8 * (startingIndex - seed.length + 1)) - 1) / 2).toLong).toInt)
  }

  override def setup(input: List[String]): PassPasswordWord =
    PassPasswordWord(input.head.split(' ').last, input(1).split(' ').last.toLong, input.last.split(' ').last.toLong)

  override def solution1(data: PassPasswordWord): String = 
    (data.startingPosition - 1 until data.startingPosition + data.length - 1).map(i => getLetterByIndex(data.word, i)).mkString

  override def solution2(data: PassPasswordWord): String = solution1(data.copy(startingPosition = data.startingPosition + 100000000000000L))
}
