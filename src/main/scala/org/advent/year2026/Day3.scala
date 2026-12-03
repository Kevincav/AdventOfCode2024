package org.advent.year2026

import org.advent.utils.{Graph, Position, Problem}

object Day3 extends Problem[Graph](2026, 3) {
  override def setup(input: List[String]): Graph = Graph(input)

  override def solution1(graph: Graph): Long = {
    val nodes = graph.findAll('#').groupMap(_.x)(identity)
    val corners = nodes.flatMap(_._2.tails.withFilter(_.nonEmpty).flatMap(list =>
      list.tail.map(position => list.head.buildMatrix(position.y - list.head.y))))
    corners.count(_.forall(position => graph.get(position).contains('#')))
  }

  override def solution2(graph: Graph): Long = 0
}
