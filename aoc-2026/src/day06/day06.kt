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

    val distances = (1..3).map { startId ->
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

    val pos1Distance = distances[0]
    val pos2Distance = distances[1]
    val pos3Distance = distances[2]

    val mults = listOf(1 to 1, -1 to 1, 1 to -1, -1 to -1)

    val pos1Reachable = mutableSetOf<Pair<Int, Int>>()
    (0..pos1Distance).forEach { xDelta ->
        mults.forEach { (mx, my) ->
            val yDelta = pos1Distance - xDelta
            val x = pos1.first + xDelta * mx
            val y = pos1.second + yDelta * my
            pos1Reachable.add(x to y)
        }
    }

    val pos2Reachable = mutableSetOf<Pair<Int, Int>>()
    (0..pos2Distance).forEach { xDelta ->
        mults.forEach { (mx, my) ->
            val yDelta = pos2Distance - xDelta
            val x = pos2.first + xDelta * mx
            val y = pos2.second + yDelta * my
            pos2Reachable.add(x to y)
        }
    }

    val pos3Reachable = mutableSetOf<Pair<Int, Int>>()
    (0..pos3Distance).forEach { xDelta ->
        mults.forEach { (mx, my) ->
            val yDelta = pos3Distance - xDelta
            val x = pos3.first + xDelta * mx
            val y = pos3.second + yDelta * my
            pos3Reachable.add(x to y)
        }
    }

    val reachable = pos1Reachable.intersect(pos2Reachable).intersect(pos3Reachable)
    reachable.println()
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
