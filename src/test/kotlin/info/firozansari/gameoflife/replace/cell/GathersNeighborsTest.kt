package info.firozansari.gameoflife.replace.cell

import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.Point
import info.firozansari.gameoflife.values.World
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("MooreGathersNeighbors Unit Tests")
class GathersNeighborsTest {

    private val subject = MooreGathersNeighbors()

    @Test
    fun `gathers all 8 surrounding coordinates including negative coordinates with their contents`() {
        val liveNeighbor1 = Coordinates(-1, 0)
        val liveNeighbor2 = Coordinates(1, 1)
        val world = World.of(Coordinates(0, 0), liveNeighbor1, liveNeighbor2)

        val neighbors = subject.gather(Coordinates(0, 0), world)

        assertEquals(8, neighbors.size)
        assertEquals(
            setOf(
                Point(Contents.Empty, Coordinates(-1, -1)),
                Point(Contents.Empty, Coordinates(0, -1)),
                Point(Contents.Empty, Coordinates(1, -1)),
                Point(Contents.Cell, Coordinates(-1, 0)),
                Point(Contents.Empty, Coordinates(1, 0)),
                Point(Contents.Empty, Coordinates(-1, 1)),
                Point(Contents.Empty, Coordinates(0, 1)),
                Point(Contents.Cell, Coordinates(1, 1)),
            ),
            neighbors.toSet(),
        )
    }
}
