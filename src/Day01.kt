fun main() {
    fun part1(input: List<String>): Int {
        val map = mutableMapOf<Int, Int>()
        input.map {
            it.toInt()
        }.forEach { it ->
            map.compute(it) { key: Int, value: Int? ->
                value?.let {
                    it + 1
                } ?: 1
            }
        }
        val topEntries = map.entries.sortedBy { it.value }.takeLast(3)
        return topEntries.fold(1, { acc, entry -> acc * entry.key })
    }

    fun part2(input: List<String>): Int {
        val map = mutableMapOf<Int, Int>()
        input.map {
            it.toInt()
        }.forEach { it ->
            map.compute(it) { key: Int, value: Int? ->
                value?.let {
                    it + 1
                } ?: 1
            }
        }
        val leastEntries = map.entries.sortedBy { it.value }.take(3)
        return leastEntries.fold(1, { acc, entry -> acc * entry.key })
    }


    // Or read a large test input from the `src/Day01_test.txt` file:
//    val testInput = readInput("Day01_test")
//    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInputLines("Day01")
    part1(input).println()
    part2(input).println()
}
