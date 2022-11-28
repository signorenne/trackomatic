package com.n7labs.trackomatic.domain.usecase

import com.n7labs.trackomatic.domain.usecase.utils.Validator
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import javax.inject.Inject

@Module
@InstallIn(ViewModelComponent::class)
class ValidatePassword @Inject constructor() {
    fun execute(password: String): ValidationResult {
        return if (Validator.isPasswordValid(password))
            ValidationResult(
                isSuccessful = true
            )
        else
            ValidationResult(
                isSuccessful = false,
                errorMessage = "The password is not valid, click on the helper button below"
            )
    }
}