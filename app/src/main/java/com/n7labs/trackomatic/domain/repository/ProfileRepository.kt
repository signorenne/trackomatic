package com.n7labs.trackomatic.domain.repository

import com.n7labs.trackomatic.domain.model.Response

/**
 * Bunch of aliases to better organize code, every single one of the below listed,
 * is used as repository response of any type of call to external api
 */
typealias SignOutResponse = Response<Boolean>
typealias RevokeAccessResponse = Response<Boolean>
typealias DeleteAccountResponse = Response<Boolean>
typealias SendEmailVerificationResponse = Response<Boolean>

/**
 * Must have functionality to provide a full profile "modifications"
 */
interface ProfileRepository {

    val displayName: String
    val photoUrl: String

    val isUserEmailVerifiedInFireBase: Boolean

    suspend fun fireSignOut(): SignOutResponse

    suspend fun fireRevokeAccess(): RevokeAccessResponse

    suspend fun fireDeleteAccount(): DeleteAccountResponse

    suspend fun fireSendEmailVerification(): SendEmailVerificationResponse

}