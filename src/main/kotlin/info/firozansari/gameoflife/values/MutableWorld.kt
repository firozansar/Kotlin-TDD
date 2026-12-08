package info.firozansari.gameoflife.values

/**
 * Sparse mutable implementation of [World] that stores only live [Contents.Cell] coordinates,
 * allowing arbitrarily large or negative coordinates on an unbounded grid.
 */
class MutableWorld : World {

    private val population = mutableSetOf<Coordinates>()

    operator fun set(coordinates: Coordinates, contents: Contents) {
        when (contents) {
            Contents.Cell -> population.add(coordinates)
            Contents.Empty -> population.remove(coordinates)
        }
    }

    override fun at(coordinates: Coordinates): Contents =
        if (coordinates in population) Contents.Cell else Contents.Empty

    override fun liveCells(): Set<Coordinates> = population.toSet()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is World) return false
        return liveCells() == other.liveCells()
    }

    override fun hashCode(): Int = population.hashCode()

    override fun toString(): String = "World(liveCells=${liveCells()})"
}
