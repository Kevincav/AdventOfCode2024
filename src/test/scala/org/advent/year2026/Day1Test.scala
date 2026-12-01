package org.advent.year2026

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import cats.effect.unsafe.implicits.global

class Day1Test extends AnyFunSuite with Matchers {
  test("Day 1 Part 1") {
    val data = s"""|57
                   |57
                   |55
                   |57
                   |76
                   |78
                   |57
                   |45
                   |43
                   |78
                   |43
                   |76
                   |43
                   |78
                   |57
                   |45
                   |57
                   |76
                   |43
                   |43
                   |76""".stripMargin.split("\n").toList

    Day1.solution1(Day1.setup(data)) shouldBe 186276
  }

  test("Day 1 Part 2") {
    val data = s"""|57
                   |57
                   |55
                   |57
                   |76
                   |78
                   |57
                   |45
                   |43
                   |78
                   |43
                   |76
                   |43
                   |78
                   |57
                   |45
                   |57
                   |76
                   |43
                   |43
                   |76""".stripMargin.split("\n").toList

    Day1.solution2(Day1.setup(data)) shouldBe 193050
  }

  test("Run Day 1") {
    Day1.run().unsafeRunSync()
  }
}
