enum class OpType {
    Append, Mult, Divide, Replace, Oct, Bksp
}

interface Operation {
    val type: OpType

    fun execute(input: String): String
}

class Append(val value: Int) : Operation {
    override val type: OpType = OpType.Append

    override fun execute(input: String): String {
        return input.append(value)
    }
}

class Mult(val value: Int) : Operation {
    override val type: OpType = OpType.Mult
    override fun execute(input: String): String {
        return input.mult(value)
    }
}

class Divide(val value: Int) : Operation {
    override val type: OpType = OpType.Divide
    override fun execute(input: String): String {
        return input.divide(value)
    }
}

class Replace(val value: Int, val to: Int) : Operation {
    override val type: OpType = OpType.Replace
    override fun execute(input: String): String {
        return input.replace(value, to)
    }
}

object Oct : Operation {
    override val type: OpType = OpType.Oct
    override fun execute(input: String): String {
        return input.oct()
    }
}

object Bksp : Operation {
    override val type: OpType = OpType.Bksp
    override fun execute(input: String): String {
        return input.bksp()
    }
}

fun main() {
    fun part1(input: List<String>): Int {
        val operations: List<Operation> = input.first().split(" ").map { it: String ->
            val data: List<Char> = it.toCharArray().drop(1).dropLast(1)
            return@map when {
                data.size == 1 -> {
                    Append(data.first().digitToInt())
                }

                data.first() == '*' -> {
                    Mult(data[1].digitToInt())
                }

                data.first() == '/' -> {
                    Divide(data[1].digitToInt())
                }

                data.size == 4 && data[1] == '-' -> {
                    Replace(
                        data.first().digitToInt(),
                        data[3].digitToInt()
                    )
                }

                data.first() == 'o' -> Oct
                data.first() == 'b' -> Bksp
                else -> Bksp
            }
        }


        val possibleCombinations: MutableList<List<Operation>> = mutableListOf()
        // one button pressed
        operations.forEach {
            possibleCombinations.add(listOf(it))
        }
        // two buttons pressed
        operations.forEach { first ->
            operations.forEach { second ->
                possibleCombinations.add(listOf(first, second))
            }
        }
        // three buttons pressed
        operations.forEach { first ->
            operations.forEach { second ->
                operations.forEach { third ->
                    possibleCombinations.add(listOf(first, second, third))
                }
            }
        }

        val result: MutableSet<String> = mutableSetOf()

        possibleCombinations.forEach { operations ->
            result.add(applyOperations(operations))
        }

        return result.sumOf { it.toInt() }
    }

    fun part2(input: List<String>): Int {
        return 1
    }

//    val input = readInput("Day05_test")
    val input = readInputLines("Day05")
    part1(input).println()
//    part2(input).println()
}


fun applyOperations(operations: List<Operation>): String {
    var input = "0"
    operations.forEach { op -> input = op.execute(input) }
    return input
}

fun String.append(value: Int): String {
    return if (this == "0") {
        value.toString()
    } else {
        this + value.toString()
    }
}

fun String.mult(value: Int): String {
    return if (this == "0") {
        this
    } else {
        (toInt() * value).toString()
    }
}

fun String.divide(value: Int): String {
    return (toInt() / value).toString()
}

fun String.replace(value: Int, toValue: Int): String {
    return toCharArray().map {
        it.digitToInt()
    }.map {
        if (it == value) toValue else it
    }.fold("", { acc, i ->
        acc + i.toString()
    })
}

fun String.oct(): String {
    return toInt().toString(8)
}

fun String.bksp(): String {
    val chars = toCharArray()
    return if (chars.size == 1) {
        "0"
    } else {
        chars.dropLast(1).joinToString(separator = "")
    }
}
