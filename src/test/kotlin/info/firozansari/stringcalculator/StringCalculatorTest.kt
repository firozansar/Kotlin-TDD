package info.firozansari.stringcalculator

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

@DisplayName("String Calculator Kata")
class StringCalculatorTest {

    private val calculator = StringCalculator()

    @Nested
    @DisplayName("Basic summation")
    inner class BasicSummation {

        @Test
        fun `returns 0 for an empty string`() {
            assertEquals(0, calculator.add(""))
        }

        @ParameterizedTest(name = "\"{0}\" -> {1}")
        @CsvSource(
            "0, 0",
            "1, 1",
            "42, 42",
        )
        fun `returns the number itself for a single value`(input: String, expected: Int) {
            assertEquals(expected, calculator.add(input))
        }

        @ParameterizedTest(name = "\"{0}\" -> {1}")
        @CsvSource(
            "'1,2', 3",
            "'10,25', 35",
            "'1,2,3,4,5', 15",
        )
        fun `sums any amount of comma-separated numbers`(input: String, expected: Int) {
            assertEquals(expected, calculator.add(input))
        }
    }

    @Nested
    @DisplayName("Delimiters")
    inner class Delimiters {

        @Test
        fun `supports newlines alongside commas as delimiters`() {
            assertEquals(6, calculator.add("1\n2,3"))
        }

        @Test
        fun `supports a custom single-character delimiter`() {
            assertEquals(3, calculator.add("//;\n1;2"))
        }

        @Test
        fun `supports custom delimiters of arbitrary length`() {
            assertEquals(6, calculator.add("//[***]\n1***2***3"))
        }

        @Test
        fun `supports multiple custom delimiters`() {
            assertEquals(6, calculator.add("//[*][%]\n1*2%3"))
        }

        @Test
        fun `supports multiple multi-character custom delimiters`() {
            assertEquals(10, calculator.add("//[**][%%]\n1**2%%3**4"))
        }
    }

    @Nested
    @DisplayName("Validation and edge cases")
    inner class ValidationAndEdgeCases {

        @Test
        fun `throws NegativeNumbersNotAllowedException listing a single negative number`() {
            val exception = assertThrows<NegativeNumbersNotAllowedException> {
                calculator.add("1,-2,3")
            }

            assertEquals(listOf(-2), exception.negatives)
            assertEquals("Negatives not allowed: -2", exception.message)
        }

        @Test
        fun `throws NegativeNumbersNotAllowedException listing all negative numbers`() {
            val exception = assertThrows<NegativeNumbersNotAllowedException> {
                calculator.add("//;\n-1;2;-3;4;-5")
            }

            assertEquals(listOf(-1, -3, -5), exception.negatives)
            assertEquals("Negatives not allowed: -1, -3, -5", exception.message)
        }

        @ParameterizedTest(name = "\"{0}\" -> {1}")
        @CsvSource(
            "'2,1001', 2",
            "'2,1000', 1002",
            "'1001,2000,3', 3",
        )
        fun `ignores numbers strictly greater than 1000`(input: String, expected: Int) {
            assertEquals(expected, calculator.add(input))
        }
    }
}
