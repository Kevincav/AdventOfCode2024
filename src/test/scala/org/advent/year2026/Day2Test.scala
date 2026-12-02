package org.advent.year2026

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import cats.effect.unsafe.implicits.global

class Day2Test extends AnyFunSuite with Matchers {
  test("Day 2 Part 1") {
    Day2.solution1(Day2.setup(List("obbvb"))) shouldBe 16
    Day2.solution1(Day2.setup(List("roygbv"))) shouldBe 11
    Day2.solution1(Day2.setup(List("vbgyor"))) shouldBe 30
    Day2.solution1(Day2.setup(List("vvvvvv"))) shouldBe 35
  }

  test("Day 2 Part 2") {
    Day2.solution2(Day2.setup(List("rybryb"))) shouldBe 32
    Day2.solution2(Day2.setup(List("vrvbvg"))) shouldBe 33
    Day2.solution2(Day2.setup(List("groovyyoyo"))) shouldBe 55
    Day2.solution2(Day2.setup(List("roygbvroygbvroygbv"))) shouldBe 103
  }

  test("Run Day 2") {
    Day2.run().unsafeRunSync()
  }
}
