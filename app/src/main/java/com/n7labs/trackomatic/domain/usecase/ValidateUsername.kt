package com.n7labs.trackomatic.domain.usecase

import com.n7labs.trackomatic.domain.usecase.utils.Validator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import javax.inject.Inject

@Module
@InstallIn(ViewModelComponent::class)
class ValidateUsername @Inject constructor() {
    @Provides
    fun execute(target: String): ValidationResult {
        return if (Validator.isUsernameValid(target))
            ValidationResult(
                isSuccessful = true
            )
        else
            ValidationResult(
                isSuccessful = false,
                errorMessage = "The email is not valid, click on the helper button below"
            )
    }
}