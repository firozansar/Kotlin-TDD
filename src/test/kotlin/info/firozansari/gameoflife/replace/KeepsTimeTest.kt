package info.firozansari.gameoflife.replace

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

@DisplayName("SystemKeepsTime Unit Tests")
class KeepsTimeTest {

    @Test
    fun `reports timesUp as false before deadline and true once deadline is reached`() {
        var nowNanos = 1_000_000L
        val keepsTime = SystemKeepsTime(nanoTimeProvider = { nowNanos })

        val timeLimit = keepsTime.keep(timeLimitInMs = 5L)

        assertFalse(timeLimit.timesUp())

        nowNanos += 4_999_999L
        assertFalse(timeLimit.timesUp())

        nowNanos += 1L
        assertTrue(timeLimit.timesUp())
    }

    @Test
    fun `rejects negative time limits`() {
        val keepsTime = SystemKeepsTime()

        assertThrows<IllegalArgumentException> {
            keepsTime.keep(timeLimitInMs = -1L)
        }
    }
}
