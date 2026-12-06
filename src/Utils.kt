import kotlin.io.path.Path
import kotlin.io.path.readLines

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/input/$name.txt").readLines()

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

/**
 * Joins the digits to form an integer.
 */
fun List<Int>.toInt() = this.fold(0) { acc, i -> acc * 10 + i }

fun Regex.ints(token: String): List<Int>? =
    matchEntire(token)?.destructured?.toList()?.map(String::toInt)
