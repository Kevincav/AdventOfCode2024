package org.advent.year2026

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import cats.effect.unsafe.implicits.global

class Day8Test extends AnyFunSuite with Matchers {
  test("Day 8 Part 1") {
    val data = s"""|Seed: abcde
                   |Password start: 60
                   |Password length: 8""".stripMargin.split("\n").toList

    Day8.solution1(Day8.setup(data)) shouldBe "dceacbed"
  }

  test("Day 8 Part 2") {
    val data = s"""|Seed: abcde
                   |Password start: 60
                   |Password length: 8""".stripMargin.split("\n").toList

    Day8.solution2(Day8.setup(data)) shouldBe "edebcaac"
  }

  test("Run Day 8") {
    Day8.run().unsafeRunSync()
  }
}
