package org.advent.year2026

import org.advent.utils.Problem

import scala.annotation.tailrec

object Day2 extends Problem[String](2026, 2) {
  private val input = LazyList.continually("roygbv").flatten.zipWithIndex

  override def setup(input: List[String]): String = input.head

  override def solution1(data: String): Long = {
    @tailrec
    def traverse(inputString: LazyList[(Char, Int)], program: List[Char]): Long = program match {
      case Nil => inputString.head._2
      case x :: xs => traverse(inputString.drop(1).dropWhile(_._1 != x), xs)
    }

    traverse(input, data.toList)
  }

  override def solution2(data: String): Long = {
    @tailrec
    def traverse(inputString: LazyList[(Char, Int)], program: List[Char]): Long = program match {
      case Nil => inputString.head._2
      case xs =>
        val search = program.flatMap(x => inputString.drop(1).find(y => y._1 == x)).maxBy(_._2)
        traverse(input.drop(search._2), program.diff(List(search._1)))
    }

    traverse(input, data.toList)
  }
}
