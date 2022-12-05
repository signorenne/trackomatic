package com.n7labs.trackomatic.data.repository

import android.util.Log
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.identity.SignInClient
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FieldValue.serverTimestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.n7labs.trackomatic.core.Constants.CREATED_AT
import com.n7labs.trackomatic.core.Constants.DISPLAY_NAME
import com.n7labs.trackomatic.core.Constants.EMAIL
import com.n7labs.trackomatic.core.Constants.PHOTO_URL
import com.n7labs.trackomatic.core.Constants.SIGN_IN_REQUEST
import com.n7labs.trackomatic.core.Constants.SIGN_UP_REQUEST
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.repository.*
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Named
import javax.inject.Singleton

/**
 * Note to self
 * the .await is used to wait the competition of a task without blocking the thread
 * it is used because the This suspending function is cancellable.
 * If the Job of the current coroutine is cancelled or completed while this suspending
 * function is waiting, this function stops waiting for the completion stage and
 * immediately resumes with CancellationException.
 */

@Singleton
class MyAuthRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private var oneTapClient: SignInClient,
    @Named(SIGN_IN_REQUEST)
    private var signInRequest: BeginSignInRequest,
    @Named(SIGN_UP_REQUEST)
    private var signUpRequest: BeginSignInRequest,
    private val firestore: FirebaseFirestore
): AuthRepository {

    override val isUserAuthenticatedInFireBase: Boolean
        get() = auth.currentUser != null


    override suspend fun fireOneTapSignInWithGoogle(): OneTapSignInResponse {
        return try {
            // send a first request "signin" with oneTapClient
            val signInResult = oneTapClient.beginSignIn(signInRequest).await()
            Response.Success(signInResult)
        } catch (e: Exception) {
            try {
                // first request failed. now make a new one "signup"
                val signUpResult = oneTapClient.beginSignIn(signUpRequest).await()
                Response.Success(signUpResult)
            } catch (e: Exception) {
                Response.Failure(e)
            }
        }
    }

    override suspend fun fireSignInWithGoogle(googleCredential: AuthCredential): SignInWithGoogleResponse {
        return try {
            Log.d("REPO", "HERE")
            // request to sign in to firebaseAuth with googleCredentials (a tuple of email...)
            val authResult = auth.signInWithCredential(googleCredential).await()
            // if it is a new user, add it to firestore db
            val isNewUser = authResult.additionalUserInfo?.isNewUser ?: false
            Log.d("REPO", "HERE" + "1")
            if (isNewUser) {
                Log.d("REPO", "HERE" + "2")
                addUserToFirestore()
            }
            Log.d("REPO", "HERE" + "6")
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun fireSignInWithEmailAndPassword(
        email: String,
        password: String
    ): SignInWithEmailAndPasswordResponse {
        return try {
            // request to sign in with email and password to firebaseAuth
            auth.signInWithEmailAndPassword(email, password).await()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun fireCreateUserWithEmailAndPassword(
        username:String,
        email: String,
        password: String
    ): CreateUserWithEmailAndPasswordResponse {
        return try {
            // request the creation of a new user
            val result = auth.createUserWithEmailAndPassword(email, password).await()
            result?.user?.updateProfile(
                UserProfileChangeRequest.Builder().setDisplayName(username).build()
            )?.await()
            auth.currentUser?.sendEmailVerification()?.await()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun fireSendPasswordResetEmail(email: String): SendPasswordResetResponse {
        return try {
            auth.sendPasswordResetEmail(email)
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    private suspend fun addUserToFirestore() {
        Log.d("REPO", "HERE" + "3")
        auth.currentUser?.apply {
            Log.d("REPO", "HERE" + "4")
            // add the new user to the predefined firestore collection "users"
            val user = toUser()
            firestore.collection("users").document(uid).set(user).await()
            Log.d("REPO", "HERE" + "5")
        }
    }

    /**
     * Returns a Map<String, Any?>
     * This is basically the structure of the document in where
     * firebase auth stores
     */
    private fun FirebaseUser.toUser() = mapOf(
        DISPLAY_NAME to displayName,
        EMAIL to email,
        PHOTO_URL to photoUrl?.toString(),
        CREATED_AT to serverTimestamp()
    )

}