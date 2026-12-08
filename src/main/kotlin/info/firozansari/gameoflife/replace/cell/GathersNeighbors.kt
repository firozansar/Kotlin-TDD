package info.firozansari.gameoflife.replace.cell

import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.Point
import info.firozansari.gameoflife.values.World

fun interface GathersNeighbors {
    fun gather(coordinates: Coordinates, world: World): Collection<Point>
}

/**
 * Gathers all 8 Moore neighbors surrounding a given coordinate in [World].
 */
class MooreGathersNeighbors : GathersNeighbors {

    override fun gather(coordinates: Coordinates, world: World): Collection<Point> =
        coordinates.neighborCoordinates().map { neighborCoord ->
            Point(contents = world.at(neighborCoord), coordinates = neighborCoord)
        }
}
