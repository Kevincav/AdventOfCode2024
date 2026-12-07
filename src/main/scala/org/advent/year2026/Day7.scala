package org.advent.year2026

import org.advent.utils.{Position, Problem}

import scala.annotation.tailrec
import scala.collection.mutable

object Day7 extends Problem[Map[String, String]](2026, 7) {
  private def dfs(map: Map[String, String], startingValue: String): Option[Position] = map.get(startingValue).flatMap {
    case s"$location is at $x,$y" => Some(Position(x.toInt, y.toInt))
    case s"$location is $x,$y from $lastLocation" => dfs(map, lastLocation).map(test => test + Position(x.toInt, y.toInt))
    case s"$location is between $from and $to" => for (f <- dfs(map, from); t <- dfs(map, to)) yield (f + t) / 2
  }

  override def setup(input: List[String]): Map[String, String] = input.map(row => row.split(' ').head -> row).toMap

  override def solution1(data: Map[String, String]): Option[Position] = dfs(data, "SHOVEL")

  override def solution2(data: Map[String, String]): Option[Position] = dfs(data, "X")
}
