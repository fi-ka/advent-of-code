package day01

import util.*

fun part1(input: String): Int {
    val ids = readLines(input).map(String::toInt)
    val groupedIds = ids.groupBy { it }
    val mostCommonIds = groupedIds.entries
        .sortedByDescending { it.value.size }
        .take(3)
        .map { it.key }
    val result = mostCommonIds.reduce {acc, idAmount -> acc * idAmount}
    return result
}

fun part2(input: String): Int {
    val ids = readLines(input).map(String::toInt)
    val sizes = ids.groupBy { it }
    val mostCommonIds = sizes.entries
        .sortedBy { it.value.size }
        .take(3)
        .map { it.key }
    val result = mostCommonIds.reduce {acc, idAmount -> acc * idAmount}
    return result
}

fun main() {
    val day = "1"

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
