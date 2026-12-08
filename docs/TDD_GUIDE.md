# Practical Guide to TDD in Kotlin

This guide summarizes the core workflows, testing styles, and idiomatic Kotlin patterns demonstrated across this repository.

---

## 1. The Red → Green → Refactor Cycle

Test-Driven Development is a short, disciplined feedback loop:

1. **Red — Write one small failing test.**
   Express the next requirement as an executable assertion. Run the test suite and verify it fails for the expected reason (not a typo or setup bug).
2. **Green — Make it pass as simply as possible.**
   Resist the urge to generalize prematurely. Hardcoding or writing straightforward logic is fine while you are getting to green.
3. **Refactor — Clean up while staying green.**
   Remove duplication, improve names, extract cohesive helpers or types, and re-run tests after every small change.

### Example Progression (String Calculator)

Look at [`StringCalculatorTest.kt`](../src/test/kotlin/info/firozansari/stringcalculator/StringCalculatorTest.kt) for a full 9-step progression:

```kotlin
// Step 1 (Red -> Green): Empty string returns 0
@Test
fun `returns 0 for an empty string`() {
    assertEquals(0, calculator.add(""))
}

// Step 2: Single number returns itself
// Step 3: Two comma-separated numbers return their sum
// ...
// Step 7: Negative numbers throw listing all negatives
```

Each test introduces **one** new dimension of behavior so failures immediately pinpoint what broke.

---

## 2. Two Complementary Schools of TDD

This repository includes examples of both major TDD styles so you can compare them directly:

### Classicist (Inside-Out / Chicago School)

- **Focus**: State and return values of domain objects.
- **Test doubles**: Prefer real objects; only double awkward external boundaries.
- **Best for**: Algorithms, value objects, domain calculations, parsers, and rules engines.
- **Examples in this repo**:
  - [`stringcalculator`](../src/test/kotlin/info/firozansari/stringcalculator/StringCalculatorTest.kt)
  - [`romannumerals`](../src/test/kotlin/info/firozansari/romannumerals/RomanNumeralConverterTest.kt)
  - [`bowling`](../src/test/kotlin/info/firozansari/bowling/BowlingGameTest.kt)
  - [`passwordvalidator`](../src/test/kotlin/info/firozansari/passwordvalidator/PasswordValidatorTest.kt)
  - [`money`](../src/test/kotlin/info/firozansari/money/MoneyTest.kt)

### Outside-In (London School / Double-Loop TDD)

- **Focus**: Collaborations and contracts between components, driven from an outer acceptance test inward.
- **Test doubles**: Use mocks/stubs (`MockK`) or lightweight fakes to discover collaborator interfaces before implementing them.
- **Best for**: Application services, orchestration layers, ports & adapters, and I/O boundaries.
- **Examples in this repo**:
  - [`gameoflife`](../src/test/kotlin/info/firozansari/gameoflife/README.md) — Discovery Testing collaborator tree (`SimulatesConway` → `ReplacesWorld` → `ReplacesCell`) + Conway pattern acceptance tests
  - [`bankaccount`](../src/test/kotlin/info/firozansari/bankaccount/PrintStatementAcceptanceTest.kt) — Outer acceptance test (`PrintStatementAcceptanceTest`) + inner unit tests (`AccountServiceTest`, `StatementPrinterTest`)
  - [`payment`](../src/test/kotlin/info/firozansari/payment/PaymentBrokerTest.kt) — Verifying collaboration with `WalletInterface` and `PaymentProviderInterface`
  - [`store`](../src/test/kotlin/info/firozansari/store/BookServiceImplTest.kt) — Service + repository contract

---

## 3. Idiomatic Kotlin TDD Patterns

### Descriptive Backtick Test Names & `@Nested` Specifications

Kotlin allows spaces in test method names using backticks, turning JUnit reports into readable behavioral specifications:

```kotlin
@DisplayName("String Calculator Kata")
class StringCalculatorTest {

    @Nested
    @DisplayName("Delimiters")
    inner class Delimiters {

        @Test
        fun `supports custom delimiters of arbitrary length`() {
            assertEquals(6, calculator.add("//[***]\n1***2***3"))
        }
    }
}
```

### Parameterized Tests for Tabular Cases

