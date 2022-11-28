package com.n7labs.trackomatic.domain.usecase.utils

class Validator {
    companion object {

        fun isPasswordValid(target: String): Boolean {
            return ValidatorPatterns.PASSWORD_PATTERN.matcher(target).matches()
        }

        fun isEmailValid(target: String): Boolean {
            return ValidatorPatterns.EMAIL_PATTERN.matcher(target).matches()
        }

        fun isUsernameValid(target: String): Boolean {
            return ValidatorPatterns.USERNAME_PATTERN.matcher(target).matches()
        }

    }
}