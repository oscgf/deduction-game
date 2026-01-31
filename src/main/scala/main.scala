import utils.Boards.board
import utils.Dictionary.dict
import utils.Solver.*

@main
def main(): Unit = {
  
  val result = guess(board, Set.empty, Set.empty)
  println(s"Total combinations: ${result.size}")
  result.foreach(comb => println(comb.mkString))

  val words: Set[String] = result.flatMap(wordsFromLetters)

  println(s"Total possible words: ${words.size}")

  val validWords = words.filter(word => dict.contains(word.toLowerCase))
  println(s"Possible words: ${validWords.mkString(", ")}")
}