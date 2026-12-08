package info.firozansari.gameoflife.replace

fun interface TimeLimit {
    fun timesUp(): Boolean
}

fun interface KeepsTime {
    fun keep(timeLimitInMs: Long): TimeLimit
}

/**
 * Wall-clock [KeepsTime] implementation backed by an injectable monotonic nanosecond clock
 * so expiration behavior can be tested deterministically without sleeping.
 */
class SystemKeepsTime(
    private val nanoTimeProvider: () -> Long = System::nanoTime,
) : KeepsTime {

    override fun keep(timeLimitInMs: Long): TimeLimit {
        require(timeLimitInMs >= 0) { "Time limit must be non-negative, but was $timeLimitInMs ms." }
        val deadlineNanos = nanoTimeProvider() + timeLimitInMs * NANOS_PER_MILLISECOND
        return TimeLimit { nanoTimeProvider() >= deadlineNanos }
    }

    companion object {
        private const val NANOS_PER_MILLISECOND = 1_000_000L
    }
}
