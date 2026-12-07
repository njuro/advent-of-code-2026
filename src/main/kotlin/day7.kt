import org.ojalgo.optimisation.ExpressionsBasedModel
import org.ojalgo.optimisation.Variable
import utils.readInputBlock

/** [https://adventofcode.com/2026/day/7] */
class Equations : AdventOfCodeTask {
    override fun run(part2: Boolean): Any {
        val equations = readInputBlock("7.txt")
        val model = ExpressionsBasedModel()
        val modelVariables =
            Regex("\\b[A-Z]+\\b")
                .findAll(equations)
                .map { it.value }
                .distinct()
                .flatMap { name ->
                    listOf("x", "y").map { model.newVariable("$name$it") }
                }
                .associateBy(Variable::getName)

        fun addExpression(variables: Map<String, Int>, coordinate: String, result: Int) {
            model
                .addExpression()
                .apply {
                    variables.forEach { (variable, value) ->
                        set(modelVariables.getValue(variable + coordinate), value)
                    }
                }
                .level(result)
        }

        fun addExpression(variables: Map<String, Int>, xResult: Int, yResult: Int) {
            addExpression(variables, "x", xResult)
            addExpression(variables, "y", yResult)
        }

        equations
            .trim()
            .lines()
            .map { it.split(" ") }
            .forEach { equation ->
                when (equation[2]) {
                    "at" -> {
                        val (x, y) = equation.last().split(",").map(String::toInt)
                        addExpression(
                            variables = mapOf(equation.first() to 1),
                            xResult = x,
                            yResult = y,
                        )
                    }
                    "between" -> {
                        addExpression(
                            variables =
                                mapOf(
                                    equation.first() to 2,
                                    equation[3] to -1,
                                    equation[5] to -1,
                                ),
                            xResult = 0,
                            yResult = 0,
                        )
                    }
                    else -> {
                        val (dx, dy) = equation[2].split(",").map(String::toInt)
                        addExpression(
                            variables =
                                mapOf(
                                    equation.first() to 1,
                                    equation.last() to -1,
                                ),
                            xResult = dx,
                            yResult = dy,
                        )
                    }
                }
            }

        model.minimise().also { check(it.isFeasible) }
        val target = if (part2) "X" else "SHOVEL"
        return listOf("x", "y").map { modelVariables.getValue("$target$it").value.toInt() }.joinToString(",")
    }
}

fun main() {
    print(Equations().run(part2 = true))
}
