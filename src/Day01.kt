fun main() {
    fun part1(input: List<String>): Int {
        val inputAsInts = input.map { it.toInt() }
        val inputCounts: MutableMap<Int, Int> = mutableMapOf()
        for (i in 0 until inputAsInts.count()) {
            inputCounts[inputAsInts[i]] = inputCounts.getOrDefault(inputAsInts[i], 0) + 1
        }
        val amounts = inputCounts.values.sorted()
        var result = 1
        for ((key, value) in inputCounts) {
            if (value in amounts.subList(amounts.size - 3, amounts.size)) {
                result *= key
            }
        }
        return result


    }

    fun part2(input: List<String>): Int {
        val inputAsInts = input.map { it.toInt() }
        val inputCounts: MutableMap<Int, Int> = mutableMapOf()
        for (i in 0 until inputAsInts.count()) {
            inputCounts[inputAsInts[i]] = inputCounts.getOrDefault(inputAsInts[i], 0) + 1
        }
        val amounts = inputCounts.values.sorted()
        var result = 1
        for ((key, value) in inputCounts) {
            if (value in amounts.subList(0, 3)) {
                result *= key
            }
        }
        return result
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
