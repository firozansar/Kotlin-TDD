# Bowling Game Kata

Based on Robert C. Martin's classic **Bowling Game** kata — a staple TDD exercise demonstrating how incremental tests drive clean domain design and refactoring.

## Acceptance Criteria

* A game consists of **10 frames** (up to 2 rolls per frame, plus bonus rolls in the 10th frame).
* **Gutter game** (20 rolls of 0) scores `0`.
* **All ones** (20 rolls of 1) scores `20`.
* **Spare** (10 pins knocked down in 2 rolls of a frame) awards a bonus equal to the next single roll.
* **Strike** (10 pins knocked down on the first roll of a frame) awards a bonus equal to the next two rolls.
* **Perfect game** (12 consecutive strikes) scores `300`.
* Invalid inputs (negative pins, > 10 pins, frame sum > 10, or rolling after game completion) are rejected.

## TDD Concepts Demonstrated

- **Classic Test Progression**: Gutter game → All ones → One spare → One strike → Perfect game → Mixed game → Validation.
- **Readable Test Helpers**: Extracting `rollMany`, `rollSpare`, and `rollStrike` in tests to keep test intent crystal clear.
- **State-Based Verification**: Asserting observable behavior (`score()` and `isComplete()`) rather than inspecting private roll arrays.
