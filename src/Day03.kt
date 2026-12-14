fun main() {

    fun part1(input: List<String>): Int {

        val map: List<List<Int>> = input.map { line ->
            line.toCharArray().map { if (it == '#') 1 else 0 }
        }

        val size = map.first().size
        var counter = 0

        for (y in (0 until size)) {
            for (x in (0 until size)) {

                val lt = map[y][x]

                for (j in (x + 1 until size)) {
                    val rt = map[y][j]
                    val lb = map.getOrNull(y + j - x)?.getOrNull(x)
                    val rb = map.getOrNull(y + j - x)?.getOrNull(j)

                    if (lt == 1 && rt == 1 && lb == 1 && rb == 1) {
                        counter++
                    }
                }

            }
        }
        return counter
    }

    fun part2(input: List<String>): Int {
        val map: List<List<Int>> = input.map { line ->
            line.toCharArray().map { if (it == '#') 1 else 0 }
        }
        val size = map.first().size
        val squares = mutableSetOf<Square>()

        for (y in (0 until size)) {
            for (x in (0 until size)) {
                val point = Point(x, y)
                for (j in 1 until (size - x)) {
                    val rotationSquares = point.rotationSquares(lengthX = j, lengthY = size - y)
                    squares += rotationSquares.filter { it.isTreeSquare(map) }
                }
            }
        }
        return squares.size
    }

//    val input = readInput("Day03_test")
    val input = readInputLines("Day03")
    part1(input).println()
    part2(input).println()
}


data class Vector(val x: Int, val y: Int) {
    operator fun times(value: Int) = Vector(x * value, y * value)
    operator fun unaryMinus() = Vector(-x, -y)
}

val Right = Vector(1, 0)
val Left = -Right
val Down = Vector(0, 1)
val Up = -Down

// x - index in X axis starting from 0
// y - index in Y axis starting from 0
data class Point(val x: Int, val y: Int) {
    operator fun plus(vector: Vector) = Point(x = x + vector.x, y = y + vector.y)
    operator fun minus(vector: Vector) = Point(x = x - vector.x, y = y - vector.y)
}

data class Square(
    val first: Point,
    val second: Point,
    val third: Point,
    val fourth: Point
) {
    fun points() = listOf(first, second, third, fourth)
}

fun zeroRotationSquare(start: Point, length: Int): Square {
    val topLeft = start
    val topRight = topLeft + Right * length
    val bottomRight = topRight + Down * length
    val bottomLeft = bottomRight - Right * length
    return Square(topLeft, topRight, bottomRight, bottomLeft)
}

fun ninetyRotationSquare(start: Point, length: Int): Square {
    val second = start + Left * length
    val third = second + Down * length
    val fourth = third + Right * length
    return Square(start, second, third, fourth)
}

fun Square.isTreeSquare(map: List<List<Int>>): Boolean {
    return points().all { map.getOrNull(it.y)?.getOrNull(it.x) == 1 }
}

fun Point.rotationSquares(lengthX: Int, lengthY: Int): List<Square> {

    val result = mutableListOf<Square>()
    val initial = zeroRotationSquare(this, lengthX)
    result.add(initial)

    // rotate along right vertical side
    for (delta in (1..lengthY)) {
        val second = initial.second + Down * delta
        val third = initial.third + (Left * delta) + (Down * delta)
        val fourth = initial.fourth + Left * delta
        result.add(Square(initial.first, second, third, fourth))
    }
    val ninetyRotationSquare = ninetyRotationSquare(this, lengthX)

    // rotate along bottom horizontal side
    for (delta in (1 until lengthY)) {
        val second = ninetyRotationSquare.second + Down * delta
        val third = ninetyRotationSquare.third + (Right * delta) + (Down * delta)
        val fourth = ninetyRotationSquare.fourth + Right * delta
        result.add(
            Square(
                ninetyRotationSquare.first,
                fourth,
                third,
                second,
            )
        )
    }
    return result
}