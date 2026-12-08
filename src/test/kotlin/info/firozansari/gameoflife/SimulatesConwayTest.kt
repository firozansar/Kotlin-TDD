package info.firozansari.gameoflife

import info.firozansari.gameoflife.replace.ReplacesWorld
import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.World
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import io.mockk.verifyOrder
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MockKExtension::class)
@DisplayName("SimulatesConway Unit Tests")
class SimulatesConwayTest {

    @MockK
    private lateinit var generatesSeedWorld: GeneratesSeedWorld

    @MockK
    private lateinit var replacesWorld: ReplacesWorld

    @MockK(relaxed = true)
    private lateinit var outputsWorld: OutputsWorld

    private lateinit var subject: SimulatesConway

    @BeforeEach
    fun setUp() {
        subject = SimulatesConway(generatesSeedWorld, replacesWorld, outputsWorld)
    }

    @Test
    fun `outputs only the seed world when simulating zero generations`() {
        val seedWorld = World.of(Coordinates(0, 0))
        every { generatesSeedWorld.generate() } returns seedWorld

        subject.simulate(generations = 0, timeLimitInMs = 1_337L)

        verify(exactly = 1) { outputsWorld.output(seedWorld) }
        verify(exactly = 0) { replacesWorld.replace(any(), any()) }
    }

    @Test
    fun `outputs seed world and evolved world for one generation`() {
        val seedWorld = World.of(Coordinates(0, 0))
        val generation1 = World.of(Coordinates(1, 1))
        every { generatesSeedWorld.generate() } returns seedWorld
        every { replacesWorld.replace(seedWorld, 1_337L) } returns generation1

        subject.simulate(generations = 1, timeLimitInMs = 1_337L)

        verifyOrder {
            outputsWorld.output(seedWorld)
            replacesWorld.replace(seedWorld, 1_337L)
            outputsWorld.output(generation1)
        }
    }

    @Test
    fun `threads each evolved world into the next generation in order`() {
        val gen0 = World.of(Coordinates(0, 0))
        val gen1 = World.of(Coordinates(1, 0))
        val gen2 = World.of(Coordinates(2, 0))
        every { generatesSeedWorld.generate() } returns gen0
        every { replacesWorld.replace(gen0, 500L) } returns gen1
        every { replacesWorld.replace(gen1, 500L) } returns gen2

        subject.simulate(generations = 2, timeLimitInMs = 500L)

        verifyOrder {
            outputsWorld.output(gen0)
            replacesWorld.replace(gen0, 500L)
            outputsWorld.output(gen1)
            replacesWorld.replace(gen1, 500L)
            outputsWorld.output(gen2)
        }
    }

    @Test
    fun `rejects negative generation counts`() {
        assertThrows<IllegalArgumentException> {
            subject.simulate(generations = -1)
        }
        verify(exactly = 0) { generatesSeedWorld.generate() }
        verify(exactly = 0) { outputsWorld.output(any()) }
    }
}
