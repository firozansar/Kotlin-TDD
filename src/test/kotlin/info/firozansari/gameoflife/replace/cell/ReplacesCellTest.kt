package info.firozansari.gameoflife.replace.cell

import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.Point
import info.firozansari.gameoflife.values.World
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MockKExtension::class)
@DisplayName("ReplacesCell Unit Tests")
class ReplacesCellTest {

    @MockK
    private lateinit var gathersNeighbors: GathersNeighbors

    @MockK
    private lateinit var determinesNextContents: DeterminesNextContents

    private lateinit var subject: ReplacesCell

    @BeforeEach
    fun setUp() {
        subject = ReplacesCell(gathersNeighbors, determinesNextContents)
    }

    @Test
    fun `gathers neighbors and determines next contents to build an Outcome`() {
        val coordinates = Coordinates(1337, 1337)
        val world = World.of(coordinates)
        val neighbors = listOf(
            Point(Contents.Cell, Coordinates(1336, 1337)),
            Point(Contents.Cell, Coordinates(1338, 1337)),
        )

        every { gathersNeighbors.gather(coordinates, world) } returns neighbors
        every { determinesNextContents.determine(Contents.Cell, neighbors) } returns Contents.Cell

        val outcome = subject.replace(coordinates, world)

        assertEquals(Contents.Cell, outcome.nextContents)
        assertEquals(neighbors, outcome.neighbors)
        verify(exactly = 1) { gathersNeighbors.gather(coordinates, world) }
        verify(exactly = 1) { determinesNextContents.determine(Contents.Cell, neighbors) }
    }
}
