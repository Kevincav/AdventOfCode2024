package org.advent.year2026

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers
import cats.effect.unsafe.implicits.global
import org.advent.utils.Position

class Day7Test extends AnyFunSuite with Matchers {
  test("Day 7 Part 1") {
    val data = s"""|A is at 10606,13707
                   |B is +17,-161 from A
                   |C is -91,+60 from D
                   |E is at 10379,13888
                   |G is +0,-0 from H
                   |SHOVEL is between F and C
                   |F is at 9960,13817
                   |D is between E and B""".stripMargin.split("\n").toList

    Day7.solution1(Day7.setup(data)) shouldBe Some(Position(10185, 13797))
  }

  test("Day 7 Part 2") {
    val data = s"""|""".stripMargin.split("\n").toList

    Day7.solution2(Day7.setup(data)) shouldBe Position(0, 0)
  }

  test("Run Day 7") {
    Day7.run().unsafeRunSync()
  }
}
