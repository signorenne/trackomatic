package com.n7labs.trackomatic.domain.events

sealed class SignInFormEvent {
    data class IdentificationChanged(val identification: String): SignInFormEvent()
    data class PasswordChanged(val password: String): SignInFormEvent()
    object Submit: SignInFormEvent()
}