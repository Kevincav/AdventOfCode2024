package org.advent.year2026

import org.advent.utils.Problem

import scala.annotation.tailrec

object Day11 extends Problem[List[String]](2026, 11) {
  override def setup(input: List[String]): List[String] = input

  override def solution1(data: List[String]): Long = {
    def getAccumulatedValue(input: String, acc: Long = 0): Long = input match {
      case s"acc = acc + $value if acc < $compare" => if (acc < compare.toLong) acc + value.toLong else acc
      case s"acc = acc + $value if acc > $compare" => if (acc > compare.toLong) acc + value.toLong else acc
      case s"acc = $value - acc if acc < $compare" => if (acc < compare.toLong) value.toLong - acc else acc
      case s"acc = $value - acc if acc > $compare" => if (acc > compare.toLong) value.toLong - acc else acc
      case s"acc = acc + $value" => acc + value.toLong
      case s"acc = $value - acc" => value.toLong - acc
      case _ => acc
    }

    data.foldLeft(2026L)((acc, row) => getAccumulatedValue(row, acc))
  }

  override def solution2(data: List[String]): Long = {
    @tailrec
    def getAccumulatedValueReversed(input: List[String], results: Set[Long]): Set[Long] = input match {
      case Nil => results
      case x :: xs => val nextResults = results.flatMap { idx =>
        x match {
          case s"acc = acc + $value if acc < $compare" =>
            Set(Option.when(idx - value.toLong < compare.toLong)(idx - value.toLong), Option.when(idx >= compare.toLong)(idx)).flatten
          case s"acc = acc + $value if acc > $compare" =>
            Set(Option.when(idx - value.toLong > compare.toLong)(idx - value.toLong), Option.when(idx <= compare.toLong)(idx)).flatten
          case s"acc = $value - acc if acc < $compare" =>
            Set(Option.when(value.toLong - idx < compare.toLong)(value.toLong - idx), Option.when(idx >= compare.toLong)(idx)).flatten
          case s"acc = $value - acc if acc > $compare" =>
            Set(Option.when(value.toLong - idx > compare.toLong)(value.toLong - idx), Option.when(idx <= compare.toLong)(idx)).flatten
          case s"acc = acc + $value" => Set(idx - value.toLong)
          case s"acc = $value - acc" => Set(value.toLong - idx)
          case _ => Set(idx)
        }
      }
        getAccumulatedValueReversed(xs, nextResults)
    }

    getAccumulatedValueReversed(data.reverse, Set(2026L)).size
  }
}
