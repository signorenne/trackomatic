package com.n7labs.trackomatic.domain.events

sealed class SignUpFormEvent {
    data class UsernameChanged(val username: String): SignUpFormEvent()
    data class EmailChanged(val email: String): SignUpFormEvent()
    data class PasswordChanged(val password: String): SignUpFormEvent()
    data class PasswordCheckChanged(val passwordCheck: String): SignUpFormEvent()
    data class TermsChanged(val acceptedTerms: Boolean): SignUpFormEvent()
    object Submit: SignUpFormEvent()
}