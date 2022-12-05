package com.n7labs.trackomatic.domain.usecase.auth

import com.n7labs.trackomatic.domain.repository.ProfileRepository
import com.n7labs.trackomatic.domain.repository.SendEmailVerificationResponse
import javax.inject.Inject

class SendEmailVerification @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    suspend operator fun invoke(): SendEmailVerificationResponse =
        profileRepository.fireSendEmailVerification()
}