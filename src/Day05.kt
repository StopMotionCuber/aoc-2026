fun main() {

    val literalRegex = Regex("""\[(\d)\]""")
    val multRegex = Regex("""\[\*(\d)\]""")
    val divRegex = Regex("""\[/(\d)\]""")
    val replaceRegex = Regex("""\[(\d)->(\d)\]""")


    fun transformNumber(currentDisplay: Int, command: String): Int {
        if (command == "[bksp]") {
            return currentDisplay / 10
        }

        if (command == "[oct]") {
            return currentDisplay.toString(8).toInt()
        }

        val literalMatch = literalRegex.matchEntire(command)
        if (literalMatch != null) {
            if (currentDisplay == 0) {
                return literalMatch.groupValues[1].toInt()
            } else {
                return currentDisplay * 10 + literalMatch.groupValues[1].toInt()
            }
        }

        val multMatch = multRegex.matchEntire(command)
        if (multMatch != null) {
            return currentDisplay * multMatch.groupValues[1].toInt()
        }

        val divMatch = divRegex.matchEntire(command)
        if (divMatch != null) {
            return currentDisplay / divMatch.groupValues[1].toInt()
        }

        val replaceMatch = replaceRegex.matchEntire(command)
        if (replaceMatch != null) {
            val strRepresentation = currentDisplay.toString()
            return strRepresentation.replace(replaceMatch.groupValues[1], replaceMatch.groupValues[2]).toInt()
        }
        return -1
    }

    fun part1(input: List<String>): Int {
        val commands = input[0].split(" ")
        var currentNumbers = mutableSetOf(0)
        var nextNumbers: MutableSet<Int>
        for (i in 0..2) {
            nextNumbers = mutableSetOf()
            for (num in currentNumbers) {
                nextNumbers.add(num)
                for (cmd in commands) {
                    nextNumbers.add(transformNumber(num, cmd))
                }
            }
            currentNumbers = nextNumbers
        }
        return currentNumbers.sum()
    }

    fun part2(input: List<String>): Int {
        val commands = input[0].split(" ")
        var currentNumbers = mutableSetOf(0)
        var nextNumbers: MutableSet<Int>
        while (true) {
            nextNumbers = mutableSetOf()
            for (num in currentNumbers) {
                nextNumbers.add(num)
                for (cmd in commands) {
                    val numberToAdd = transformNumber(num, cmd)
                    if (numberToAdd < 10000) {
                        nextNumbers.add(numberToAdd)
                    }
                }
            }
            if (currentNumbers.count() == nextNumbers.count()) {
                break
            }
            currentNumbers = nextNumbers
        }
        return currentNumbers.sum()
    }

    // Or read a large test input from the `src/Day05_test.txt` file:
    val testInput = readInput("Day05_test")
    check(part1(testInput) == 4268)
    check(part2(testInput) == 35332647)

    // Read the input from the `src/Day05.txt` file.
    val input = readInput("Day05")
    part1(input).println()
    part2(input).println()
}
