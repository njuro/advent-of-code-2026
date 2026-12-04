import utils.readInputBlock

/** [https://adventofcode.com/2026/day/4] */
class Barcodes : AdventOfCodeTask {
    override fun run(part2: Boolean): Any {
        val codes =
            readInputBlock("4.txt").let {
                if (part2) listOf(it.replace("\n", "")) else it.lines().filter(String::isNotBlank)
            }

        return codes.sumOf { code ->
            (1..code.length).first { size ->
                val pattern = code.take(size).toMutableList()
                code.chunked(size).all { segment ->
                    segment.toList().zip(pattern).withIndex().all { (index, values) ->
                        val (required, current) = values
                        if (required != '?' && current == '?') {
                            pattern[index] = required
                        }
                        required == '?' || current == '?' || current == required
                    }
                }
            }
        }
    }
}

fun main() {
    print(Barcodes().run(part2 = true))
}
