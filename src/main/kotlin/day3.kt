import utils.Coordinate
import utils.readInputLines

/** [https://adventofcode.com/2026/day/3] */
class Trees : AdventOfCodeTask {
    override fun run(part2: Boolean): Any {
        val trees =
            readInputLines("3.txt")
                .flatMapIndexed { y, row ->
                    row.mapIndexedNotNull { x, c -> Coordinate(x, y).takeIf { c == '#' } }
                }
                .toSet()

        val squares = mutableSetOf<Set<Coordinate>>()

        trees.forEach { corner1 ->
            trees.forEach inner@{ corner2 ->
                val dx = corner2.x - corner1.x
                val dy = corner2.y - corner1.y
                if (corner1 == corner2 || !part2 && dy != 0) {
                    return@inner
                }
                val corner3 = Coordinate(corner2.x - dy, corner2.y + dx)
                val corner4 = Coordinate(corner1.x - dy, corner1.y + dx)
                val square = setOf(corner1, corner2, corner3, corner4)
                if (trees.containsAll(square)) {
                    squares.add(square)
                }
            }
        }

        return squares.size
    }
}

fun main() {
    print(Trees().run(part2 = true))
}
