package info.firozansari.bankaccount

import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import java.time.LocalDate

@ExtendWith(MockKExtension::class)
@DisplayName("AccountService Unit Tests")
class AccountServiceTest {

    @MockK(relaxed = true)
    private lateinit var transactionRepository: TransactionRepository

    @MockK(relaxed = true)
    private lateinit var statementPrinter: StatementPrinter

    @MockK
    private lateinit var clock: Clock

    private lateinit var accountService: AccountService

    @BeforeEach
    fun setUp() {
        accountService = AccountService(transactionRepository, statementPrinter, clock)
    }

    @Test
    fun `stores a deposit transaction with the current date from Clock`() {
        val today = LocalDate.of(2026, 5, 1)
        every { clock.today() } returns today

        accountService.deposit(500)

        verify(exactly = 1) { transactionRepository.addDeposit(500, today) }
    }

    @Test
    fun `stores a withdrawal transaction with the current date from Clock`() {
        val today = LocalDate.of(2026, 5, 2)
        every { clock.today() } returns today

        accountService.withdraw(200)

        verify(exactly = 1) { transactionRepository.addWithdrawal(200, today) }
    }

    @ParameterizedTest(name = "rejects non-positive deposit {0}")
    @ValueSource(ints = [0, -1, -500])
    fun `rejects non-positive deposit amounts`(invalidAmount: Int) {
        assertThrows<IllegalArgumentException> {
            accountService.deposit(invalidAmount)
        }
        verify(exactly = 0) { transactionRepository.addDeposit(any(), any()) }
    }

    @ParameterizedTest(name = "rejects non-positive withdrawal {0}")
    @ValueSource(ints = [0, -1, -200])
    fun `rejects non-positive withdrawal amounts`(invalidAmount: Int) {
        assertThrows<IllegalArgumentException> {
            accountService.withdraw(invalidAmount)
        }
        verify(exactly = 0) { transactionRepository.addWithdrawal(any(), any()) }
    }

    @Test
    fun `delegates all recorded transactions to the StatementPrinter`() {
        val transactions = listOf(
            Transaction(LocalDate.of(2026, 5, 1), 1000),
            Transaction(LocalDate.of(2026, 5, 2), -250),
        )
        every { transactionRepository.allTransactions() } returns transactions

        accountService.printStatement()

        verify(exactly = 1) { statementPrinter.print(transactions) }
    }
}
