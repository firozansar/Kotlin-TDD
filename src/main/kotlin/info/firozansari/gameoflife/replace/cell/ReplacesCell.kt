package info.firozansari.gameoflife.replace.cell

import info.firozansari.gameoflife.values.Coordinates
import info.firozansari.gameoflife.values.Outcome
import info.firozansari.gameoflife.values.World

/**
 * Evaluates a single coordinate by gathering its neighbors and determining its next-generation contents.
 */
open class ReplacesCell(
    private val gathersNeighbors: GathersNeighbors = MooreGathersNeighbors(),
    private val determinesNextContents: DeterminesNextContents = DeterminesNextContents(),
) {

    open fun replace(coordinates: Coordinates, world: World): Outcome {
        val neighbors = gathersNeighbors.gather(coordinates, world)
        val nextContents = determinesNextContents.determine(world.at(coordinates), neighbors)
        return Outcome(nextContents = nextContents, neighbors = neighbors)
    }
}
