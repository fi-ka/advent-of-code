package day06

import util.*

fun distance(grid: Map<Int,Set<Int>>, visited: Set<Int>, id: Int, distance: Int): Int {
    val next = grid[id]!! - visited
    if (next.isEmpty()) return distance

    visited + next
    return next.sumOf {
        if (it !in visited)
            distance(grid, visited + next, it, distance + 1)
        else
            0
    }
}

fun part1(input: String): Int {
    val lines = readLines(input)
    val lightgrid = mutableMapOf<Int, MutableSet<Int>>()
    lines.forEach { line ->
        val ids = """(\d+)""".toRegex().findAll(line).map { it.value.toInt() }.toList()
        val fromId = ids.first()
        val toIds = ids.drop(1)

        ids.forEach {
            if (it !in lightgrid) lightgrid[it] = mutableSetOf()
        }

        toIds.forEach {
            lightgrid[fromId]!!.add(it)
            lightgrid[it]!!.add(fromId)
        }
    }


    val corners = lightgrid.filter { (_,connections) -> connections.size == 2}.keys
    val visited = mutableSetOf<Int>()
    val toVisit = corners.toMutableList()
    var id: Int
    do {
        id = toVisit.removeFirst()
        visited.add(id)
        val toAdd = lightgrid[id]!!.filter { it !in visited && it !in toVisit }
        toVisit.addAll(toAdd)
    } while (toVisit.isNotEmpty())

    return id
}

fun part2(input: String, target: Int, positions: List<Pair<Int, Int>>) {
    val lines = readLines(input)
    val lightgrid = mutableMapOf<Int, MutableSet<Int>>()
    lines.forEach { line ->
        val ids = """(\d+)""".toRegex().findAll(line).map { it.value.toInt() }.toList()
        val fromId = ids.first()
        val toIds = ids.drop(1)

        ids.forEach {
            if (it !in lightgrid) lightgrid[it] = mutableSetOf()
        }

        toIds.forEach {
            lightgrid[fromId]!!.add(it)
            lightgrid[it]!!.add(fromId)
        }
    }

    val deltas = (1..3).map { startId ->
        val manhattanDistance = mutableMapOf<Int,Int>()
        val toVisit = mutableListOf(startId to 0)
        val visited = mutableSetOf<Int>()
        do {
            val (id,distance) = toVisit.removeFirst()
            visited.add(id)
            manhattanDistance[id] = distance
            val toAdd = lightgrid[id]!!.filter { it !in visited && it !in toVisit.map { it.first } }
            toVisit.addAll(toAdd.map { it to distance+1 })
        } while (toVisit.isNotEmpty())

        manhattanDistance[target]!!
    }

    val (pos1, pos2, pos3) = positions
    val delta1 = deltas[0]
    val delta2 = deltas[1]
    val delta3 = deltas[2]

    val mults = listOf(1 to 1, -1 to 1, 1 to -1, -1 to -1)
    (0..delta1).forEach { d1 ->
        mults.forEach { (mx1, my1) ->
            val xd1 = delta1 - d1
            val yd1 = delta1 - xd1
            val x1 = pos1.first + xd1 * mx1
            val y1 = pos1.second + yd1 * my1

            (0..delta2).forEach { d2 ->
                mults.forEach { (mx2, my2) ->
                    val xd2 = delta2 - d2
                    val yd2 = delta2 - xd2
                    val x2 = pos2.first + xd2 * mx2
                    val y2 = pos2.second + yd2 * my2

                    (0..delta3).forEach { d3 ->
                         mults.forEach { (mx3, my3) ->
                            val xd3 = delta3 - d3
                            val yd3 = delta3 - xd3
                            val x3 = pos3.first + xd3 * mx3
                            val y3 = pos3.second + yd3 * my3

                            if (x1 == x2 && x2 == x3 &&
                                y1 == y2 && y2 == y3) {
                                (x1 to y1).println()
                            }
                         }
                    }
                }
            }
        }
    }
}

fun main() {
    val day = "6"

    println("==== Day $day ====")
    val input = getPath(day, "input.txt")
    val test = getPath(day, "test.txt")

    runPart("Part 1") {
        part1(test)
        part1(input)
    }

    runPart("Part 2") {
        part2(test, 7, listOf(11 to 20, 10 to 22, 12 to 20))
        part2(input, 2026, listOf(47 to 30, 29 to 59, 56 to 35))
    }
}
