package info.firozansari.gameoflife.values

/**
 * State of a single grid coordinate in Conway's Game of Life.
 *
 * Modeled as a sealed hierarchy so callers get exhaustive `when` checks
 * without shadowing [kotlin.Nothing].
 */
sealed interface Contents {
    data object Cell : Contents
    data object Empty : Contents
}
