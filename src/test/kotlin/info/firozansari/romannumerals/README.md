# Roman Numeral Converter Kata

A classic **Transformation Priority Premise (TPP)** TDD kata implementing bidirectional conversion between Arabic integers (`1..3999`) and canonical Roman numerals.

## Acceptance Criteria

* `toRoman(Int)` converts integers in `1..3999` to canonical Roman numerals (including subtractive notation such as `IV`, `IX`, `XL`, `XC`, `CD`, `CM`).
* `toRoman(Int)` throws `IllegalArgumentException` for values outside `1..3999`.
* `fromRoman(String)` parses canonical Roman numerals (case-insensitive, trimmed) back to their integer values.
* `fromRoman(String)` throws `IllegalArgumentException` for blank, unknown, or non-canonical forms (e.g., `"IIII"`, `"VV"`, `"IC"`, `"MMMM"`).
* `fromRoman(toRoman(n)) == n` holds for every integer `n` in `1..3999`.

## TDD Concepts Demonstrated

- **Transformation Priority Premise (TPP)**: Evolving from `1 -> "I"` to additive symbols (`II`, `III`) to subtractive pairs (`IV`, `IX`) to a clean table-driven loop.
- **Parameterized Tests**: `@ParameterizedTest` with `@CsvSource` and `@ValueSource`.
- **Exhaustive Property / Round-Trip Verification**: Verifying the inverse property across the entire valid domain (`1..3999`).
