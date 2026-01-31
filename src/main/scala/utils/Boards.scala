package utils

/**
 * Boards object containing different boards to solve
 */
object Boards {
  
  /** List of tuples contain a word and the numer of letter contained in the final words */
  private type Board = List[(String, Int)]
  
  /** Set of characters representing a combination of letters */
  type Combination = Set[Char]

  /** Different boards to solve */
  private val board1: Board = List(
    "sifon" -> 0,
    "finca" -> 1,
    "timon" -> 1,
    "monje" -> 2,
    "grano" -> 2,
    "dotes" -> 2
  )

  private val board2: Board = List(
    "rival" -> 0,
    "aries" -> 1,
    "viuda" -> 1,
    "bruja" -> 2,
    "carne" -> 2,
    "limon" -> 2
  )

  private val board3: Board = List(
    "parte" -> 0,
    "pinar" -> 1,
    "cesta" -> 1,
    "trigo" -> 2,
    "clave" -> 2,
    "sedal" -> 2
  )

  /** Board to solve */
  val board: Board = board1
}
