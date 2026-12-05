import kotlin.math.ceil

fun main() {
    fun findMinimumRepeating(barcode: String): Int {
        if (barcode.all { it == '?' }) {
            return 1
        }

        val spaces = barcode.count { it == '?' }
        if (barcode.all { it == '?' }) {
            return 1
        }

        return (1..barcode.length).first { len ->
            barcode.withIndex()
                .groupBy({ it.index % len }, { it.value })
                .values
                .all { col -> col.filter { it != '?' }.distinct().size <= 1 }
        }
    }

    fun part1(input: List<String>): Int {
        return input.sumOf { findMinimumRepeating(it) }
    }

    fun part2(input: List<String>): Int {
        return findMinimumRepeating(input.joinToString(""))
    }

    check(part1(readInput("04_test")) == 16)
    check(part1(readInput("04")) == 8048)
    check(part2(readInput("04_test_1")) == 16)
    check(part2(readInput("04")) == 1846)
}
