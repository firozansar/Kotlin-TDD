package info.firozansari.gameoflife

import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.World
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("Game of Life Acceptance Tests (Classic Conway Patterns)")
class GameOfLifeAcceptanceTest {

    @Nested
    @DisplayName("Still lifes (period 1)")
    inner class StillLifes {

        @Test
        fun `block remains unchanged across generations`() {
            val history = simulate(seed = ConwayPatterns.block(), generations = 3)

            assertEquals(4, history.size)
            history.forEach { world ->
                assertEquals(ConwayPatterns.block(), world)
            }
        }

        @Test
        fun `beehive remains unchanged across generations`() {
            val history = simulate(seed = ConwayPatterns.beehive(), generations = 2)

            history.forEach { world ->
                assertEquals(ConwayPatterns.beehive(), world)
            }
        }
    }

    @Nested
    @DisplayName("Oscillators (period 2)")
    inner class Oscillators {

        @Test
        fun `blinker oscillates between horizontal and vertical lines`() {
            val history = simulate(seed = ConwayPatterns.blinker(), generations = 2)

            val expectedVertical = World.fromAscii(
                """
                .#.
                .#.
                .#.
                """,
            )

            assertEquals(ConwayPatterns.blinker(), history[0])
            assertEquals(expectedVertical, history[1])
            assertEquals(ConwayPatterns.blinker(), history[2])
        }

        @Test
        fun `toad oscillates with period 2`() {
            val history = simulate(seed = ConwayPatterns.toad(), generations = 2)

            assertEquals(ConwayPatterns.toad(), history[0])
            assertEquals(ConwayPatterns.toad(), history[2])
        }
    }

    @Nested
    @DisplayName("Spaceships and extinction")
    inner class SpaceshipsAndExtinction {

        @Test
        fun `glider translates diagonally by (+1, +1) after 4 generations`() {
            val seed = ConwayPatterns.glider()
            val history = simulate(seed = seed, generations = 4)

            val expectedShiftedGlider = seed.liveCells()
                .map { (x, y) -> Coordinates(x + 1, y + 1) }
                .toSet()

            assertEquals(expectedShiftedGlider, history[4].liveCells())
        }

        @Test
        fun `single lonely cell dies out in one generation`() {
            val history = simulate(seed = World.of(Coordinates(0, 0)), generations = 1)

            assertTrue(history[1].liveCells().isEmpty())
        }
    }

    @Nested
    @DisplayName("ASCII world rendering")
    inner class AsciiRendering {

        @Test
        fun `renders a world cleanly within its live bounding box or explicit viewport`() {
            val blinker = ConwayPatterns.blinker()

            assertEquals("###", WorldRenderer.render(blinker))
            assertEquals(
                """
                ...
                ###
                ...
                """.trimIndent(),
                WorldRenderer.render(blinker, xRange = 0..2, yRange = 0..2),
            )
            assertEquals("", WorldRenderer.render(World.empty()))
        }
    }

    private fun simulate(seed: World, generations: Int): List<World> {
        val capturedGenerations = mutableListOf<World>()
        val simulator = SimulatesConway(
            generatesSeedWorld = GeneratesSeedWorld { seed },
            outputsWorld = OutputsWorld { world -> capturedGenerations.add(world) },
        )
        simulator.simulate(generations = generations)
        return capturedGenerations
    }
}
