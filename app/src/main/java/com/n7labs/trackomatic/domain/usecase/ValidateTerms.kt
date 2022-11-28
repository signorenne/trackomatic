package com.n7labs.trackomatic.domain.usecase

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import javax.inject.Inject

@Module
@InstallIn(ViewModelComponent::class)
class ValidateTerms @Inject constructor() {
    fun execute(terms: Boolean): ValidationResult {
        return if (terms)
            ValidationResult(
                isSuccessful = true
            )
        else
            ValidationResult(
                isSuccessful = false,
                errorMessage = "Please accept the terms"
            )
    }
}