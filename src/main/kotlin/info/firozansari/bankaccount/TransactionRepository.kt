package info.firozansari.bankaccount

import java.time.LocalDate

interface TransactionRepository {
    fun addDeposit(amount: Int, date: LocalDate)
    fun addWithdrawal(amount: Int, date: LocalDate)
    fun allTransactions(): List<Transaction>
}

class InMemoryTransactionRepository : TransactionRepository {

    private val transactions = mutableListOf<Transaction>()

    override fun addDeposit(amount: Int, date: LocalDate) {
        transactions.add(Transaction(date = date, amount = amount))
    }

    override fun addWithdrawal(amount: Int, date: LocalDate) {
        transactions.add(Transaction(date = date, amount = -amount))
    }

    override fun allTransactions(): List<Transaction> = transactions.toList()
}
