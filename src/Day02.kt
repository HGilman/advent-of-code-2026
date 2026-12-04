fun main() {
    fun diff(cur: Int, next: Int): Int {
        val diff = next - cur
        return if (diff > 0) {
            diff
        } else {
            6 + diff
        }
    }

    val charToValue = mapOf<Char, Int>(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5
    )

    val valueToChar = mapOf<Int, Char>(
        0 to 'r',
        1 to 'o' ,
        2 to 'y',
        3 to 'g',
        4 to 'b',
        5 to 'v'
    )

    fun part1(input: List<String>): Int {
        val chars = input.first().toCharArray().toMutableList()
        chars.addFirst('r')

        val values = chars.mapNotNull { charToValue[it] }

        return values.windowed(size = 2, partialWindows = false).sumOf {
            val (first, second) = it
            diff(first, second)
        }
    }

    fun part2(input: List<String>): Int {
        val chars = input.first().toCharArray().toMutableList()
        chars.addFirst('r')

        val values = chars.mapNotNull { charToValue[it] }

        val sorted = values.sortedWith { i, i1 -> diff(i, i1) }
//        val sorted = values.sorted()

        println(sorted.map { valueToChar[it]})

        return sorted.windowed(size = 2, partialWindows = false).sumOf {
            val (first, second) = it
            diff(first, second)
        }
    }

    println(part1(readInput("Day02")))
    println(part2(readInput("Day02_test")))
}

