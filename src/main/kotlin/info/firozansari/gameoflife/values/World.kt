package info.firozansari.gameoflife.values

/**
 * Read-only view of a Conway's Game of Life generation on an unbounded 2D grid.
 */
interface World {
    fun at(coordinates: Coordinates): Contents
    fun liveCells(): Set<Coordinates>

    companion object {
        fun empty(): World = MutableWorld()

        fun of(vararg liveCoordinates: Coordinates): World =
            MutableWorld().apply {
                liveCoordinates.forEach { set(it, Contents.Cell) }
            }

        /**
         * Builds a [World] from a multi-line ASCII pattern where `#` or `O` or `*`
         * represents a live [Contents.Cell] and any other character represents [Contents.Empty].
         */
        fun fromAscii(pattern: String): World {
            val world = MutableWorld()
            pattern.trimIndent()
                .lines()
                .forEachIndexed { y, row ->
                    row.forEachIndexed { x, char ->
                        if (char == '#' || char == 'O' || char == '*') {
                            world[Coordinates(x, y)] = Contents.Cell
                        }
                    }
                }
            return world
        }
    }
}
