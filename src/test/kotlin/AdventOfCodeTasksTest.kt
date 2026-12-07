import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class AdventOfCodeTasksTest {

    @Test
    fun day01() {
        runTaskTest(Ids(), 112105312, 142554384)
    }

    @Test
    fun day02() {
        runTaskTest(Colors(), 3582, 5695)
    }

    @Test
    fun day03() {
        runTaskTest(Trees(), 361, 1880)
    }

    @Test
    fun day04() {
        runTaskTest(Barcodes(), 7902, 1928)
    }

    @Test
    fun day05() {
        runTaskTest(Buttons(), 26902, 42615836)
    }

    @Test
    fun day06() {
        runTaskTest(Lights(), "1347", "33,41")
    }

    @Test
    fun day07() {
        runTaskTest(Equations(), "13048,18671", "13565,13915")
    }

    private fun runTaskTest(task: AdventOfCodeTask, part1Result: Any, part2Result: Any) {
        assertEquals(part1Result, task.run())
        assertEquals(part2Result, task.run(part2 = true))
    }
}
