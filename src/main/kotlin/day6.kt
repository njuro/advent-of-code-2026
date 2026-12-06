import utils.Coordinate
import utils.Direction
import utils.maxX
import utils.maxY
import utils.readInputLines

/** [https://adventofcode.com/2026/day/6] */
class Lights : AdventOfCodeTask {
    override fun run(part2: Boolean): Any {
        val connections =
            readInputLines("6.txt")
                .flatMap {
                    val (start, ends) = it.split("-")
                    ends.split(",").flatMap { end -> listOf(start to end, end to start) }
                }
                .groupBy({ it.first }, { it.second })

        val corners = connections.filter { it.value.size == 2 }
        val sides = connections.filter { it.value.size == 3 }
        val outline = sides + corners

        fun buildGrid(startId: String): Map<Coordinate, String> {
            val grid = mutableMapOf(Coordinate(0, 0) to startId)

            fun walkOutline(currentId: String, position: Coordinate, direction: Direction) {
                grid[position] = currentId
                val nextId =
                    outline.entries
                        .firstOrNull {
                            it.key !in grid.values && currentId in it.value
                        }
                        ?.key ?: return
                val nextDirection = if (currentId in corners) direction.turnRight() else direction
                walkOutline(nextId, position.move(nextDirection, offset = true), nextDirection)
            }

            walkOutline(startId, Coordinate(0, 0), Direction.UP)

            (0 until grid.maxY()).forEach { y ->
                grid
                    .filter { it.key.y == y }
                    .forEach { (upper, id) ->
                        connections[id]
                            .orEmpty()
                            .filter { it !in grid.values }
                            .forEach {
                                grid[Coordinate(upper.x, upper.y + 1)] = it
                            }
                    }
            }

            return grid
        }

        fun Map<Coordinate, String>.findId(id: String): Coordinate = entries.first { it.value == id }.key

        val rotatedGrid =
            corners.keys.firstNotNullOf { start ->
                buildGrid(start).takeIf {
                    val (oneId, twoId, threeId) = listOf("1", "2", "3").map(it::findId)
                    threeId.x > oneId.x && oneId.x > twoId.x && twoId.y > threeId.y && threeId.y > oneId.y
                }
            }

        return if (part2) {
            val oneId = rotatedGrid.findId("1")
            val targetId = rotatedGrid.findId("2026")
            "${targetId.x + (47 - oneId.x)},${targetId.y + (30 - oneId.y)}"
        } else {
            rotatedGrid.getValue(Coordinate(rotatedGrid.maxX() / 2, rotatedGrid.maxY() / 2))
        }
    }
}

fun main() {
    print(Lights().run(part2 = false))
}
