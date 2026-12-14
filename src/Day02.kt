fun main() {

    fun diff(cur: Int, next: Int): Int {
        val diff = (next - cur)
        val result =  if (diff > 0) {
            diff
        } else {
            6 + diff
        }
        return result
    }

    val charToValue = mapOf<Char, Int>(
        'r' to 0,
        'o' to 1,
        'y' to 2,
        'g' to 3,
        'b' to 4,
        'v' to 5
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

        val values = chars.mapNotNull { charToValue[it] }.toMutableList()
        val newValues = mutableListOf(0)

        while (values.isNotEmpty()) {

            val last = newValues.last()
            var nextDiff = -1
            var nextIndex = 0

            values.forEachIndexed { index, i ->
                val diff = diff(last, i)
                if (diff > nextDiff) {
                    nextDiff = diff
                    nextIndex = index
                }
            }
            newValues.add(values[nextIndex])
            values.removeAt(nextIndex)
        }
        println(newValues)
        return newValues.windowed(size = 2, partialWindows = false).sumOf {
            val (first, second) = it
            diff(first, second)
        }
    }

//    println(part1(readInput("Day02")))
    println(part2(readInputLines("Day02")))
}

