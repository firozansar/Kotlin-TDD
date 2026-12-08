package info.firozansari.romannumerals

/**
 * Bidirectional Roman numeral converter supporting canonical values in [MIN_VALUE]..[MAX_VALUE].
 */
class RomanNumeralConverter {

    fun toRoman(number: Int): String {
        require(number in MIN_VALUE..MAX_VALUE) {
            "Number must be between $MIN_VALUE and $MAX_VALUE, but was $number."
        }

        var remaining = number
        return buildString {
            for ((value, symbol) in VALUE_TO_SYMBOL) {
                while (remaining >= value) {
                    append(symbol)
                    remaining -= value
                }
            }
        }
    }

    fun fromRoman(roman: String): Int {
        val normalized = roman.trim().uppercase()
        require(normalized.isNotEmpty()) { "Roman numeral must not be blank." }

        var index = 0
        var total = 0

        while (index < normalized.length) {
            val matched = VALUE_TO_SYMBOL.firstOrNull { (_, symbol) ->
                normalized.startsWith(symbol, startIndex = index)
            } ?: throw IllegalArgumentException("Invalid Roman numeral: '$roman'.")

            total += matched.first
            index += matched.second.length
        }

        require(total in MIN_VALUE..MAX_VALUE && toRoman(total) == normalized) {
            "Non-canonical or invalid Roman numeral: '$roman'."
        }

        return total
    }

    companion object {
        const val MIN_VALUE = 1
        const val MAX_VALUE = 3999

        private val VALUE_TO_SYMBOL = listOf(
            1000 to "M",
            900 to "CM",
            500 to "D",
            400 to "CD",
            100 to "C",
            90 to "XC",
            50 to "L",
            40 to "XL",
            10 to "X",
            9 to "IX",
            5 to "V",
            4 to "IV",
            1 to "I",
        )
    }
}
