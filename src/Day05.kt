sealed interface Operation {
    data class Append(val num: Int) : Operation
    data class Mult(val num: Int) : Operation
    data class Divide(val num: Int) : Operation
    data class Replace(val from: Int, val to: Int) : Operation
    object Octal : Operation
    object Backspace : Operation

    fun operate(input: Int): Int = when (this) {
        is Append -> input * 10 + num
        is Mult -> input * num
        is Divide -> input / num
        is Replace -> input
            .toString()
            .map { d -> if (d.digitToInt() == from) to else d.digitToInt() }
            .toInt()

        Octal -> Integer.toOctalString(input).toInt()
        Backspace -> input / 10
    }

    companion object {
        private val REPLACE = Regex("""\[(\d+)->(\d+)]""")
        private val APPEND = Regex("""\[(\d+)]""")
        private val MULT = Regex("""\[\*(\d+)]""")
        private val DIVIDE = Regex("""\[/(\d+)]""")
        private val OCTAL = Regex("""\[oct]""")
        private val BACKSPACE = Regex("""\[bksp]""")

        fun parseToken(token: String): Operation {
            REPLACE.ints(token)?.let { [f, t] -> return Operation.Replace(f, t) }
            MULT.ints(token)?.let { [it] -> return Operation.Mult(it) }
            DIVIDE.ints(token)?.let { [it] -> return Operation.Divide(it) }
            APPEND.ints(token)?.let { [it] -> return Operation.Append(it) }
            return when (true) {
                (token == "[oct]") -> Operation.Octal
                (token == "[bksp]") -> Operation.Backspace
                else -> error("why would you do this")
            }
        }

    }
}

fun parse(input: String): List<Operation> = input.split(" ").map {
    Operation.parseToken(it)
}

fun main() {
    fun part1(input: List<Operation>): Int {
        val visited = mutableSetOf<Int>()
        val queue = ArrayDeque<Pair<Int, Int>>()

        queue.add(Pair(0, 0))
        while (queue.isNotEmpty()) {
            val [element, depth] = queue.removeFirst()
            if (visited.contains(element) || depth > 3) continue

            visited.add(element)
            queue.addAll(input.map { Pair(it.operate(element), depth + 1) })
        }

        return visited.sum()
    }

    fun part2(input: List<Operation>): Int {
        val visited = mutableSetOf<Int>()
        val queue = ArrayDeque<Int>()

        queue.add(0)
        while (queue.isNotEmpty()) {
            val element = queue.removeFirst()
            if (visited.contains(element)) continue

            visited.add(element)
            queue.addAll(input.map { it.operate(element) }.filter { it <= 9999 })
        }

        return visited.sum()
    }

    check(part1(parse("[9] [*9] [/2] [1->9] [oct] [bksp]")) == 4268)
    check(part1(parse("[5] [*7] [*6] [1->9] [oct] [bksp] [9] [/2] [0->8]")) == 26904)
    check(part2(parse("[5] [*7] [*6] [1->9] [oct] [bksp] [9] [/2] [0->8]")) == 43594368)
}
