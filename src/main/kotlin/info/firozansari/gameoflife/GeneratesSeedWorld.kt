package info.firozansari.gameoflife

import info.firozansari.gameoflife.values.World

fun interface GeneratesSeedWorld {
    fun generate(): World
}

/**
 * Well-known Conway's Game of Life seed patterns for demonstrations and acceptance tests.
 */
object ConwayPatterns {

    /** 2x2 still life (period 1). */
    fun block(): World = World.fromAscii(
        """
        ##
        ##
        """,
    )

    /** Beehive still life (period 1). */
    fun beehive(): World = World.fromAscii(
        """
        .##.
        #..#
        .##.
        """,
    )

    /** Horizontal blinker oscillator (period 2). */
    fun blinker(): World = World.fromAscii(
        """
        ...
        ###
        ...
        """,
    )

    /** Toad oscillator (period 2). */
    fun toad(): World = World.fromAscii(
        """
        ....
        .###
        ###.
        ....
        """,
    )

    /** Glider spaceship (translates +1 in x and +1 in y every 4 generations). */
    fun glider(): World = World.fromAscii(
        """
        .#.
        ..#
        ###
        """,
    )
}
