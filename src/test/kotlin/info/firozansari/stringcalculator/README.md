# String Calculator Kata

Based on Roy Osherove's classic **String Calculator** TDD kata — designed to be solved incrementally, one small Red → Green → Refactor cycle at a time.

## Acceptance Criteria (TDD Increments)

1. An empty string `""` returns `0`.
2. A single number `"1"` returns `1`.
3. Two comma-separated numbers `"1,2"` return their sum (`3`).
4. Any number of comma-separated values `"1,2,3,4,5"` return their sum (`15`).
5. Newlines (`\n`) are supported alongside commas (e.g., `"1\n2,3"` → `6`).
6. A custom single-character delimiter can be declared via `//[delimiter]\n` (e.g., `"//;\n1;2"` → `3`).
7. Negative numbers throw `NegativeNumbersNotAllowedException` listing **all** negative values found.
8. Numbers greater than `1000` are ignored (`"2,1001"` → `2`, `"2,1000"` → `1002`).
9. Custom delimiters of any length (`"//[***]\n1***2***3"`) and multiple custom delimiters (`"//[*][%]\n1*2%3"`) are supported.

## TDD Concepts Demonstrated

- **Incremental Red → Green → Refactor**: Building parsing logic step by step without over-engineering early.
- **JUnit 5 `@Nested` + `@DisplayName`**: Organizing tests by behavior into living documentation.
- **Parameterized Testing**: Using `@ParameterizedTest` and `@CsvSource` to cover multiple input/output pairs concisely.
- **Domain-Specific Exceptions**: Carrying structured error data (`negatives: List<Int>`) alongside clear messages.
