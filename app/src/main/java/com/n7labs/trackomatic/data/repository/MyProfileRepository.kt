package com.n7labs.trackomatic.data.repository

import com.google.android.gms.auth.api.identity.SignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.n7labs.trackomatic.core.Constants
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.repository.*
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

/**
 * Note to self
 * the .await is used to wait the competition of a task without blocking the thread
 * it is used because the This suspending function is cancellable.
 * If the Job of the current coroutine is cancelled or completed while this suspending
 * function is waiting, this function stops waiting for the completion stage and
 * immediately resumes with CancellationException.
 */

class MyProfileRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private var oneTapClient: SignInClient,
    private var signInClient: GoogleSignInClient,
    private val firestore: FirebaseFirestore,
): ProfileRepository {

    override val displayName = auth.currentUser?.displayName.toString()
    override val photoUrl = auth.currentUser?.photoUrl.toString()

    override val isUserEmailVerifiedInFireBase: Boolean
        get() = auth.currentUser?.isEmailVerified == true

    override suspend fun fireSignOut(): SignOutResponse {
        return try {
            oneTapClient.signOut().await()
            auth.signOut()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun fireRevokeAccess(): RevokeAccessResponse {
        return try {
            auth.currentUser?.apply {
                firestore.collection(Constants.USERS).document(uid).delete().await()
                signInClient.revokeAccess().await()
                oneTapClient.signOut().await()
                delete().await()
            }
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    /**
     * Note to self
     * Ricordati di cambiare le regole di firestore db altrimenti da permission denied!
     */
    override suspend fun fireDeleteAccount(): DeleteAccountResponse {
        return try {
            auth.currentUser?.delete()?.await()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun fireSendEmailVerification(): SendEmailVerificationResponse {
        return try {
            auth.currentUser?.sendEmailVerification()?.await()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

}