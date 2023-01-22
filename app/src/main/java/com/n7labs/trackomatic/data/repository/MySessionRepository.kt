package com.n7labs.trackomatic.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.n7labs.trackomatic.core.Constants
import com.n7labs.trackomatic.domain.adapters.FirestoreAdapter
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.repository.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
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

    override suspend fun deleteMultipleSessions(
        SessionIDs: List<String>
    ): DeleteMultipleSessionResponse {
        TODO("Not yet implemented")
    }

    override fun getListSessionsByTimestamp() = callbackFlow {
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

    override fun getListSessionsByCaloriesBurned() = callbackFlow {
        val snapshotListener = sessionsRef.whereEqualTo(
            Constants.USERID_FIELD,
            auth.currentUser!!.uid
        ).orderBy(
            Constants.CALORIES_FIELD,
            Query.Direction.ASCENDING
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

    override fun getListSessionsByDistance(): Flow<SessionResponse> {
        TODO("Not yet implemented")
    }

    override fun getListSessionsByAvgSpeed(): Flow<SessionResponse> {
        TODO("Not yet implemented")
    }

    override fun getListSessionsByRunTimeRun(): Flow<SessionResponse> {
        TODO("Not yet implemented")
    }

    override fun getListSessionsById(listIds: List<Long>): List<Session> {
        TODO("Not yet implemented")
    }

    override fun getTotalTimeInMillis(): Flow<SessionDataResponse> {
        TODO("Not yet implemented")
    }

    override fun getTotalCaloriesBurned(): Flow<SessionDataResponse> {
        TODO("Not yet implemented")
    }

    override fun getTotalDistance(): Flow<SessionDataResponse> {
        TODO("Not yet implemented")
    }

    override fun getTotalAVGSpeed(): Flow<SessionDataResponse> {
        TODO("Not yet implemented")
    }
}