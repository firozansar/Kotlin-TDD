package info.firozansari.passwordvalidator

fun interface PasswordRule {
    fun validate(password: String): ValidationError?
}

object PasswordRules {

    fun minLength(length: Int = 8): PasswordRule = PasswordRule { password ->
        if (password.length < length) ValidationError.TOO_SHORT else null
    }

    val requiresUppercase: PasswordRule = PasswordRule { password ->
        if (password.none { it.isUpperCase() }) ValidationError.MISSING_UPPERCASE else null
    }

    val requiresLowercase: PasswordRule = PasswordRule { password ->
        if (password.none { it.isLowerCase() }) ValidationError.MISSING_LOWERCASE else null
    }

    val requiresDigit: PasswordRule = PasswordRule { password ->
        if (password.none { it.isDigit() }) ValidationError.MISSING_DIGIT else null
    }

    val requiresSpecialCharacter: PasswordRule = PasswordRule { password ->
        if (password.none { !it.isLetterOrDigit() && !it.isWhitespace() }) {
            ValidationError.MISSING_SPECIAL_CHARACTER
        } else {
            null
        }
    }

    val noWhitespace: PasswordRule = PasswordRule { password ->
        if (password.any { it.isWhitespace() }) ValidationError.CONTAINS_WHITESPACE else null
    }
}
