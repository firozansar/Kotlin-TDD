package info.firozansari.bankaccount

/**
 * Bank Account service built with Outside-In (London School) TDD.
 * Collaborates with [TransactionRepository], [StatementPrinter], and an injectable [Clock].
 */
class AccountService(
    private val transactionRepository: TransactionRepository,
    private val statementPrinter: StatementPrinter,
    private val clock: Clock = SystemClock(),
) {

    fun deposit(amount: Int) {
        require(amount > 0) { "Deposit amount must be positive, but was $amount." }
        transactionRepository.addDeposit(amount, clock.today())
    }

    fun withdraw(amount: Int) {
        require(amount > 0) { "Withdrawal amount must be positive, but was $amount." }
        transactionRepository.addWithdrawal(amount, clock.today())
    }

    fun printStatement() {
        statementPrinter.print(transactionRepository.allTransactions())
    }
}
