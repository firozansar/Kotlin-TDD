package info.firozansari.bankaccount

import java.time.format.DateTimeFormatter

class StatementPrinter(private val console: Console) {

    fun print(transactions: List<Transaction>) {
        console.printLine(HEADER)

        var runningBalance = 0
        val statementLines = transactions.map { transaction ->
            runningBalance += transaction.amount
            formatLine(transaction, runningBalance)
        }

        statementLines.asReversed().forEach { line ->
            console.printLine(line)
        }
    }

    private fun formatLine(transaction: Transaction, balance: Int): String {
        val formattedDate = transaction.date.format(DATE_FORMATTER)
        return "$formattedDate | ${transaction.amount} | $balance"
    }

    companion object {
        const val HEADER = "Date | Amount | Balance"
        private val DATE_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    }
}
