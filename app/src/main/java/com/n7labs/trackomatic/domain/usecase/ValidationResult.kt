package com.n7labs.trackomatic.domain.usecase

data class ValidationResult(
    val isSuccessful: Boolean,
    val errorMessage: String? = null
)