import utils.readInputLines

/** [https://adventofcode.com/2026/day/1] */
class Ids : AdventOfCodeTask {
    override fun run(part2: Boolean): Any =
        readInputLines("1.txt")
            .map(String::toInt)
            .groupingBy { it }
            .eachCount()
            .entries
            .run {
                if (part2) {
                    sortedBy { it.value }
                } else {
                    sortedByDescending { it.value }
                }
            }
            .take(3)
            .map { it.key }
            .reduce(Int::times)
}

fun main() {
    print(Ids().run(part2 = false))
}
