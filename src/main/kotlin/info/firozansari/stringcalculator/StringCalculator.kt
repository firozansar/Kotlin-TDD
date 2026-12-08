package info.firozansari.stringcalculator

/**
 * Roy Osherove's classic String Calculator TDD Kata implemented in idiomatic Kotlin.
 */
class StringCalculator {

    fun add(numbers: String): Int {
        if (numbers.isEmpty()) return 0

        val (delimiters, payload) = extractDelimitersAndPayload(numbers)
        if (payload.isEmpty()) return 0

        val parsedNumbers = payload
            .split(*delimiters.toTypedArray())
            .filter { it.isNotEmpty() }
            .map { it.trim().toInt() }

        val negatives = parsedNumbers.filter { it < 0 }
        if (negatives.isNotEmpty()) {
            throw NegativeNumbersNotAllowedException(negatives)
        }

        return parsedNumbers
            .filter { it <= MAX_ALLOWED_NUMBER }
            .sum()
    }

    private fun extractDelimitersAndPayload(input: String): Pair<List<String>, String> {
        if (!input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return DEFAULT_DELIMITERS to input
        }

        val headerEndIndex = input.indexOf('\n')
        require(headerEndIndex != -1) { "Custom delimiter header must end with a newline." }

        val delimiterSpec = input.substring(CUSTOM_DELIMITER_PREFIX.length, headerEndIndex)
        val payload = input.substring(headerEndIndex + 1)

        val customDelimiters = parseDelimiterSpec(delimiterSpec)
        return (customDelimiters + DEFAULT_DELIMITERS) to payload
    }

    private fun parseDelimiterSpec(spec: String): List<String> {
        if (spec.startsWith('[') && spec.endsWith(']')) {
            val matches = BRACKETED_DELIMITER_REGEX.findAll(spec)
                .map { it.groupValues[1] }
                .filter { it.isNotEmpty() }
                .toList()
            require(matches.isNotEmpty()) { "Custom delimiter cannot be empty." }
            return matches
        }
        require(spec.isNotEmpty()) { "Custom delimiter cannot be empty." }
        return listOf(spec)
    }

    companion object {
        private const val CUSTOM_DELIMITER_PREFIX = "//"
        private const val MAX_ALLOWED_NUMBER = 1000
        private val DEFAULT_DELIMITERS = listOf(",", "\n")
        private val BRACKETED_DELIMITER_REGEX = Regex("\\[([^\\]]+)]")
    }
}
