package day04

import util.*

fun part(input: String, join: Boolean) {
    val barcodes = if (join) {
        listOf(readLines(input).joinToString(""))
    } else {
        readLines(input)
    }

    val sum = barcodes.sumOf { barCode ->
        var size = 0
        val barcodeIndexesByColor = barCode
            .withIndex()
            .filter { it.value != '?' }
            .groupBy(keySelector =  { it.value }, valueTransform = { it.index })

        do {
            size++
            val instructionIndexes = barcodeIndexesByColor.values.flatMap { indexes ->
                indexes.map { it % size }.distinct()
            }
        } while(instructionIndexes.size != instructionIndexes.distinct().size)
        size
    }
    sum.println()
}

fun main() {
    val day = "4"

    println("==== Day $day ====")
    val input = getPath(day, "input.txt")
    val test = getPath(day, "test.txt")

    runPart("Part 1") {
        part(test, join = false)
        part(input, join = false)
    }

    runPart("Part 2") {
        part(test, join = true)
        part(input, join = true)
    }
}
