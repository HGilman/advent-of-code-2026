enum class Object {
    Robot, Crystal, Path, Shelter
}

data class VisitedObject(
    val obj: Object,
    var visited: Boolean = false
)

fun main() {

    val robot = '@'
    val crystal = '#'
    val path = '.'
    val shelter = 'S'



    fun findShelter(
        point: Point,
        map: Map<Point, VisitedObject>
    ): Point? {

        // look 4 directions
        val right = point + Right
        val left = point + Left
        val up = point + Up
        val down = point + Down

        val directions = listOf(right, left, up, down)
            .filter { map[it]?.obj != Object.Crystal }
            .filter { map[it]?.visited == false }

        if (directions.isEmpty()) return null

        val points: List<Point?> = directions.map { dir ->
            map[dir]?.visited = true
            if (map[dir]?.obj == Object.Shelter) {
                return@map dir
            }
            findShelter(dir, map)
        }

        return points.filterNotNull().firstOrNull()
    }

    fun solveRegion(region: List<String>): Int {

        val w = region.first().length
        val h = region.size

        val map: MutableMap<Point, VisitedObject> = mutableMapOf()
        region.forEachIndexed { y, string ->
            val chars = string.toCharArray()
            chars.forEachIndexed { x, ch ->
                val o: Object = when (ch) {
                    robot -> Object.Robot
                    crystal -> Object.Crystal
                    path -> Object.Path
                    else -> Object.Shelter
                }
                map[Point(x, y)] = VisitedObject(o)
            }
        }

        val robotPositions = map.entries.mapNotNull {
            if (it.value.obj == Object.Robot) {
                return@mapNotNull it.key
            } else {
                null
            }
        }
        println(findShelter(
            robotPositions.first()!!,
            map
        ))

        return 1
    }


    fun part1(input: String): Int {

        val regions = input.split("\n\n")

        solveRegion(regions[0].lines())

        return 1
    }

    fun part2(input: List<String>): Int {
        return 1
    }


//    val input = readInput("Day10_test")
    val input = readInput("Day10")
    part1(input).println()
//    part2(input).println()
}