Avoid copy-pasting identical test methods that differ only in input/output data. Use `@ParameterizedTest` with `@CsvSource` or `@ValueSource` (see [`RomanNumeralConverterTest.kt`](../src/test/kotlin/info/firozansari/romannumerals/RomanNumeralConverterTest.kt)):

```kotlin
@ParameterizedTest(name = "{0} -> {1}")
@CsvSource(
    "4, IV",
    "9, IX",
    "42, XLII",
    "1994, MCMXCIV",
)
fun `converts valid Arabic integers to canonical Roman numerals`(arabic: Int, expectedRoman: String) {
    assertEquals(expectedRoman, converter.toRoman(arabic))
}
```

### Sealed Result Types Over Exceptions for Expected Outcomes

Exceptions are great for programming errors (`require` / `check`) or exceptional failures, while **sealed interfaces** shine when failure is a routine domain outcome that callers must handle explicitly (see [`PasswordValidator.kt`](../src/main/kotlin/info/firozansari/passwordvalidator/PasswordValidator.kt)):

```kotlin
sealed interface ValidationResult {
    data object Valid : ValidationResult
    data class Invalid(val errors: List<ValidationError>) : ValidationResult
}
```

In tests, `kotlin.test.assertIs<ValidationResult.Invalid>(result)` both asserts the type and smart-casts `result` cleanly.

### Deterministic Time via `Clock` Injection

Calling `LocalDate.now()` or `LocalTime.now()` directly inside domain code makes tests brittle and time-dependent. Wrap time behind a `fun interface` with a default system implementation (see [`Domain.kt`](../src/main/kotlin/info/firozansari/bankaccount/Domain.kt)):

```kotlin
fun interface Clock {
    fun today(): LocalDate
}

// In tests — zero mocking library required for simple stubs:
val fixedClock = Clock { LocalDate.of(2026, 1, 10) }
```

### Lightweight Fakes vs. MockK Verification

- Use a **lambda fake** (possible with Kotlin `fun interface`) when you just want to capture output or control a single return value:
  ```kotlin
  val printedLines = mutableListOf<String>()
  val fakeConsole = Console { line -> printedLines.add(line) }
  ```
- Use **MockK** (`every`, `verify`, `verifyOrder`) when you want to verify strict call counts, call ordering, or ensure an operation is **never** invoked on error paths:
  ```kotlin
  assertThrows<InsufficientFundsException> { broker.pay(10) }
  verify(exactly = 0) { provider.deposit(any(), any()) }
  ```

---

## 4. Common TDD Pitfalls to Avoid

| Pitfall | Why It Hurts | Better Approach |
| :--- | :--- | :--- |
| **Mocking the System Under Test (SUT)** | If you mock the class you're testing, your test only verifies MockK, not your code. | Instantiate the real SUT and mock/fake only its external collaborators. |
| **Testing private helpers or fields** | Couples tests to implementation details and breaks refactoring. | Test observable behavior through the public API. |
| **Using `try/catch` instead of `assertThrows`** | If the exception is *not* thrown, a `try/catch` test silently passes! | Always use JUnit 5's `assertThrows<ExpectedException> { ... }`. |
| **Skipping the Refactor step** | Production and test code accumulate duplication and become hard to extend. | Refactor both production code *and* test helpers (`rollMany`, builders) once green. |
| **Ignoring non-determinism** | `LocalDate.now()`, `Random`, or global mutable state causes flaky tests. | Inject `Clock`, `Random`, or repositories through the constructor. |

---

## 5. Suggested Practice Order

If you are working through this repository for study or team workshops, try this order:

1. **FizzBuzz** — Warm up your Red → Green → Refactor rhythm.
2. **String Calculator** — Practice incremental parsing and parameterized tests.
3. **Roman Numerals** — Practice Transformation Priority Premise (TPP) and round-trip testing.
4. **Bowling Game** — Practice state-based design and refactoring test helpers.
5. **Password Validator** — Practice sealed types and composable Kotlin functional rules.
6. **Payment Broker** — Practice MockK collaborator stubbing and negative verification.
7. **Bank Account** — Practice full double-loop Outside-In TDD with acceptance + unit tests.
8. **Game of Life** — Practice Discovery Testing across a multi-level collaborator tree with both MockK unit tests and pattern acceptance tests.
9. **Multi-Currency Money & Parking Lot** — Explore richer OOP domain modeling driven by tests.
