package com.n7labs.trackomatic.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.n7labs.trackomatic.core.Constants
import com.n7labs.trackomatic.domain.adapters.FirestoreAdapter
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.repository.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MySessionRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore,
    private val adapter: FirestoreAdapter
): SessionRepository {

    private val sessionsRef = firestore.collection(Constants.SESSION_COLLECTION)

    private val userID: String
        get() = auth.currentUser!!.uid

    override suspend fun insertSession(
        session: Session
    ): InsertSessionResponse {
        return try {
            val sessionID = sessionsRef.document().id
            val encodedData = adapter(session, sessionID, userID)
            sessionsRef.document(sessionID).set(encodedData).await()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override suspend fun deleteSession(
        sessionID: String
    ): DeleteSessionResponse {
        return try {
            sessionsRef.document(sessionID).delete().await()
            Response.Success(true)
        } catch (e: Exception) {
            Response.Failure(e)
        }
    }

    override fun getListSessionsByDate() = callbackFlow {
        val snapshotListener = sessionsRef.whereEqualTo(
            Constants.USERID_FIELD,
            auth.currentUser!!.uid
        ).addSnapshotListener { snapshot, e ->
            val sessionResponse = if (snapshot != null) {
                val sessions = snapshot.toObjects(Session::class.java)
                Response.Success(sessions)
            } else {
                Response.Failure(e!!)
            }
            trySend(sessionResponse)
        }
        awaitClose {
            snapshotListener.remove()
        }
    }
}