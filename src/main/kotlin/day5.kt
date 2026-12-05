import java.util.LinkedList
import kotlin.math.floor
import utils.readInputBlock

/** [https://adventofcode.com/2026/day/5] */
class Buttons : AdventOfCodeTask {
    override fun run(part2: Boolean): Any {
        val buttons: List<(Int) -> Int> =
            readInputBlock("5.txt").split(" ").map {
                val button = it.substringAfter('[').substringBefore(']')

                when (button.first()) {
                    '*' -> { a ->
                        a * button.last().digitToInt()
                    }
                    '/' -> { a ->
                        floor(a.toDouble() / button.last().digitToInt()).toInt()
                    }
                    'o' -> { a ->
                        a.toString(8).toInt()
                    }
                    'b' -> { a ->
                        a.toString().let { str ->
                            if (str.length == 1) 0 else str.dropLast(1).toInt()
                        }
                    }
                    else -> { a ->
                        if ("->" in button) {
                            val (from, to) = button.split("->")
                            a.toString().replace(from, to).toInt()
                        } else {
                            "$a$button".toInt()
                        }
                    }
                }
            }

        val seen = mutableSetOf<Int>()
        val queue = LinkedList(listOf(0 to 0))
        while (queue.isNotEmpty()) {
            val (current, steps) = queue.removeFirst()
            seen.add(current)
            buttons.forEach { op ->
                val next = op.invoke(current)
                val shouldAdd = if (part2) next.toString().length <= 4 else steps < 3
                if (next !in seen && shouldAdd) {
                    queue.add(next to steps + 1)
                }
            }
        }

        return seen.sum()
    }
}

fun main() {
    print(Buttons().run(part2 = true))
}
