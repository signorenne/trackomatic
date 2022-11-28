package com.n7labs.trackomatic.domain.states

data class SignInFormState(
    val identification: String = "", // email or username
    val password: String = "",
)