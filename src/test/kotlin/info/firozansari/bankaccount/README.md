# Bank Account Kata (Outside-In TDD)

Based on Sandro Mancuso's classic **Bank Kata** — an iconic exercise for practicing **Outside-In (London School / Double-Loop) TDD**.

## Acceptance Criteria

Given a client makes:
* A deposit of `1000` on `10/01/2026`
* A deposit of `2000` on `13/01/2026`
* A withdrawal of `500` on `14/01/2026`

When they call `printStatement()`, the console prints:

```text
Date | Amount | Balance
14/01/2026 | -500 | 2500
13/01/2026 | 2000 | 3000
10/01/2026 | 1000 | 1000
```

Additionally:
* Non-positive deposit and withdrawal amounts are rejected with `IllegalArgumentException`.

## Double-Loop TDD Workflow

1. **Outer Loop (Acceptance Test)**: Start by writing `PrintStatementAcceptanceTest` against the public entry point (`AccountService`). It fails until the whole slice works.
2. **Inner Loop (Unit Tests)**: Discover collaborators (`TransactionRepository`, `StatementPrinter`, `Clock`) and drive each one independently with fast unit tests (`AccountServiceTest`, `StatementPrinterTest`).
3. **Green Acceptance Test**: Wire the real collaborators together and watch the acceptance test turn green.

## TDD Concepts Demonstrated

- **Outside-In / London School TDD**: Starting from user-visible behavior and discovering collaborator contracts.
- **Deterministic Time via `Clock` Injection**: Avoiding flaky `LocalDate.now()` calls in tests.
- **Fakes vs. Mocks**: Comparing a lightweight lambda fake (`Console { printedLines.add(it) }`) with MockK (`verify` / `verifyOrder`).
