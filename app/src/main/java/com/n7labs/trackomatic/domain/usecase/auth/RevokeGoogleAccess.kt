package com.n7labs.trackomatic.domain.usecase.auth

import com.n7labs.trackomatic.domain.repository.ProfileRepository
import com.n7labs.trackomatic.domain.repository.RevokeAccessResponse
import javax.inject.Inject

class RevokeGoogleAccess @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(): RevokeAccessResponse = profileRepository.fireRevokeAccess()
}