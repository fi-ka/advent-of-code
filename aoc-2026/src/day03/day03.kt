package day03

import util.*

fun part1(input: String) {
    val lines = readLines(input)
    val size = lines.size
    val grid = buildMap {
        lines.forEachIndexed { row, line ->
            line.forEachIndexed { column, ch ->
                if (ch == '#')
                    put(row to column, ch)
            }
        }
    }

    var found = 0
    (0..size).forEach { row ->
        (0..size).forEach { column ->
            for (delta in 1..<size) {
                if (row + delta >= size) break

                val pos1 = row to column
                val pos2 = row+delta to column
                val pos3 = row to column + delta
                val pos4 = row + delta to column + delta

                if (pos1 in grid && pos2 in grid && pos3 in grid && pos4 in grid)
                    found++
            }
        }
    }

    found.println()
}

fun part2(input: String) {
    val lines = readLines(input)
    val size = lines.size
    val grid = buildMap {
        lines.forEachIndexed { row, line ->
            line.forEachIndexed { column, ch ->
                if (ch == '#')
                    put(row to column, ch)
            }
        }
    }

    val found = mutableSetOf<List<Pair<Int,Int>>>()
    (0..size).forEach { row ->
        (0..size).forEach { column ->
            for (delta in 1..<size) {
                for (rotation in 0..<delta) {

                    val pos1 = row to column
                    val pos2 = row + rotation to column + delta - rotation
                    val pos3 = pos2.first + delta - rotation to pos2.second - rotation
                    val pos4 = pos3.first - rotation to pos3.second - delta + rotation

                    if (pos1 in grid && pos2 in grid && pos3 in grid && pos4 in grid)
                        found.add(listOf(pos1, pos2, pos3, pos4))
                }
            }
        }
    }

    found.size.println()
}

fun main() {
    val day = "3"

    println("==== Day $day ====")
    val input = getPath(day, "input.txt")
    val test = getPath(day, "test.txt")

    runPart("Part 1") {
        part1(test)
        part1(input)
    }

    runPart("Part 2") {
        part2(test)
         part2(input)
    }
}
