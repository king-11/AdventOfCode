val ORDER = "roygbv".mapIndexed { i, it -> Pair(it, i) }.toMap()

fun main() {
    fun parse(input: String): List<Int> {
        return ("r$input").toCharArray().map { ORDER.getOrDefault(it, 0) }
    }

    fun distance(input: List<Int>): Int {
        return input.windowed(2)
            .sumOf { [i, j] -> if (i == j) 6 else (j - i + 6) % 6 }
    }

    fun part1(input: String): Int {
        return distance(parse(input))
    }

    fun part2(input: String): Int {
        val values = "r$input".toCharArray().map { ORDER.getOrDefault(it, 0) }.sorted()
        return distance(values.takeWhile { it == 0 } + values.takeLastWhile { it != 0 }.reversed())
    }

    check(part1("obbvb") == 16)
    check(part1("roygbv") == 11)
    check(part1("vbgyor") == 30)
    check(part1("vvvvvv") == 35)
    check(part1(readInput("02").first()) == 3337)

    check(part2("rybryb") == 32)
    check(part2("vrvbvg") == 33)
    check(part2("groovyyoyo") == 55)
    check(part2("roygbvroygbvroygbv") == 103)
    check(part2(readInput("02").first()) == 5539)
}
