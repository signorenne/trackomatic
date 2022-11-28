package com.n7labs.trackomatic.domain.usecase

import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import javax.inject.Inject

@Module
@InstallIn(ViewModelComponent::class)
class ValidatePasswordCheck @Inject constructor() {
    fun execute(password: String, passwordCheck: String): ValidationResult {
        return if (password == passwordCheck)
            ValidationResult(
                isSuccessful = true
            )
        else
            ValidationResult(
                isSuccessful = false,
                errorMessage = "The passwords do not match"
            )
    }
}