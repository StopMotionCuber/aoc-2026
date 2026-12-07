import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sqrt

fun main() {

    fun biggestValue(input: List<String>): Int {
        var result = 0
        for (line in input) {
            val split = line.split("-")
            result = max(result, split[0].toInt())
            for (conn in split[1].split(",")) {
                result = max(result, conn.toInt())
            }
        }
        return result
    }

    fun createGrid(input: List<String>): Array<IntArray> {
        val connections: MutableMap<Int, MutableSet<Int>> = mutableMapOf()
        for (line in input) {
            val split = line.split("-")
            val first = split[0].toInt()
            for (conn in split[1].split(",")) {
                val second = conn.toInt()
                connections.getOrPut(second) { mutableSetOf() }.add(first)
                connections.getOrPut(first) { mutableSetOf() }.add(second)
            }
        }
        val dimensions = sqrt((connections.size).toDouble()).roundToInt()
        val grid = Array(dimensions) { IntArray(dimensions) }
        val visited: MutableSet<Int> = mutableSetOf()
        // Start in one corner where we have only 2 connections
        var start = 0
        for (x in connections.keys) {
            if (connections[x]!!.count() == 2) {
                start = x
                break
            }
        }
        grid[0][0] = start
        visited.add(start)
        for (i in 1..<dimensions) {
            var edge = connections[grid[0][i - 1]]!!.first { x -> !visited.contains(x) }
            val last = connections[grid[0][i - 1]]!!.last { x -> !visited.contains(x) }
            if (connections[edge]!!.size > connections[last]!!.size) {
                edge = last
            }
            grid[0][i] = edge
            visited.add(edge)
            for (j in 1..i) {
                val next = connections[grid[0 + j - 1][i - j]]!!.first { x -> !visited.contains(x) }
                grid[0 + j][i - j] = next
                visited.add(next)
            }
        }
        for (i in dimensions - 1 downTo 1) {
            for (j in 1..i) {
                val xVal = dimensions - j // should be 2
                val yVal = dimensions + j - i - 1 // should be 1
                val next = connections[grid[dimensions - j][dimensions + j - i - 2]]!!.first { x -> !visited.contains(x) }
                grid[dimensions - j][dimensions + j - i - 1] = next
                visited.add(next)
            }
        }

        return grid
    }

    fun coordsOf(grid: Array<IntArray>, value: Int): Pair<Int, Int> {
        for (x in grid.indices) {
            for (y in grid[x].indices) {
                if (grid[x][y] == value) {
                    return Pair(x, y)
                }
            }
        }
        return Pair(-1, -1)
    }

    fun part1(input: List<String>): Int {
        val grid = createGrid(input)
        return grid[(grid.size - 1)/2][(grid.size - 1)/2]
    }

    fun part2(input: List<String>): Int {
        val grid = createGrid(input)
        val pos1 = coordsOf(grid, 1)
        val pos2 = coordsOf(grid, 2)
        val pos3 = coordsOf(grid, 3)
        val pos2026 = coordsOf(grid, 2026)
        // And now calculate via debugger
        return input.size
    }

    // Or read a large test input from the `src/Day06_test.txt` file:
    val testInput = readInput("Day06_test")
    check(part1(testInput) == 6)
//    check(part2(testInput) == 193050)

    // Read the input from the `src/Day06.txt` file.
    val input = readInput("Day06")
    part1(input).println()
    part2(input).println()
}
