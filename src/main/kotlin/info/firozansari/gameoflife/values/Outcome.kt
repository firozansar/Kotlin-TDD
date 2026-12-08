package info.firozansari.gameoflife.values

/**
 * Result of evaluating one coordinate: its next-generation [nextContents]
 * and the [neighbors] that were inspected.
 */
data class Outcome(
    val nextContents: Contents,
    val neighbors: Collection<Point>,
)
