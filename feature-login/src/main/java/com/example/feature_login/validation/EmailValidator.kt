package com.example.feature_login.validation

import android.util.Patterns

class EmailValidator {

    fun isValid(email: String): Boolean {
        return email.isNotBlank() &&
                !email.containsCyrillic() &&
                Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun String.containsCyrillic(): Boolean {
        return any { it.isCyrillic() }
    }

    private fun Char.isCyrillic(): Boolean {
        return Character.UnicodeBlock.of(this) == Character.UnicodeBlock.CYRILLIC
    }
}