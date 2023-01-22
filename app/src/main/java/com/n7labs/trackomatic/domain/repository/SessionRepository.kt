package com.n7labs.trackomatic.domain.repository

import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Session
import kotlinx.coroutines.flow.Flow

typealias InsertSessionResponse = Response<Boolean>
typealias DeleteSessionResponse = Response<Boolean>
typealias DeleteMultipleSessionResponse = Response<Boolean>

typealias Sessions = List<Session>
typealias SessionResponse = Response<Sessions>
typealias SessionDataResponse = Response<Float>

interface SessionRepository {

    /**
     * Insert and delete
     */
    suspend fun insertSession(session: Session): InsertSessionResponse
    suspend fun deleteSession(sessionID: String): DeleteSessionResponse
    suspend fun deleteMultipleSessions(SessionIDs: List<String>): DeleteMultipleSessionResponse

    /**
     * Data fetching
     */
    fun getListSessionsByTimestamp(): Flow<SessionResponse>
    fun getListSessionsByCaloriesBurned(): Flow<SessionResponse>
    fun getListSessionsByDistance(): Flow<SessionResponse>
    fun getListSessionsByAvgSpeed(): Flow<SessionResponse>
    fun getListSessionsByRunTimeRun(): Flow<SessionResponse>
    fun getListSessionsById(listIds: List<Long>): List<Session>
    fun getTotalTimeInMillis(): Flow<SessionDataResponse>
    fun getTotalCaloriesBurned(): Flow<SessionDataResponse>
    fun getTotalDistance(): Flow<SessionDataResponse>
    fun getTotalAVGSpeed(): Flow<SessionDataResponse>

}