package org.advent.year2026

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import cats.effect.unsafe.implicits.global

class Day11Test extends AnyFunSuite with Matchers {
  test("Day 11 Part 1") {
    val data = s"""|acc = acc + 48 if acc < 460
                   |acc = 1538 - acc
                   |acc = 2109 - acc if acc > 1055
                   |acc = acc + 513
                   |acc = acc + -8 if acc > 1554
                   |acc = 3937 - acc
                   |acc = 4773 - acc if acc > 2385
                   |acc = acc + 1 if acc > 2380
                   |acc = 4765 - acc if acc < 2382
                   |acc = acc + -1 if acc < 2384
                   |acc = 4769 - acc if acc < 2385
                   |acc = acc + -359""".stripMargin.split("\n").toList

    Day11.solution1(Day11.setup(data)) shouldBe 3545
  }

  test("Day 11 Part 2") {
    val data = s"""|acc = acc + 48 if acc < 460
                   |acc = 1538 - acc
                   |acc = 2109 - acc if acc > 1055
                   |acc = acc + 513
                   |acc = acc + -8 if acc > 1554
                   |acc = 3937 - acc
                   |acc = 4773 - acc if acc > 2385
                   |acc = acc + 1 if acc > 2380
                   |acc = 4765 - acc if acc < 2382
                   |acc = acc + -1 if acc < 2384
                   |acc = 4769 - acc if acc < 2385
                   |acc = acc + -359""".stripMargin.split("\n").toList

    Day11.solution2(Day11.setup(data)) shouldBe 40
  }

  ignore("Run Day 11") {
    Day11.run().unsafeRunSync()
  }
}
