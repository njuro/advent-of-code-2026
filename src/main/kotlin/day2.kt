import utils.readInputBlock

/** [https://adventofcode.com/2026/day/2] */
class Colors : AdventOfCodeTask {
    override fun run(part2: Boolean): Any {
        val colors = "roygbv"
        val program =
            readInputBlock("2.txt").trim().toList().run {
                if (part2) {
                    sortedBy { "rvbgyo".indexOf(it) }
                } else {
                    this
                }
            }

        return program
            .fold(0 to 0) { (current, totalDistance), instruction ->
                val next = colors.indexOf(instruction)
                val distance = if (next > current) next - current else (colors.length - current) + next
                next to totalDistance + distance
            }
            .second
    }
}

fun main() {
    print(Colors().run(part2 = true))
}
