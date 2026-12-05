package day02

import util.*

private fun Int.distanceTo(to: Int) = 6 - (6 + this - to) % 6

fun part1(input: String): Int {
    val program = readLines(input).first().map { "roygbv".indexOf(it) }
    var from = 0
    var sum = 0
    program.forEach { instruction ->
        sum += from.distanceTo(instruction)
        from = instruction
    }

    return sum
}

fun part2(input: String): Int {
    val program = readLines(input).first().map { "roygbv".indexOf(it) }.toMutableList()
    var from = 0
    var sum = 0

    while (program.isNotEmpty()) {
        val instruction = program.maxBy { to -> from.distanceTo(to) }

        program.remove(instruction)

        sum += from.distanceTo(instruction)
        from = instruction
    }

    return sum
}

fun main() {
    val day = "2"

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
