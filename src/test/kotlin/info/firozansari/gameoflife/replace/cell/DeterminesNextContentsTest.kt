package info.firozansari.gameoflife.replace.cell

import info.firozansari.gameoflife.values.Contents
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.Point
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

@DisplayName("DeterminesNextContents Unit Tests (Conway's 4 Rules)")
class DeterminesNextContentsTest {

    private val subject = DeterminesNextContents()

    @Nested
    @DisplayName("When the current cell is alive")
    inner class LiveCellRules {

        @ParameterizedTest(name = "dies of underpopulation with {0} live neighbor(s)")
        @ValueSource(ints = [0, 1])
        fun `dies with fewer than 2 live neighbors`(liveCount: Int) {
            assertEquals(Contents.Empty, subject.determine(Contents.Cell, neighborsWithLiveCount(liveCount)))
        }

        @ParameterizedTest(name = "survives with {0} live neighbors")
        @ValueSource(ints = [2, 3])
        fun `survives with 2 or 3 live neighbors`(liveCount: Int) {
            assertEquals(Contents.Cell, subject.determine(Contents.Cell, neighborsWithLiveCount(liveCount)))
        }

        @ParameterizedTest(name = "dies of overpopulation with {0} live neighbors")
        @ValueSource(ints = [4, 5, 6, 7, 8])
        fun `dies with more than 3 live neighbors`(liveCount: Int) {
            assertEquals(Contents.Empty, subject.determine(Contents.Cell, neighborsWithLiveCount(liveCount)))
        }
    }

    @Nested
    @DisplayName("When the current cell is dead")
    inner class DeadCellRules {

        @ParameterizedTest(name = "stays dead with {0} live neighbor(s)")
        @ValueSource(ints = [0, 1, 2, 4, 5, 6, 7, 8])
        fun `stays dead unless it has exactly 3 live neighbors`(liveCount: Int) {
            assertEquals(Contents.Empty, subject.determine(Contents.Empty, neighborsWithLiveCount(liveCount)))
        }

        @ParameterizedTest(name = "becomes alive via reproduction with {0} live neighbors")
        @ValueSource(ints = [3])
        fun `becomes alive with exactly 3 live neighbors`(liveCount: Int) {
            assertEquals(Contents.Cell, subject.determine(Contents.Empty, neighborsWithLiveCount(liveCount)))
        }
    }

    private fun neighborsWithLiveCount(liveCount: Int): List<Point> =
        (0 until 8).map { index ->
            val contents = if (index < liveCount) Contents.Cell else Contents.Empty
            Point(contents = contents, coordinates = Coordinates(index, 0))
        }
}
