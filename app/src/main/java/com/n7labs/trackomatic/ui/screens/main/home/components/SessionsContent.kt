package com.n7labs.trackomatic.ui.screens.main.home.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.repository.Sessions

@Composable
fun SessionsContent(
    sessions: Sessions,
    metricType: MetricType,
    deleteSession: (sessionID: String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(
            items = sessions
        ) { session ->
            SessionCard(
                session = session,
                metricType = metricType,
                deleteSession = {
                    session.sessionID?.let { sessionID ->
                        deleteSession(sessionID)
                    }
                }
            )
        }
    }
}