fun main() {

    fun getBarcodeLength(line: String): Int {
        // Split the string into parts of increasing length
        sizeTest@ for (splitSize in 1..line.length) {
            for (j in 0..<splitSize) {
                var lineChar = '?'
                for (k in j..<line.length step splitSize) {
                    if (line[k] == '?') {
                        continue
                    }
                    if (lineChar == '?') {
                        lineChar = line[k]
                    }
                    if (lineChar != line[k]) {
                        // Current iteration does not work out, try next one
                        continue@sizeTest
                    }
                }
            }
            return splitSize
        }
        return -1
    }

    fun part1(input: List<String>): Int {
        return input.sumOf{ getBarcodeLength(it) }
    }

    fun part2(input: List<String>): Int {
        return getBarcodeLength(input.joinToString(""))
    }

    // Or read a large test input from the `src/Day04_test.txt` file:
    val testInput = readInput("Day04_test")
    val testInput2 = readInput("Day04_test2")
    check(part1(testInput) == 16)
    check(part2(testInput2) == 16)

    // Read the input from the `src/Day04.txt` file.
    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
