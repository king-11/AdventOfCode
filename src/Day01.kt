fun main() {
    fun part1(input: List<String>): Int {
        return input.map { it.toInt() }
            .fold(mutableMapOf<Int, Int>()) { map, it ->
                map[it] = map.getOrDefault(it, 0) + 1
                map
            }
            .entries.sortedByDescending { it.value }
            .take(3).fold(1) { acc, it -> acc * it.key }
    }

    fun part2(input: List<String>): Int {
        return input.map { it.toInt() }
            .fold(mutableMapOf<Int, Int>()) { map, it ->
                map[it] = map.getOrDefault(it, 0) + 1
                map
            }
            .entries.sortedBy { it.value }
            .take(3).fold(1) { acc, it -> acc * it.key }
    }

    check(part1(readInput("01_test")) == 186276)
    check(part1(readInput("01")) == 281965740)
    check(part2(readInput("01_test")) == 193050)
    check(part2(readInput("01")) == 143638748)
}
