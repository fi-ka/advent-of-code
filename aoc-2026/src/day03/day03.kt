package day03

import util.*

fun part(input: String, rotation: Boolean) {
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
                val maxRotation = if (rotation) delta-1 else 0
                for (rotation in 0..maxRotation) {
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
        part(test, false)
        part(input, false)
    }

    runPart("Part 2") {
        part(test, true)
        part(input, true)
    }
}
