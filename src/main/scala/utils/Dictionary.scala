package utils

import java.text.Normalizer
import java.util.Locale
import scala.io.Source.fromFile
import scala.util.Using

/**
 * Dictionary object to load and process a list of Spanish words
 */
object Dictionary {

  private val pathRaw = "src/main/resources/spanish_words.txt"
  private val pathProcessed = "src/main/resources/processed_spanish_words.txt"
  private val enc = "ISO-8859-1"
  private val lang = "es"

  private def removeAccents(s: String): String = {
    Normalizer
      .normalize(s, Normalizer.Form.NFD)
      .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
  }

  private def writeDictToFile(): Unit = {
    import java.io.PrintWriter

    val dict = readDict(pathRaw)
    Using.resource(new PrintWriter("src/main/resources/spanish_words.txt")) { writer =>
      dict
        .map(_.trim.toLowerCase(Locale.forLanguageTag(lang)))
        .map(removeAccents)
        .filter(_.length == 5)
        .toSeq
        .sorted
        .foreach(word => writer.println(word))
    }
  }

  private def readDict(path: String, enc: String = enc, lang: String = lang): Set[String] =
    Using.resource(fromFile(path, enc)) { src =>
      src
        .getLines()
        .toSet
    }

  val dict: Set[String] = readDict(pathProcessed)
}

