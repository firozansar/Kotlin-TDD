package info.firozansari.gameoflife.replace

import info.firozansari.gameoflife.replace.cell.ReplacesCell
import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.Outcome
import info.firozansari.gameoflife.values.Point
import info.firozansari.gameoflife.values.World
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MockKExtension::class)
@DisplayName("ReplacesWorld Unit Tests")
class ReplacesWorldTest {

    @MockK
    private lateinit var keepsTime: KeepsTime

    @MockK
    private lateinit var replacesCell: ReplacesCell

    private lateinit var subject: ReplacesWorld

    @BeforeEach
    fun setUp() {
        subject = ReplacesWorld(keepsTime, replacesCell)
    }

    @Test
    fun `returns an empty world immediately when old world has no live cells`() {
        val result = subject.replace(World.empty(), timeLimitInMs = 42L)

        assertTrue(result.liveCells().isEmpty())
        verify(exactly = 0) { replacesCell.replace(any(), any()) }
    }

    @Test
    fun `replaces a single live cell and stores its next contents`() {
        val timeLimit = mockk<TimeLimit>()
        every { timeLimit.timesUp() } returnsMany listOf(false, true)
        every { keepsTime.keep(42L) } returns timeLimit

        val origin = Coordinates(0, 0)
        val oldWorld = World.of(origin)
        every { replacesCell.replace(origin, oldWorld) } returns Outcome(Contents.Cell, emptyList())

        val result = subject.replace(oldWorld, timeLimitInMs = 42L)

        assertEquals(Contents.Cell, result.at(origin))
    }

    @Test
    fun `discovers and replaces neighbors of live cells without revisiting already evaluated coordinates`() {
        val timeLimit = TimeLimit { false }
        every { keepsTime.keep(42L) } returns timeLimit

        val origin = Coordinates(0, 0)
        val neighborCoord = Coordinates(50, 50)
        val oldWorld = World.of(origin)

        every { replacesCell.replace(origin, oldWorld) } returns Outcome(
            nextContents = Contents.Empty,
            neighbors = listOf(Point(Contents.Empty, neighborCoord)),
        )
        every { replacesCell.replace(neighborCoord, oldWorld) } returns Outcome(
            nextContents = Contents.Cell,
            neighbors = listOf(Point(Contents.Cell, origin)), // cycle back to origin
        )

        val result = subject.replace(oldWorld, timeLimitInMs = 42L)

        assertEquals(Contents.Empty, result.at(origin))
        assertEquals(Contents.Cell, result.at(neighborCoord))
        verify(exactly = 1) { replacesCell.replace(origin, oldWorld) }
        verify(exactly = 1) { replacesCell.replace(neighborCoord, oldWorld) }
    }

    @Test
    fun `stops evaluating remaining queued cells once timeLimit expires`() {
        val timeLimit = mockk<TimeLimit>()
        every { timeLimit.timesUp() } returnsMany listOf(false, true)
        every { keepsTime.keep(10L) } returns timeLimit

        val first = Coordinates(0, 0)
        val second = Coordinates(1, 0)
        val oldWorld = World.of(first)

        every { replacesCell.replace(first, oldWorld) } returns Outcome(
            nextContents = Contents.Cell,
            neighbors = listOf(Point(Contents.Empty, second)),
        )

        val result = subject.replace(oldWorld, timeLimitInMs = 10L)

        assertEquals(Contents.Cell, result.at(first))
        assertEquals(Contents.Empty, result.at(second))
        verify(exactly = 1) { replacesCell.replace(first, oldWorld) }
        verify(exactly = 0) { replacesCell.replace(second, oldWorld) }
    }
}
