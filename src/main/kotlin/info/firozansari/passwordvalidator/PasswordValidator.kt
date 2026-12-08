package info.firozansari.passwordvalidator

/**
 * Composable, exception-free password validator demonstrating idiomatic Kotlin TDD
 * with sealed result types and functional rule composition.
 */
class PasswordValidator(
    private val rules: List<PasswordRule> = defaultRules(),
) {

    fun validate(password: String): ValidationResult {
        val errors = rules.mapNotNull { rule -> rule.validate(password) }
        return if (errors.isEmpty()) {
            ValidationResult.Valid
        } else {
            ValidationResult.Invalid(errors)
        }
    }

    companion object {
        fun defaultRules(minLength: Int = 8): List<PasswordRule> = listOf(
            PasswordRules.minLength(minLength),
            PasswordRules.requiresUppercase,
            PasswordRules.requiresLowercase,
            PasswordRules.requiresDigit,
            PasswordRules.requiresSpecialCharacter,
            PasswordRules.noWhitespace,
        )
    }
}
