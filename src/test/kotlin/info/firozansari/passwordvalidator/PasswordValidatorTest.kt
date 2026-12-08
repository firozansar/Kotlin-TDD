package info.firozansari.passwordvalidator

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.assertIs

@DisplayName("Password Validator Kata")
class PasswordValidatorTest {

    private val validator = PasswordValidator()

    @Nested
    @DisplayName("Default password policy")
    inner class DefaultPolicy {

        @ParameterizedTest(name = "accepts strong password \"{0}\"")
        @ValueSource(strings = ["Str0ng!Pass", "K0tlin#TDD2026", "Abc1234$"])
        fun `returns Valid when password satisfies all rules`(password: String) {
            assertEquals(ValidationResult.Valid, validator.validate(password))
        }

        @Test
        fun `reports TOO_SHORT when password has fewer than 8 characters`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("Ab1!xyz"))
            assertEquals(listOf(ValidationError.TOO_SHORT), result.errors)
        }

        @Test
        fun `reports MISSING_UPPERCASE when password has no uppercase letters`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("weak1!pass"))
            assertEquals(listOf(ValidationError.MISSING_UPPERCASE), result.errors)
        }

        @Test
        fun `reports MISSING_LOWERCASE when password has no lowercase letters`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("STRONG1!PASS"))
            assertEquals(listOf(ValidationError.MISSING_LOWERCASE), result.errors)
        }

        @Test
        fun `reports MISSING_DIGIT when password has no digits`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("Strong!Pass"))
            assertEquals(listOf(ValidationError.MISSING_DIGIT), result.errors)
        }

        @Test
        fun `reports MISSING_SPECIAL_CHARACTER when password has no punctuation or symbols`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("Strong1Pass"))
            assertEquals(listOf(ValidationError.MISSING_SPECIAL_CHARACTER), result.errors)
        }

        @Test
        fun `reports CONTAINS_WHITESPACE when password contains spaces`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("Str0ng! Pass"))
            assertEquals(listOf(ValidationError.CONTAINS_WHITESPACE), result.errors)
        }

        @Test
        fun `aggregates all rule violations instead of failing fast on the first error`() {
            val result = assertIs<ValidationResult.Invalid>(validator.validate("abc "))

            assertEquals(
                setOf(
                    ValidationError.TOO_SHORT,
                    ValidationError.MISSING_UPPERCASE,
                    ValidationError.MISSING_DIGIT,
                    ValidationError.MISSING_SPECIAL_CHARACTER,
                    ValidationError.CONTAINS_WHITESPACE,
                ),
                result.errors.toSet(),
            )
        }
    }

    @Nested
    @DisplayName("Custom composable policies")
    inner class CustomPolicies {

        @Test
        fun `supports stricter admin policy with custom minimum length`() {
            val adminValidator = PasswordValidator(PasswordValidator.defaultRules(minLength = 12))

            val tooShort = assertIs<ValidationResult.Invalid>(adminValidator.validate("Str0ng!Pass"))
            assertTrue(ValidationError.TOO_SHORT in tooShort.errors)

            assertEquals(ValidationResult.Valid, adminValidator.validate("Str0ng!Admin9"))
        }

        @Test
        fun `supports minimal custom rule composition`() {
            val pinValidator = PasswordValidator(
                rules = listOf(
                    PasswordRules.minLength(4),
                    PasswordRules.requiresDigit,
                    PasswordRules.noWhitespace,
                ),
            )

            assertEquals(ValidationResult.Valid, pinValidator.validate("1234"))
            val invalid = assertIs<ValidationResult.Invalid>(pinValidator.validate("12"))
            assertEquals(listOf(ValidationError.TOO_SHORT), invalid.errors)
        }
    }
}
