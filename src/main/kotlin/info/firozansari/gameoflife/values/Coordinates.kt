package info.firozansari.gameoflife.values

/**
 * Immutable 2D coordinate on Conway's infinite grid.
 */
data class Coordinates(val x: Int, val y: Int) {

    fun neighborCoordinates(): List<Coordinates> = listOf(
        Coordinates(x - 1, y - 1),
        Coordinates(x, y - 1),
        Coordinates(x + 1, y - 1),
        Coordinates(x - 1, y),
        Coordinates(x + 1, y),
        Coordinates(x - 1, y + 1),
        Coordinates(x, y + 1),
        Coordinates(x + 1, y + 1),
    )
}
