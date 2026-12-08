package info.firozansari.gameoflife

import info.firozansari.gameoflife.replace.ReplacesWorld

/**
 * Top-level orchestrator for Conway's Game of Life, designed using Outside-In / Discovery Testing.
 *
 * Inspired by Justin Searls' "How I Use Test Doubles" / Discovery Testing Game of Life:
 * - Video: https://www.youtube.com/watch?v=aeX5OXO-w30&list=PLIuJbrOVyGjl0keQ-QyiMEOCvmabJEf0t&index=2
 * - Blog:  https://blog.testdouble.com/posts/2015-09-10-how-i-use-test-doubles/
 */
class SimulatesConway(
    private val generatesSeedWorld: GeneratesSeedWorld,
    private val replacesWorld: ReplacesWorld = ReplacesWorld(),
    private val outputsWorld: OutputsWorld,
) {

    fun simulate(generations: Int, timeLimitInMs: Long = DEFAULT_TIME_LIMIT_MS) {
        require(generations >= 0) { "Generations must be non-negative, but was $generations." }

        var world = generatesSeedWorld.generate()
        repeat(generations) {
            outputsWorld.output(world)
            world = replacesWorld.replace(world, timeLimitInMs)
        }
        outputsWorld.output(world)
    }

    companion object {
        const val DEFAULT_TIME_LIMIT_MS = 1_000L
    }
}
