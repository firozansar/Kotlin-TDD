# Conway's Game of Life Kata (Outside-In / Discovery Testing)

An idiomatic Kotlin implementation of **Conway's Game of Life** on an unbounded 2D grid, designed using **Outside-In / Discovery Testing (London School TDD)** inspired by Justin Searls' [*How I Use Test Doubles*](https://blog.testdouble.com/posts/2015-09-10-how-i-use-test-doubles/) ([video walkthrough](https://www.youtube.com/watch?v=aeX5OXO-w30&list=PLIuJbrOVyGjl0keQ-QyiMEOCvmabJEf0t&index=2)) and [kata-gameoflife](https://github.com/andrej-dyck/kata-gameoflife).

---

## Conway's Four Rules

On an infinite 2D grid of square cells, each cell is either **alive** (`Contents.Cell`) or **dead** (`Contents.Empty`). Every generation, all cells update simultaneously based on their **8 Moore neighbors**:

1. **Underpopulation**: A live cell with **fewer than 2** live neighbors dies.
2. **Survival**: A live cell with **2 or 3** live neighbors stays alive.
3. **Overpopulation**: A live cell with **more than 3** live neighbors dies.
4. **Reproduction**: A dead cell with **exactly 3** live neighbors becomes alive.

---

## Architecture (Discovery Testing Collaborator Tree)

Rather than putting all grid traversal, neighbor counting, rule evaluation, timing, and rendering into one monolithic class, Outside-In TDD breaks the problem into small, single-responsibility collaborators:

```text
SimulatesConway
├── GeneratesSeedWorld     (supplies initial World; see ConwayPatterns)
├── OutputsWorld           (renders/records each generation; see WorldRenderer)
└── ReplacesWorld          (advances one generation within a TimeLimit)
    ├── KeepsTime          (creates a deterministic TimeLimit)
    └── ReplacesCell       (evaluates a single coordinate -> Outcome)
        ├── GathersNeighbors        (MooreGathersNeighbors: 8 surrounding Points)
        └── DeterminesNextContents  (pure implementation of Conway's 4 rules)
```

### Value Types (`info.firozansari.gameoflife.values`)

| Type | Role |
| :--- | :--- |
| `Coordinates(x, y)` | Immutable `data class` on an unbounded grid (supports negative coordinates) with `neighborCoordinates()`. |
| `Contents` | `sealed interface` with `Contents.Cell` and `Contents.Empty` — exhaustive `when` checks without shadowing `kotlin.Nothing`. |
| `Point(contents, coordinates)` | Pairs a grid coordinate with its contents in a given generation. |
| `Outcome(nextContents, neighbors)` | Returned by `ReplacesCell` so `ReplacesWorld` can store the next cell and discover adjacent candidate cells. |
| `World` / `MutableWorld` | Sparse representation storing only live `Coordinates`, with `World.of(...)` and `World.fromAscii(...)` factories. |

---

## Test Suite Overview

The test suite pairs **isolated MockK unit tests** (one per collaborator) with **end-to-end acceptance tests** (using real collaborators on famous Conway patterns):

| Test Class | Style | What It Verifies |
| :--- | :--- | :--- |
| [`SimulatesConwayTest`](SimulatesConwayTest.kt) | London School (MockK) | Zero/one/multiple generations, strict output & replacement call order (`verifyOrder`), negative generation rejection |
| [`ReplacesWorldTest`](replace/ReplacesWorldTest.kt) | London School (MockK) | Empty-world fast path, neighbor expansion, visited-cell deduplication on cycles, early stop when `TimeLimit` expires |
| [`KeepsTimeTest`](replace/KeepsTimeTest.kt) | Deterministic unit test | `SystemKeepsTime` deadline behavior via injected monotonic `nanoTimeProvider` (no `Thread.sleep`) |
| [`ReplacesCellTest`](replace/cell/ReplacesCellTest.kt) | London School (MockK) | Orchestration between `GathersNeighbors` and `DeterminesNextContents` |
| [`GathersNeighborsTest`](replace/cell/GathersNeighborsTest.kt) | State-based unit test | All 8 Moore neighbors gathered accurately, including negative coordinates |
| [`DeterminesNextContentsTest`](replace/cell/DeterminesNextContentsTest.kt) | Parameterized unit test | Exhaustive coverage of `0..8` live neighbors for both live (`Cell`) and dead (`Empty`) cells |
| [`GameOfLifeAcceptanceTest`](GameOfLifeAcceptanceTest.kt) | End-to-end acceptance test | Classic Conway patterns (**Block**, **Beehive**, **Blinker**, **Toad**, **Glider**), extinction, and ASCII rendering |

---

## Running the Game of Life Tests

```bash
./gradlew test --tests "info.firozansari.gameoflife.*"
```

---

## Key Improvements Over the Original WIP Port

The original `game-of-life` branch contained an unfinished Java-to-Kotlin port with commented-out Mockito tests. This version modernizes and completes it:

- Replaced `class Nothing : Contents()` (which shadowed `kotlin.Nothing`) with a `sealed interface Contents` (`Cell` / `Empty`).
- Replaced mutable nullable fields and `!!` chains with constructor injection, non-null types, and immutable Kotlin `data class` values.
- Completed all previously stubbed collaborators (`MutableWorld`, `MooreGathersNeighbors`, `SystemKeepsTime`, `ConwayPatterns`, `WorldRenderer`).
- Fixed infinite re-queuing in `ReplacesWorld` by tracking `visited` coordinates and seeding the minimal exact frontier (live cells + their 8 neighbors).
- Replaced commented-out Mockito tests with working JUnit 5 + MockK unit tests, parameterized rule tests, and real Conway pattern acceptance tests.
