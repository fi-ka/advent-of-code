package day02

import util.*

fun part1(input: String) {
    val program = readLines(input).first()
    val colors = "roygbv"
    var current = 0
    val result = program.sumOf { instruction ->
        val i = colors.indexOf(instruction)
        val distance: Int
        if (i <= current)
            distance = 6 - current + i
        else
            distance = i - current
        current = i
        distance
    }

    result.println()
}

fun part2(input: String) {
    val program = readLines(input).first().toMutableList()
    val colors = "roygbv"
    var current = 0
    var last = 0
    var sum = 0
    while (program.isNotEmpty()) {
        current = program.indexOf(program.maxBy { c ->
            val ci = colors.indexOf(c)
            if (ci <= last)
                6 - last + ci
            else
                ci - last
        })

        val instruction = program.removeAt(current)
        val i = colors.indexOf(instruction)
        if (i <= last)
            sum += 6 - last + i
        else
            sum += i - last

        if (program.isEmpty()) break

        last = i
    }

    sum.println()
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
