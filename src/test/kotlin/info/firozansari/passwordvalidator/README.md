# Password Validator Kata

An idiomatic Kotlin TDD example showcasing **sealed result types** (avoiding exceptions for expected domain outcomes) and **composable functional rules** (`fun interface`).

## Acceptance Criteria

Under the default policy, a password is valid if and only if it:

* Has at least **8 characters** (`TOO_SHORT`).
* Contains at least one **uppercase letter** (`MISSING_UPPERCASE`).
* Contains at least one **lowercase letter** (`MISSING_LOWERCASE`).
* Contains at least one **digit** (`MISSING_DIGIT`).
* Contains at least one **special character** (`MISSING_SPECIAL_CHARACTER`).
* Contains **no whitespace** (`CONTAINS_WHITESPACE`).
* Returns **all** failed rules together inside `ValidationResult.Invalid(errors)` rather than stopping at the first failure.
* Allows composing custom policies (e.g., stricter admin length or lightweight PIN policies).

## TDD Concepts Demonstrated

- **Modeling Outcomes with Sealed Types**: `ValidationResult.Valid` vs. `ValidationResult.Invalid(errors)` makes test assertions type-safe (`kotlin.test.assertIs`) and exhaustive.
- **Open/Closed Rule Composition**: Using Kotlin `fun interface PasswordRule` lets new rules be added and tested independently.
- **Aggregating Validation Errors**: Driving multi-error feedback via focused unit tests.
