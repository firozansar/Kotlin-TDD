package info.firozansari.bowling

/**
 * Ten-pin Bowling Game scoring engine inspired by Robert C. Martin's Bowling Game TDD Kata.
 */
class BowlingGame {

    private val rolls = mutableListOf<Int>()

    fun roll(pins: Int) {
        check(!isComplete()) { "Cannot roll after the game is complete." }
        require(pins in 0..MAX_PINS) { "Pins knocked down must be between 0 and $MAX_PINS, but was $pins." }
        validatePinsForCurrentFrame(pins)
        rolls.add(pins)
    }

    fun score(): Int {
        var totalScore = 0
        var rollIndex = 0

        repeat(TOTAL_FRAMES) {
            if (rollIndex >= rolls.size) return totalScore

            when {
                isStrike(rollIndex) -> {
                    totalScore += MAX_PINS + strikeBonus(rollIndex)
                    rollIndex += 1
                }
                isSpare(rollIndex) -> {
                    totalScore += MAX_PINS + spareBonus(rollIndex)
                    rollIndex += 2
                }
                else -> {
                    totalScore += framePins(rollIndex)
                    rollIndex += 2
                }
            }
        }

        return totalScore
    }

    fun isComplete(): Boolean {
        var frame = 1
        var index = 0

        while (frame < TOTAL_FRAMES) {
            if (index >= rolls.size) return false
            if (rolls[index] == MAX_PINS) {
                index += 1
            } else {
                if (index + 1 >= rolls.size) return false
                index += 2
            }
            frame += 1
        }

        val tenthFrameRolls = rolls.size - index
        return when {
            tenthFrameRolls < 2 -> false
            rolls[index] == MAX_PINS || rolls[index] + rolls[index + 1] == MAX_PINS -> tenthFrameRolls >= 3
            else -> tenthFrameRolls >= 2
        }
    }

    private fun validatePinsForCurrentFrame(pins: Int) {
        var frame = 1
        var index = 0

        while (frame < TOTAL_FRAMES && index < rolls.size) {
            if (rolls[index] == MAX_PINS) {
                index += 1
                frame += 1
            } else if (index + 1 < rolls.size) {
                index += 2
                frame += 1
            } else {
                require(rolls[index] + pins <= MAX_PINS) {
                    "Frame $frame cannot exceed $MAX_PINS pins (had ${rolls[index]}, rolled $pins)."
                }
                return
            }
        }

        // Tenth frame validation
        val remaining = rolls.size - index
        if (remaining == 1 && rolls[index] < MAX_PINS) {
            require(rolls[index] + pins <= MAX_PINS) {
                "Tenth frame cannot exceed $MAX_PINS pins on first two rolls."
            }
        } else if (remaining == 2 && rolls[index] == MAX_PINS && rolls[index + 1] < MAX_PINS) {
            require(rolls[index + 1] + pins <= MAX_PINS) {
                "Tenth frame bonus rolls cannot exceed $MAX_PINS pins after a non-strike second roll."
            }
        }
    }

    private fun isStrike(rollIndex: Int): Boolean =
        rollAt(rollIndex) == MAX_PINS

    private fun isSpare(rollIndex: Int): Boolean =
        rollAt(rollIndex) + rollAt(rollIndex + 1) == MAX_PINS

    private fun strikeBonus(rollIndex: Int): Int =
        rollAt(rollIndex + 1) + rollAt(rollIndex + 2)

    private fun spareBonus(rollIndex: Int): Int =
        rollAt(rollIndex + 2)

    private fun framePins(rollIndex: Int): Int =
        rollAt(rollIndex) + rollAt(rollIndex + 1)

    private fun rollAt(index: Int): Int =
        rolls.getOrElse(index) { 0 }

    companion object {
        private const val TOTAL_FRAMES = 10
        private const val MAX_PINS = 10
    }
}
