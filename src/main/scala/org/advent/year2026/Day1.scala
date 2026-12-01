package org.advent.year2026

import org.advent.utils.Problem

object Day1 extends Problem[List[(String, Int)]](2026, 1) {
  override def setup(input: List[String]): List[(String, Int)] = input.groupMapReduce(identity)(_ => 1)(_+_).toList.sortBy(_._2)

  override def solution1(data: List[(String, Int)]): Long = data.reverse.take(3).map(_._1.toInt).product

  override def solution2(data: List[(String, Int)]): Long = data.take(3).map(_._1.toInt).product
}
