package day05

import util.*

fun parseButtonOperations(buttons: List<String>): List<(Long) -> Long> {
    return buttons.map {
        val button = it.removeSurrounding("[", "]")
        var op: (Long) -> Long = { value -> value }
        if (button.matches("""\d""".toRegex())) {
            op = { value -> value * 10 + button.toInt() }
        } else if (button.matches("""[*/]\d""".toRegex())) {
            val digit = button[1].digitToInt()
            when (button[0]) {
                '*' -> op = {value -> value * digit}
                '/' -> op = {value -> value / digit}
            }
        } else if (button == "oct") {
            op = { value -> value.toString(8).toLong()}
        } else if (button == "bksp") {
            op = { value -> value.toString().dropLast(1).let { if (it.isNotEmpty()) it.toLong() else 0}}
        } else if (button.matches("""\d->\d""".toRegex())) {
            val from = button[0]
            val to = button[3]
            op = { value -> value.toString().replace(from, to).toLong()}
        }
        op
    }
}

fun part1(input: String): Long {
    val buttons = readLines(input).first().split(" ")
    val operations = parseButtonOperations(buttons)

    val numbers = mutableSetOf<Long>()
    operations.forEach { op ->
        val value1 = op(0)
        numbers.add(value1)
        operations.forEach { op ->
            val value2 = op(value1)
            numbers.add(value2)
            operations.forEach { op ->
                numbers.add(op(value2))
            }
        }
    }

    return numbers.sum()
}

fun part2(input: String): Long {
    val buttons = readLines(input).first().split(" ")
    val operations = parseButtonOperations(buttons)

    val numbers = mutableSetOf<Long>(0)
    val toVisit = mutableListOf<Long>(0)
    while (toVisit.isNotEmpty()) {
        val startValue = toVisit.removeFirst()
        operations.forEach { op ->
            val value = op(startValue).let { if (it < 10000) it else startValue }
            if (value !in numbers) {
                numbers.add(value)
                toVisit.add(value)
            }
        }
    }

    return numbers.sum()
}

fun main() {
    val day = "5"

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
