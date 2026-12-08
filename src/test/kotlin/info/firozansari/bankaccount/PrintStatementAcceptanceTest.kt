package info.firozansari.bankaccount

import io.mockk.every
import io.mockk.mockk
import io.mockk.verifyOrder
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import java.time.LocalDate

@DisplayName("Bank Account Acceptance Test (Outside-In TDD)")
class PrintStatementAcceptanceTest {

    @Test
    fun `prints bank statement with all transactions in reverse chronological order`() {
        val clock = mockk<Clock>()
        val console = mockk<Console>(relaxed = true)
        val repository = InMemoryTransactionRepository()
        val printer = StatementPrinter(console)
        val account = AccountService(repository, printer, clock)

        every { clock.today() } returnsMany listOf(
            LocalDate.of(2026, 1, 10),
            LocalDate.of(2026, 1, 13),
            LocalDate.of(2026, 1, 14),
        )

        account.deposit(1000)
        account.deposit(2000)
        account.withdraw(500)
        account.printStatement()

        verifyOrder {
            console.printLine("Date | Amount | Balance")
            console.printLine("14/01/2026 | -500 | 2500")
            console.printLine("13/01/2026 | 2000 | 3000")
            console.printLine("10/01/2026 | 1000 | 1000")
        }
    }
}
