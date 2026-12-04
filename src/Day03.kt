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

                    // rotated
                    val first = lt
                    val second = rb
                    val third = map.getOrNull(y + (j - x) * 2)?.getOrNull(x)
                    val fourth = map.getOrNull(y + j - x)?.getOrNull(2 * x - j)

                    if (first == 1 && second == 1 && third == 1 && fourth == 1) {
                        counter++
                    }
                }

            }
        }
        return counter
    }


    val input = readInput("Day03_test")
//    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
