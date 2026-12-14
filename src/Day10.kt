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
        map: Map<Point, VisitedObject>,
        step: Int
    ): Pair<Point, Int>? {

        // look 4 directions
        val right = point + Right
        val left = point + Left
        val up = point + Up
        val down = point + Down

        val directions = listOf(right, left, up, down)
            .filter { map[it]?.obj != Object.Crystal }
            .filter { map[it]?.visited == false }

        if (directions.isEmpty()) return null

        val points: List<Pair<Point, Int>> = directions.mapNotNull { dir ->
            map[dir]?.visited = true
            if (map[dir]?.obj == Object.Shelter) {
                dir to (step + 1)
            } else {
                findShelter(dir, map, step + 1)
            }
        }

        return points.firstOrNull()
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
                val visited = (o == Object.Robot)
                map[Point(x, y)] = VisitedObject(o, visited)
            }
        }

        val robotPositions = map.entries.mapNotNull {
            if (it.value.obj == Object.Robot) {
                return@mapNotNull it.key
            } else {
                null
            }
        }
        return robotPositions
            .mapNotNull { findShelter(it, map, 0) }
            .sumOf { it.second }
    }

    fun part1(input: String): Long {
        val regions = input.split("\n\n")
        return regions
            .map { solveRegion(it.lines()) }
            .fold(1L) { acc, i -> acc * i }
    }

    fun part2(input: List<String>): Int {
        return 1
    }


//    val input = readInput("Day10_test")
    val input = readInput("Day10")
    part1(input).println()
//    part2(input).println()
}
