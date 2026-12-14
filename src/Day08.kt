fun main() {

    fun part1(input: List<String>): String {
        val seed = input.first().split(" ")[1].trim()
        val start = input[1].split(" ")[2].trim().toInt()
        val length = input[2].split(" ")[2].trim().toInt()

        var step = 0
        var string = seed

        while (true) {
            val subString = string.substring(step, step + step + 1)
            string += subString.reversed()
            step++
            println(string)
            if (string.length >= start + length) {
                return string.substring(start - 1, start - 1 + length)
            }
        }
    }


//    val input = readInput("Day08_test")
    val input = readInputLines("Day08")
    part1(input).println()
//    part2(input).println()
}
