package info.firozansari.bowling

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

@DisplayName("Bowling Game Kata")
class BowlingGameTest {

    private lateinit var game: BowlingGame

    @BeforeEach
    fun setUp() {
        game = BowlingGame()
    }

    @Nested
    @DisplayName("Classic scoring progression")
    inner class ClassicScoringProgression {

        @Test
        fun `scores 0 for a gutter game`() {
            rollMany(times = 20, pins = 0)

            assertEquals(0, game.score())
            assertTrue(game.isComplete())
        }

        @Test
        fun `scores 20 for all ones`() {
            rollMany(times = 20, pins = 1)

            assertEquals(20, game.score())
            assertTrue(game.isComplete())
        }

        @Test
        fun `adds next roll as bonus for a spare`() {
            rollSpare()
            game.roll(3)
            rollMany(times = 17, pins = 0)

            assertEquals(16, game.score())
        }

        @Test
        fun `adds next two rolls as bonus for a strike`() {
            rollStrike()
            game.roll(3)
            game.roll(4)
            rollMany(times = 16, pins = 0)

            assertEquals(24, game.score())
        }

        @Test
        fun `scores 300 for a perfect game of 12 strikes`() {
            rollMany(times = 12, pins = 10)

            assertEquals(300, game.score())
            assertTrue(game.isComplete())
        }

        @Test
        fun `scores 150 for all spares of 5 pins plus final 5`() {
            rollMany(times = 21, pins = 5)

            assertEquals(150, game.score())
            assertTrue(game.isComplete())
        }

        @Test
        fun `scores a realistic mixed game accurately`() {
            val rolls = listOf(1, 4, 4, 5, 6, 4, 5, 5, 10, 0, 1, 7, 3, 6, 4, 10, 2, 8, 6)
            rolls.forEach { game.roll(it) }

            assertEquals(133, game.score())
            assertTrue(game.isComplete())
        }
    }

    @Nested
    @DisplayName("Game rules and validation")
    inner class GameRulesAndValidation {

        @Test
        fun `rejects negative pin counts`() {
            assertThrows<IllegalArgumentException> {
                game.roll(-1)
            }
        }

        @Test
        fun `rejects pin counts greater than 10`() {
            assertThrows<IllegalArgumentException> {
                game.roll(11)
            }
        }

        @Test
        fun `rejects second roll in a frame exceeding remaining pins`() {
            game.roll(7)

            assertThrows<IllegalArgumentException> {
                game.roll(4)
            }
        }

        @Test
        fun `tracks incomplete game before 10th frame finishes`() {
            rollMany(times = 19, pins = 0)

            assertFalse(game.isComplete())
        }

        @Test
        fun `rejects additional rolls after game is complete`() {
            rollMany(times = 20, pins = 0)

            assertThrows<IllegalStateException> {
                game.roll(1)
            }
        }
    }

    private fun rollMany(times: Int, pins: Int) {
        repeat(times) { game.roll(pins) }
    }

    private fun rollSpare() {
        game.roll(5)
        game.roll(5)
    }

    private fun rollStrike() {
        game.roll(10)
    }
}
