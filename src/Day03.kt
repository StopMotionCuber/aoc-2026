fun main() {

    fun createMap(input: List<String>): Array<Array<Boolean>> {
        val map = Array(input.size) { Array(input[0].length) { false } }
        for (line in input.indices) {
            for (char in input[line].indices) {
                map[line][char] = input[line][char] == '#'
            }
        }
        return map
    }

    fun part1(input: List<String>): Int {
        var result = 0
        val map = createMap(input)
        for (dist in 1..<input.size) {
            for (i in 0..<input.size - dist) {
                for (j in 0..<input.size - dist) {
                    if (map[i][j] && map[i + dist][j] && map[i][j + dist] && map[i + dist][j + dist]) {
                        result++
                    }
                }
            }
        }
        return result
    }

    fun searchResults(map: Array<Array<Boolean>>, x: Int, y: Int): Int {
        // Look for all matches that are more to the right
        // and more or equal down
        var result = 0
        for (i in x until map.size) {
            for (j in y + 1 until map.size) {
                if (map[i][j]) {
                    val diffX = i - x // positive or 0
                    val diffY = j - y // positive
                    val x2 = x + diffY
                    val y2 = y - diffX
                    val x3 = i + diffY
                    val y3 = j - diffX
                    try {
                        if (map[x2][y2] && map[x3][y3]) {
                            result++
                        }
                    } catch (_: ArrayIndexOutOfBoundsException) {
                        //
                    }
                }
            }
        }
        return result
    }

    fun part2(input: List<String>): Int {
        var result = 0
        val map = createMap(input)
        for (i in input.indices) {
            for (j in input.indices) {
                if (map[i][j]) {
                    result += searchResults(map, i, j)
                }
            }
        }
        // We want to go th
        return result
    }

    // Or read a large test input from the `src/Day03_test.txt` file:
    check(part1(listOf("#####","#####","#####","#####","#####")) == 30)
    check(part1(listOf("#.#.#",".....","#.#.#",".....","#.#.#")) == 5)
    check(part2(listOf(".#...","....#",".....","#....","...#.")) == 1)
    check(part2(listOf("#.#.#",".....","#.#.#",".....","#.#.#")) == 6)

    check(part2(listOf("#.###",".##.#","##.##",".#.#.",".##.#")) == 5)
    check(part2(listOf("#######","#######","#######","#######","#######","#######","#######",)) == 196)

    // Read the input from the `src/Day03.txt` file.
    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
