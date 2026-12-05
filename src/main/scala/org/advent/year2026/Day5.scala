package org.advent.year2026

import org.advent.utils.Problem

import scala.annotation.tailrec

object Day5 extends Problem[List[String]](2026, 5) {
  private def eval(calculation: String, value: BigInt = 0): BigInt =
    calculation match {
      case s"[oct]" => BigInt(value.toString(8))
      case s"[bksp]" => value / 10
      case s"[/$number]" => value / BigInt(number)
      case s"[*$number]" => value * BigInt(number)
      case s"[$a->$b]"  => BigInt(value.toString().replaceAll(a, b))
      case s"[$number]" => value * 10 + BigInt(number)
      case _ => value
    }

  override def setup(input: List[String]): List[String] = raw"\[([^\]]+)\]".r.findAllIn(input.head).toList

  override def solution1(data: List[String]): BigInt = {
    def dfs(list: List[String], depth: Int, value: BigInt = 0): Set[BigInt] =
      if (depth == 0) Set(value) else Set(value) ++ list.flatMap(instruction => dfs(list, depth - 1, eval(instruction, value)))

    dfs(data, 3).sum
  }

  override def solution2(data: List[String]): BigInt = {
    @tailrec
    def dfs(list: List[String], maxValue: BigInt, set: Set[BigInt] = Set.empty, stack: List[BigInt] = List(0)): Set[BigInt] =
      if (stack.isEmpty) set
      else if(!set.contains(stack.head)) dfs(list, maxValue, set + stack.head, list.map(eval(_, stack.head)).filter(_ <= maxValue) ++ stack.tail)
      else dfs(list, maxValue, set, stack.tail)

    dfs(data, 9999).sum
  }
}
