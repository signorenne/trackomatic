package com.n7labs.trackomatic.domain.usecase.auth

import com.n7labs.trackomatic.domain.repository.ProfileRepository
import javax.inject.Inject

class IsUserEmailVerified @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    operator fun invoke(): Boolean = profileRepository.isUserEmailVerifiedInFireBase
}