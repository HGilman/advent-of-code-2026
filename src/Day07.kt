fun main() {
    fun part1(input: List<String>): Int {

        val instructions = input.map {

            val parts: List<String> = it.split(" ")
            val name = parts.first()

            val instruction = when {

                parts.contains("between") -> {
                    Between(parts[3], parts[5])
                }

                parts.contains("from") -> {
                    val (x, y) = parts[2].split(",").map { v -> v.toInt() }
                    Delta(
                        from = parts[4],
                        vector = Vector(x, y)
                    )
                }

                else -> {
                    val (x, y) = parts[3].split(",").map { v -> v.toInt() }
                    ConcreteCoordinates(
                        point = Point(x, y)
                    )
                }
            }

            name to instruction
        }.toMap()

        println(findPoint(instructions, "SHOVEL"))
        return 1
    }

    fun part2(input: List<String>): Int {
        return 1
    }

//    val input = readInput("Day07_test")
    val input = readInputLines("Day07")
    part1(input).println()
    part2(input).println()
}


fun findPoint(
    instructions: Map<String, PointInstruction>,
    name: String
): Point {
    val inst = instructions[name]
    return when (inst) {
        is ConcreteCoordinates -> inst.point
        is Between -> {
            val firstPoint = findPoint(instructions, inst.first)
            val secondPoint = findPoint(instructions, inst.second)
            Point(
                x = (secondPoint.x + firstPoint.x) / 2,
                y = (secondPoint.y + firstPoint.y) / 2
            )
        }
        is Delta -> {
            val point = findPoint(instructions, inst.from)
            point + inst.vector
        }
        else -> {
            println("name: $name, $inst")
            error("Imposible")
        }
    }
}

interface PointInstruction

class ConcreteCoordinates(
    val point: Point
) : PointInstruction

class Between(
    val first: String,
    val second: String
) : PointInstruction

class Delta(
    val from: String,
    val vector: Vector
) : PointInstruction