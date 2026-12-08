package info.firozansari.gameoflife.replace

import info.firozansari.gameoflife.replace.cell.ReplacesCell
import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.MutableWorld
import info.firozansari.gameoflife.values.World

/**
 * Advances a [World] by one generation within a [TimeLimit].
 *
 * Evaluates every live cell in `oldWorld` plus all of its adjacent neighbors (the exact minimal
 * candidate set on an infinite grid), deduplicating coordinates with a `visited` set so no
 * coordinate is evaluated more than once per generation.
 */
open class ReplacesWorld(
    private val keepsTime: KeepsTime = SystemKeepsTime(),
    private val replacesCell: ReplacesCell = ReplacesCell(),
) {

    open fun replace(oldWorld: World, timeLimitInMs: Long): World {
        val newWorld = MutableWorld()
        val liveCells = oldWorld.liveCells()
        if (liveCells.isEmpty()) return newWorld

        val timeLimit = keepsTime.keep(timeLimitInMs)
        val visited = mutableSetOf<Coordinates>()
        val queue = ArrayDeque<Coordinates>()

        liveCells.forEach { coord ->
            if (visited.add(coord)) {
                queue.addLast(coord)
            }
        }

        while (queue.isNotEmpty() && !timeLimit.timesUp()) {
            val coordinates = queue.removeFirst()
            val outcome = replacesCell.replace(coordinates, oldWorld)
            newWorld[coordinates] = outcome.nextContents

            if (oldWorld.at(coordinates) is Contents.Cell) {
                outcome.neighbors.forEach { neighbor ->
                    if (visited.add(neighbor.coordinates)) {
                        queue.addLast(neighbor.coordinates)
                    }
                }
            }
        }

        return newWorld
    }
}
