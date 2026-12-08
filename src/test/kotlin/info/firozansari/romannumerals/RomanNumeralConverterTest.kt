package info.firozansari.romannumerals

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

@DisplayName("Roman Numeral Converter Kata")
class RomanNumeralConverterTest {

    private val converter = RomanNumeralConverter()

    @Nested
    @DisplayName("Arabic to Roman")
    inner class ArabicToRoman {

        @ParameterizedTest(name = "{0} -> {1}")
        @CsvSource(
            "1, I",
            "2, II",
            "3, III",
            "4, IV",
            "5, V",
            "9, IX",
            "10, X",
            "40, XL",
            "42, XLII",
            "50, L",
            "90, XC",
            "99, XCIX",
            "100, C",
            "400, CD",
            "500, D",
            "900, CM",
            "1000, M",
            "1994, MCMXCIV",
            "2026, MMXXVI",
            "3999, MMMCMXCIX",
        )
        fun `converts valid Arabic integers to canonical Roman numerals`(arabic: Int, expectedRoman: String) {
            assertEquals(expectedRoman, converter.toRoman(arabic))
        }

        @ParameterizedTest(name = "rejects out-of-range integer {0}")
        @ValueSource(ints = [-10, -1, 0, 4000, 10000])
        fun `throws IllegalArgumentException for numbers outside 1 to 3999`(invalidNumber: Int) {
            assertThrows<IllegalArgumentException> {
                converter.toRoman(invalidNumber)
            }
        }
    }

    @Nested
    @DisplayName("Roman to Arabic")
    inner class RomanToArabic {

        @ParameterizedTest(name = "{0} -> {1}")
        @CsvSource(
            "I, 1",
            "IV, 4",
            "IX, 9",
            "XLII, 42",
            "XCIX, 99",
            "CDXLIV, 444",
            "MCMXCIV, 1994",
            "MMXXVI, 2026",
            "MMMCMXCIX, 3999",
        )
        fun `converts valid Roman numerals to Arabic integers`(roman: String, expectedArabic: Int) {
            assertEquals(expectedArabic, converter.fromRoman(roman))
        }

        @Test
        fun `handles lowercase and surrounding whitespace`() {
            assertEquals(1994, converter.fromRoman("  mcmxciv  "))
        }

        @ParameterizedTest(name = "rejects invalid Roman numeral \"{0}\"")
        @ValueSource(strings = ["", "   ", "IIII", "VV", "IC", "VX", "MMMM", "ABC", "IIV"])
        fun `throws IllegalArgumentException for invalid or non-canonical numerals`(invalidRoman: String) {
            assertThrows<IllegalArgumentException> {
                converter.fromRoman(invalidRoman)
            }
        }
    }

    @Nested
    @DisplayName("Round-trip property")
    inner class RoundTripProperty {

        @Test
        fun `toRoman and fromRoman are exact inverses across the entire valid range 1 to 3999`() {
            for (number in RomanNumeralConverter.MIN_VALUE..RomanNumeralConverter.MAX_VALUE) {
                val roman = converter.toRoman(number)
                assertEquals(number, converter.fromRoman(roman), "Round-trip failed for $number ($roman)")
            }
        }
    }
}
