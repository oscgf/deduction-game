package utils

import Solver.*
import Boards.*

class SolverSuite extends munit.FunSuite {

  test("wordsFromLetters: empty letters") {
    val comb: Combination = Set.empty[Char]
    assertEquals(wordsFromLetters(Set.empty), Set(""))
  }

  test("wordsFromLetters: single letter") {
    val comb: Combination = Set('a')
    assertEquals(wordsFromLetters(comb), Set("a"))
  }

  test("wordsFromLetters: two letters") {
    val comb: Combination = Set('a', 'b')
    assertEquals(wordsFromLetters(comb), Set("ab", "ba"))
  }
}