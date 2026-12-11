package org.advent.year2026

import org.advent.utils.{Graph, Position, Problem, graphDirections}

import scala.annotation.tailrec
import scala.collection.immutable.Queue

object Day10 extends Problem[List[(Graph, Map[(Position, Position), Position])]](2026, 10) {
  @tailrec
  private def bfs(graph: Graph,
                  nextMap: Map[(Position, Position), Position],
                  queue: Queue[(Set[Position], Long)],
                  visited: Set[Set[Position]]): Option[Long] =
    if (queue.isEmpty) None
    else if (queue.head._1.forall(head => graph.getOrWall(head) == 'S')) Some(queue.head._2)
    else {
      val ((heads, count), nextQueue) = queue.dequeue
      val nextDirections = graphDirections.map(next => heads.map(head => nextMap((head, next))))
      val newStates = nextDirections.distinct.filterNot(visited.contains)
      val updatedQueue = nextQueue.enqueueAll(newStates.map((_, count + 1)))
      bfs(graph, nextMap, updatedQueue, visited ++ nextDirections)
    }

  override def setup(input: List[String]): List[(Graph, Map[(Position, Position), Position])] = {
    def getNextPosition(graph: Graph, current: Position, next: Position): Position =
      if (graph.checkBoundsAndWall(current + next)) current + next else current

    @tailrec
    def buildGraphs(list: List[String], result: List[(Graph, Map[(Position, Position), Position])] = List.empty): List[(Graph, Map[(Position, Position), Position])] =
      if (list == Nil) result
      else if (list.indexOf("") == -1) {
        val graph = Graph(list)
        (graph, graph.mapIndices(graphDirections)(getNextPosition)) :: result
      }
      else {
        val graph = Graph(list.take(list.indexOf("")))
        buildGraphs(list.drop(list.indexOf("") + 1), (graph, graph.mapIndices(graphDirections)(getNextPosition)) :: result)
      }

    buildGraphs(input)
  }

  override def solution1(graphs: List[(Graph, Map[(Position, Position), Position])]): Long =
    graphs.map(graph => graph._1.findAll('@').flatMap(head => bfs(graph._1, graph._2, Queue((Set(head), 0)), Set(Set(head)))).sum).product

  override def solution2(graphs: List[(Graph, Map[(Position, Position), Position])]): Long =
    graphs.flatMap(graph => bfs(graph._1, graph._2, Queue((graph._1.findAll('@').toSet, 0)), Set(graph._1.findAll('@').toSet))).product
}
