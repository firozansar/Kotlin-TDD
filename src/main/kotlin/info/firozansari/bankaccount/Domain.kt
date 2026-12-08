package info.firozansari.bankaccount

import java.time.LocalDate

data class Transaction(
    val date: LocalDate,
    val amount: Int,
)

fun interface Clock {
    fun today(): LocalDate
}

class SystemClock : Clock {
    override fun today(): LocalDate = LocalDate.now()
}

fun interface Console {
    fun printLine(line: String)
}
