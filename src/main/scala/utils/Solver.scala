package utils

import Boards.*

/**
 *  Solver object containing methods to deduce possible letter combinations
 */
object Solver {

  /**
   * Generate all possible combinations of letters given repeated letters and new letters
   *
   * @param repeated   The set of letters already known to be in the target word
   * @param newLetters The set of new letters that could be in the word
   * @param rep        The total number of correct letters in the target word
   * @return A set of possible letter combinations
   */
  def getCombinations(repeated: Combination, newLetters: Combination, rep: Int): Set[Combination] = {
    val n = rep - repeated.size
    newLetters.subsets(n).toSet.map(repeated ++ _)
  }

  /**
   * Guesses the letters that could be in the target word
   *
   * @param board     The list of word and their respective counts of correct letters
   * @param correct   The set of letters known to be in the target word
   * @param incorrect The set of letters known not to be in the target word
   * @return A set of combinations representing letters that could be in the target word
   */
  def guess(board: List[(String, Int)], correct: Combination, incorrect: Combination): Set[Combination] = {
    board match {
      case Nil if correct.size > 5 => Set()
      case Nil => Set(correct)
      case (word, rep) :: board =>
        val wSet = word.toSet
        val repeated = wSet & correct
        if rep - repeated.size == 0 then guess(board, correct, incorrect ++ wSet)
        else
          val newLetters = wSet -- incorrect -- repeated
          val combinations = getCombinations(repeated, newLetters, rep)
          combinations.flatMap(comb => {
            guess(board, correct ++ comb, incorrect ++ (wSet -- comb))
          })
    }
  }

  /**
   * Generate all possible words from a given combination of letters
   *
   * @param letters The combination of letters
   * @return A set of possible words formed by the letters
   */
  def wordsFromLetters(letters: Combination): Set[String] =
    letters.toList
      .permutations
      .map(_.mkString)
      .filter(_.length == 5)
      .toSet
}
