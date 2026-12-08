package info.firozansari.gameoflife.values

/**
 * A specific coordinate together with its [Contents] in a given generation.
 */
data class Point(
    val contents: Contents,
    val coordinates: Coordinates,
)
