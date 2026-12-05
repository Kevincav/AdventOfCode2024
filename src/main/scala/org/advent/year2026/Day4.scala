package org.advent.year2026

import org.advent.utils.Problem

import scala.annotation.tailrec

object Day4 extends Problem[List[String]](2026, 4) {
  override def setup(input: List[String]): List[String] = input.map(_.replaceAll("""\?""", "."))

  override def solution1(data: List[String]): Long = {
    val colors = "roygbv"

    def strip(list: List[String]): List[String] = list.map(word => word.dropWhile(_ == '.').reverse.dropWhile(_ == '.').reverse)

    @tailrec
    def compare(stringA: String, stringB: String, endA: Int, endB: Int, i: Int = 0, j: Int = 0): Boolean =
      if (endA == 0 || endB == 0) false
      else if (i == endA) true
      else if (j == endB) compare(stringA, stringB, endA, endB, i)
      else if (stringA(i) != '.' && stringB(j) == '.') compare(stringA, stringB.updated(j, stringA(i)), endA, endB, i, j)
      else if (stringA(i) == '.' || stringA(i) == stringB(j)) compare(stringA, stringB, endA, endB, i + 1, j + 1)
      else false

    @tailrec
    def checkNewSubstring(word: String, sizeA: Int, input: List[Char], result: String = "", sizeB: Int = 0): String =
      input match {
        case Nil => result
        case x :: xs if compare(word, result + x, sizeA, sizeB) => result
        case x :: xs => checkNewSubstring(word, sizeA, xs, result + x, sizeB + 1)
      }

    val (empty, full) = data.partition(_.forall(_ == '.'))
    empty.length + strip(full).map(word => checkNewSubstring(word, word.length, word.toList).length).sum
  }

  override def solution2(data: List[String]): Long = solution1(List(data.mkString))
}
