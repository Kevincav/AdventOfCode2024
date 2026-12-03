package org.advent.year2026

import org.advent.utils.{Graph, Problem}

object Day3 extends Problem[Graph](2026, 3) {
  override def setup(input: List[String]): Graph = Graph(input)

  override def solution1(graph: Graph): Long = {
    val nodes = graph.findAll('#').groupMap(_.x)(identity)
    val corners = nodes.flatMap { case (row, edges) => edges.tails.filter(_.nonEmpty) }
    val matrices = corners.flatMap { case x :: xs => xs.map(position => x.buildMatrix(position.y - x.y)) }
    matrices.count(_.forall(graph.get(_).contains('#')))
  }

  override def solution2(graph: Graph): Long = 0
}
