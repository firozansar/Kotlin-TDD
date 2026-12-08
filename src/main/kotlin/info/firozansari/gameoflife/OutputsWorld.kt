package info.firozansari.gameoflife

import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.World

fun interface OutputsWorld {
    fun output(world: World)
}

/**
 * Renders a [World] into a compact ASCII grid bounded by either its live cells
 * or an explicit viewport (`xRange`, `yRange`).
 */
object WorldRenderer {

    fun render(
        world: World,
        xRange: IntRange? = null,
        yRange: IntRange? = null,
        liveChar: Char = '#',
        deadChar: Char = '.',
    ): String {
        val liveCells = world.liveCells()
        val resolvedX = xRange ?: run {
            if (liveCells.isEmpty()) return ""
            liveCells.minOf { it.x }..liveCells.maxOf { it.x }
        }
        val resolvedY = yRange ?: run {
            if (liveCells.isEmpty()) return ""
            liveCells.minOf { it.y }..liveCells.maxOf { it.y }
        }

        return resolvedY.joinToString("\n") { y ->
            buildString {
                for (x in resolvedX) {
                    val symbol = when (world.at(Coordinates(x, y))) {
                        Contents.Cell -> liveChar
                        Contents.Empty -> deadChar
                    }
                    append(symbol)
                }
            }
        }
    }
}
