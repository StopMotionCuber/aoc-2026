fun main() {
    fun part1(input: List<String>): Int {
        val inputLine = input[0]
        val translations = mapOf(
            'r' to 0,
            'o' to 1,
            'y' to 2,
            'g' to 3,
            'b' to 4,
            'v' to 5
        )
        var idx = 0;
        var result = 0;
        for (char in inputLine) {
            val current = translations[char]
            if (current != null) {
                var tmpResult = current - idx
                if (tmpResult <= 0) {
                    tmpResult += 6
                }
                result += tmpResult
                idx = current
            }
        }
        return result
    }

    fun part2(input: List<String>): Int {
        val inputLine = input[0]
        val result = 6 * input[0].length
        if ('o' in inputLine) {
            return result - 5
        }
        if ('y' in inputLine) {
            return result - 4
        }
        if ('g' in inputLine) {
            return result - 3
        }
        if ('b' in inputLine) {
            return result - 2
        }
        if ('v' in inputLine) {
            return result - 1
        }
        return result
    }

    check(part1(listOf("obbvb")) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    check(part2(listOf("vrvbvg")) == 33)
    check(part2(listOf("groovyyoyo")) == 55)
    check(part2(listOf("roygbvroygbvroygbv")) == 103)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
