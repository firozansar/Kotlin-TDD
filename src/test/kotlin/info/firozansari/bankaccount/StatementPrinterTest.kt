package info.firozansari.bankaccount

import io.mockk.mockk
import io.mockk.verify
import io.mockk.verifyOrder
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import java.time.LocalDate

@DisplayName("StatementPrinter Unit Tests")
class StatementPrinterTest {

    @Test
    fun `always prints the header even when there are no transactions`() {
        val console = mockk<Console>(relaxed = true)
        val printer = StatementPrinter(console)

        printer.print(emptyList())

        verify(exactly = 1) { console.printLine("Date | Amount | Balance") }
    }

    @Test
    fun `prints transactions in reverse chronological order with running balance`() {
        val printedLines = mutableListOf<String>()
        val fakeConsole = Console { line -> printedLines.add(line) }
        val printer = StatementPrinter(fakeConsole)

        printer.print(
            listOf(
                Transaction(LocalDate.of(2026, 3, 1), 500),
                Transaction(LocalDate.of(2026, 3, 2), -100),
                Transaction(LocalDate.of(2026, 3, 5), 250),
            ),
        )

        assertEquals(
            listOf(
                "Date | Amount | Balance",
                "05/03/2026 | 250 | 650",
                "02/03/2026 | -100 | 400",
                "01/03/2026 | 500 | 500",
            ),
            printedLines,
        )
    }

    @Test
    fun `prints lines strictly in order using MockK verifyOrder`() {
        val console = mockk<Console>(relaxed = true)
        val printer = StatementPrinter(console)

        printer.print(
            listOf(
                Transaction(LocalDate.of(2026, 4, 1), 100),
                Transaction(LocalDate.of(2026, 4, 2), -40),
            ),
        )

        verifyOrder {
            console.printLine("Date | Amount | Balance")
            console.printLine("02/04/2026 | -40 | 60")
            console.printLine("01/04/2026 | 100 | 100")
        }
    }
}
