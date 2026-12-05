package org.advent.year2026

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import cats.effect.unsafe.implicits.global

class Day4Test extends AnyFunSuite with Matchers {
  test("Day 4 Part 1") {
    val data = s"""|rgbrgbrgbr
                   |?rv
                   |o??v???y
                   |??bg?v??
                   |??b?????
                   |???""".stripMargin.split("\n").toList

    Day4.solution1(Day4.setup(data)) shouldBe 16
  }

  test("Day 4 Part 2") {
    val data = s"""|rro??
                   |?g
                   |?g???
                   |??r?????
                   |??g?
                   |??
                   |yy?v?o
                   |???v
                   |b?g??
                   |?y??v?or
                   |????r?o
                   |??
                   |?????
                   |?r??v?r""".stripMargin.split("\n").toList

    Day4.solution2(Day4.setup(data)) shouldBe 16
  }

  test("Run Day 4") {
    Day4.run().unsafeRunSync()
  }
}
