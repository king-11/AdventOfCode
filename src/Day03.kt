fun main() {
    fun parse(inputFile: String): Set<Pair<Int, Int>> {
        return readInput(inputFile).flatMapIndexed { i, it ->
            it.mapIndexedNotNull { j, c ->
                if (c == '#') Pair(
                    i,
                    j
                ) else null
            }
        }.toSet()
    }

    fun isSquare(tree: Pair<Int, Int>, trees: Set<Pair<Int, Int>>, size: Int): Boolean {
        val [i, j] = tree
        return trees.containsAll(
            listOf(
                Pair(i, j),
                Pair(i + size, j),
                Pair(i, j + size),
                Pair(i + size, j + size)
            )
        )
    }

    fun part1(trees: Set<Pair<Int, Int>>): Int {
        val max = trees.maxOf { it.first }
        return trees.sumOf { tree ->
            (1..max).count { size -> isSquare(tree, trees, size) }
        }
    }

    fun isTiltSquare(i: Int, j: Int, di: Int, dj: Int, trees: Set<Pair<Int, Int>>): Boolean {
        return trees.containsAll(
            listOf(
                Pair(i, j),
                Pair(i + di, j + dj),
                Pair(i + di - dj, j + dj + di),
                Pair(i - dj, j + di)
            )
        )
    }

    fun part2(trees: Set<Pair<Int, Int>>): Int {
        return trees.sumOf { [x1, y1] ->
            trees.count { [x2, y2] ->
                val dx = x2 - x1
                val dy = y2 - y1
                if (dx <= 0 || dy < 0) false else isTiltSquare(x1, y1, dx, dy, trees)
            }
        }
    }

    check(part1(parse("03_test")) == 1)
    check(part1(parse("03_test_1")) == 1)
    check(part1(parse("03_test_2")) == 1)
    check(part1(parse("03_test_3")) == 30)
    check(part1(parse(("03"))) == 279)

    check(part2(parse("03_test_4")) == 6)
    check(part2(parse(("03_test_5"))) == 5)
    check(part2(parse("03")) == 1110)
}
