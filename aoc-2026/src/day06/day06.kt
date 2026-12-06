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

fun part2(input: String, target: Int, positions: List<Pair<Int, Int>>): Set<Pair<Int, Int>> {
    val lines = readLines(input)
    val lights = mutableMapOf<Int, MutableSet<Int>>()
    lines.forEach { line ->
        val ids = """(\d+)""".toRegex().findAll(line).map { it.value.toInt() }.toList()
        val fromId = ids.first()
        val toIds = ids.drop(1)

        toIds.forEach { toId ->
            if (toId !in lights) lights[toId] = mutableSetOf()
            if (fromId !in lights) lights[fromId] = mutableSetOf()

            lights[fromId]!!.add(toId)
            lights[toId]!!.add(fromId)
        }
    }

    val calcDistance = { startId: Int, target: Int ->
        val manhattanDistance = mutableMapOf<Int, Int>()
        val toVisit = mutableListOf(startId to 0)
        val visited = mutableSetOf<Int>()
        do {
            val (id, distance) = toVisit.removeFirst()
            visited.add(id)
            manhattanDistance[id] = distance
            val toAdd = lights[id]!!.filter { it !in visited && it !in toVisit.map { it.first } }
            toVisit.addAll(toAdd.map { it to distance + 1 })
        } while (toVisit.isNotEmpty())

        manhattanDistance[target]!!
    }

    val calcReachable = { pos: Pair<Int,Int>, distance: Int ->
        buildSet {
            (0..distance).forEach { xDelta ->
                val yDelta = distance - xDelta

                add(pos.first + xDelta to pos.second + yDelta)
                add(pos.first + xDelta*-1 to pos.second + yDelta)
                add(pos.first + xDelta to pos.second + yDelta*-1)
                add(pos.first + xDelta*-1 to pos.second + yDelta*-1)
            }
        }
    }

    val distance1 = calcDistance(1, target)
    val distance2 = calcDistance(2, target)
    val distance3 = calcDistance(3, target)

    val pos1Reachable = calcReachable(positions[0], distance1)
    val pos2Reachable = calcReachable(positions[1], distance2)
    val pos3Reachable = calcReachable(positions[2], distance3)

    return pos1Reachable.intersect(pos2Reachable).intersect(pos3Reachable)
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
