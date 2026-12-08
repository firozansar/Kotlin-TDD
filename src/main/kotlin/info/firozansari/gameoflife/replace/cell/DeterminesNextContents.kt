package info.firozansari.gameoflife.replace.cell

import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Point

/**
 * Pure domain implementation of Conway's Game of Life rules:
 * 1. Underpopulation: a live cell with fewer than 2 live neighbors dies.
 * 2. Survival: a live cell with 2 or 3 live neighbors lives on.
 * 3. Overpopulation: a live cell with more than 3 live neighbors dies.
 * 4. Reproduction: a dead cell with exactly 3 live neighbors becomes alive.
 */
class DeterminesNextContents {

    fun determine(oldContents: Contents, neighbors: Collection<Point>): Contents {
        val liveNeighborCount = neighbors.count { it.contents is Contents.Cell }

        return when (liveNeighborCount) {
            2 -> if (oldContents is Contents.Cell) Contents.Cell else Contents.Empty
            3 -> Contents.Cell
            else -> Contents.Empty
        }
    }
}
