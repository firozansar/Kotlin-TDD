# Test-Driven Development (TDD) Examples in Kotlin

A curated collection of **Test-Driven Development (TDD)** katas and real-world domain examples written in [Kotlin](https://kotlinlang.org/docs/home.html), using **JUnit 5** and **MockK**.

Whether you are learning the **Red → Green → Refactor** cycle for the first time or practicing **Outside-In (London School) TDD**, this repository provides progressive, self-contained examples you can read, run, and practice on your own.

---

## Tech Stack

| Tool | Version | Purpose |
| :--- | :--- | :--- |
| **Kotlin (JVM)** | `2.2.21` | Production and test code |
| **Gradle Wrapper** | `9.0.0` | Build and test automation |
| **JUnit Jupiter** | `5.14.2` | Unit, parameterized (`@ParameterizedTest`), and nested (`@Nested`) tests |
| **MockK** | `1.14.7` | Kotlin-first mocking and interaction verification |

---

## Getting Started

### Prerequisites

- **JDK 17+** installed and available on your `PATH` (or configured via `JAVA_HOME`).

### Useful Commands

```bash
# Run the full test suite
./gradlew test

# Build the project and run all verification tasks
./gradlew build

# Run tests for a specific kata package
./gradlew test --tests "info.firozansari.stringcalculator.*"

# Run a single test class
./gradlew test --tests "info.firozansari.bowling.BowlingGameTest"

# Force re-running all tests without Gradle cache
./gradlew test --rerun-tasks
```

---

## Catalog of TDD Examples

Examples are grouped from foundational katas to collaborative and multi-component domain models.

### 1. Foundational Katas (Classicist / State-Based TDD)

| Example | Source | Tests | Guide | TDD Concepts Covered |
| :--- | :--- | :--- | :--- | :--- |
| **FizzBuzz** | [`fizzbuzz`](src/main/kotlin/info/firozansari/fizzbuzz) | [`FizzBuzzProcessorTest`](src/test/kotlin/info/firozansari/fizzbuzz/FizzBuzzProcessorTest.kt) | — | Simplest Red → Green → Refactor warm-up |
| **String Calculator** | [`stringcalculator`](src/main/kotlin/info/firozansari/stringcalculator) | [`StringCalculatorTest`](src/test/kotlin/info/firozansari/stringcalculator/StringCalculatorTest.kt) | [`README`](src/test/kotlin/info/firozansari/stringcalculator/README.md) | 9-step incremental TDD, `@Nested`, `@ParameterizedTest`, custom exceptions |
| **Roman Numerals** | [`romannumerals`](src/main/kotlin/info/firozansari/romannumerals) | [`RomanNumeralConverterTest`](src/test/kotlin/info/firozansari/romannumerals/RomanNumeralConverterTest.kt) | [`README`](src/test/kotlin/info/firozansari/romannumerals/README.md) | Transformation Priority Premise (TPP), `@CsvSource`, full `1..3999` round-trip verification |
| **Bowling Game** | [`bowling`](src/main/kotlin/info/firozansari/bowling) | [`BowlingGameTest`](src/test/kotlin/info/firozansari/bowling/BowlingGameTest.kt) | [`README`](src/test/kotlin/info/firozansari/bowling/README.md) | Stateful scoring progression, readable test helpers, domain invariants |
| **Bit Operators** | — | [`BitOperatorsTest`](src/test/kotlin/info/firozansari/BitOperatorsTest.kt) | — | Learning tests for Kotlin bitwise operators (`inv`, `shl`, `ushr`, `and`, `or`, `xor`) |

### 2. Idiomatic Kotlin & Domain Validation

| Example | Source | Tests | Guide | TDD Concepts Covered |
| :--- | :--- | :--- | :--- | :--- |
| **Password Validator** | [`passwordvalidator`](src/main/kotlin/info/firozansari/passwordvalidator) | [`PasswordValidatorTest`](src/test/kotlin/info/firozansari/passwordvalidator/PasswordValidatorTest.kt) | [`README`](src/test/kotlin/info/firozansari/passwordvalidator/README.md) | Sealed result types (`Valid` / `Invalid`), `fun interface` rule composition, multi-error aggregation |
| **Login Manager** | [`login`](src/main/kotlin/info/firozansari/login) | [`LoginManagerTest`](src/test/kotlin/info/firozansari/login/LoginManagerTest.kt) | [`README`](src/test/kotlin/info/firozansari/login/README.md) | Given-When-Then naming, backtick test names, `assertThrows` |
| **Parcel Delivery** | [`parcel_delivery`](src/main/kotlin/info/firozansari/parcel_delivery) | [`ParcelInfoTest`](src/test/kotlin/info/firozansari/parcel_delivery/ParcelInfoTest.kt) | — | Pricing matrix with enums (`DeliveryType`, `PackageType`) |
| **Postal Rate Calculator** | [`calculator`](src/main/kotlin/info/firozansari/calculator) | [`PostalRateCalculatorTest`](src/test/kotlin/info/firozansari/calculator/PostalRateCalculatorTest.kt) | — | CLI input validation, boundary testing, `System.out` capture |

### 3. Collaborators, Mocking & Outside-In TDD

| Example | Source | Tests | Guide | TDD Concepts Covered |
| :--- | :--- | :--- | :--- | :--- |
| **Game of Life (Discovery TDD)** | [`gameoflife`](src/main/kotlin/info/firozansari/gameoflife) | [`gameoflife` tests](src/test/kotlin/info/firozansari/gameoflife) | [`README`](src/test/kotlin/info/firozansari/gameoflife/README.md) | Discovery Testing / Outside-In TDD, MockK collaborator tree, sealed `Contents`, infinite grid, Conway pattern acceptance tests |
| **Bank Account (Outside-In)** | [`bankaccount`](src/main/kotlin/info/firozansari/bankaccount) | [`bankaccount` tests](src/test/kotlin/info/firozansari/bankaccount) | [`README`](src/test/kotlin/info/firozansari/bankaccount/README.md) | Double-loop Outside-In TDD, Acceptance Test + Unit Tests, `Clock` injection, Fakes vs. MockK `verifyOrder` |
| **Payment Broker** | [`payment`](src/main/kotlin/info/firozansari/payment) | [`PaymentBrokerTest`](src/test/kotlin/info/firozansari/payment/PaymentBrokerTest.kt) | [`README`](src/test/kotlin/info/firozansari/payment/README.md) | MockK `@MockK`, stubbing collaborators, verifying side effects do not fire on failure |
| **Book Store Service** | [`store`](src/main/kotlin/info/firozansari/store) | [`BookServiceImplTest`](src/test/kotlin/info/firozansari/store/BookServiceImplTest.kt) | — | Repository pattern, Decorator (`ErrorCheckingBookRepository`), MockK `@ExtendWith(MockKExtension::class)` |

### 4. Classic Object-Oriented & Multi-Class Domain Models

| Example | Source | Tests | Guide | TDD Concepts Covered |
| :--- | :--- | :--- | :--- | :--- |
| **Multi-Currency Money** | [`money`](src/main/kotlin/info/firozansari/money) | [`MoneyTest`](src/test/kotlin/info/firozansari/money/MoneyTest.kt) | — | Kent Beck's *TDD by Example* (Value Objects, `Expression`/`Sum` composite, `Bank` exchange rates) |
| **Bike Shop** | [`bikeshop`](src/main/kotlin/info/firozansari/bikeshop) | [`bikeshop` tests](src/test/kotlin/info/firozansari/bikeshop) | — | Multi-entity domain modeling (`BikeShop`, `Customer`, `Staff`, bikes & components) |
| **Parking Lot System** | [`parking`](src/main/kotlin/info/firozansari/parking) | [`ParkingLotSystemTest`](src/test/kotlin/info/firozansari/parking/services/ParkingLotSystemTest.kt) | — | Observer pattern (`AirportSecurity`, `ParkingLotOwner`), allocation strategies, rich use cases |

---

## Documentation & Learning Guides

- **[Kotlin TDD Practical Guide](docs/TDD_GUIDE.md)** — Covers the Red → Green → Refactor cycle, Classicist vs. Outside-In TDD, idiomatic Kotlin testing patterns, and common pitfalls to avoid.
- **[Test-Driven Development (PDF)](docs/Test-driven-development.pdf)** — Foundational TDD overview.
- **[TDD Example Walkthrough (PDF)](docs/Test%20Driven%20Development%20(TDD)_%20Example%20Walkthrough.pdf)** — Step-by-step walkthrough.
- **[JetBrains: TDD with Kotlin](https://www.jetbrains.com/help/idea/tdd-with-kotlin.html#summary)** — Official JetBrains IntelliJ IDEA guide.
- **Game of Life Kata**: Inspired by Justin Searls' [*How I Use Test Doubles*](https://blog.testdouble.com/posts/2015-09-10-how-i-use-test-doubles/) and [kata-gameoflife](https://github.com/andrej-dyck/kata-gameoflife) — see [`gameoflife/README.md`](src/test/kotlin/info/firozansari/gameoflife/README.md).

---

## How to Practice With This Repo

1. Pick a kata from the catalog and read its `README.md` acceptance criteria first (before peeking at the implementation).
2. Create a scratch branch or package and implement **one acceptance criterion at a time**:
   - **Red**: Write the smallest failing test describing the next behavior.
   - **Green**: Write the simplest Kotlin code that makes the test pass.
   - **Refactor**: Improve naming, remove duplication, and keep all tests green.
3. Compare your solution and test structure with the reference implementation.

---

## Contributing

Contributions of new Kotlin TDD katas or test improvements are welcome! When adding a new example:

1. Place production code under `src/main/kotlin/info/firozansari/<kata>/`.
2. Place tests and a `README.md` (with acceptance criteria and TDD concepts covered) under `src/test/kotlin/info/firozansari/<kata>/`.
3. Add the new kata to the catalog table in this `README.md`.
4. Ensure `./gradlew build` passes cleanly with all tests green.

---

## License

Code licensed under the MIT License.

Copyright 2026 Firoz Ansari

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
