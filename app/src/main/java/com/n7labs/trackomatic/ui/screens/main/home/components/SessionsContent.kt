package com.n7labs.trackomatic.ui.screens.main.home.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.repository.Sessions
import com.n7labs.trackomatic.ui.other.EmptyScreen
import com.n7labs.trackomatic.ui.shared.dialogs.DialogStatistics

@Composable
fun SessionsContent(
    sessions: Sessions,
    metricType: MetricType,
    deleteSession: (id: String, uri: String) -> Unit,
) {

    val (isDialogShow, changeVisibleDialog) = rememberSaveable {
        mutableStateOf(false)
    }
    val (dialogSession, dialogSessionSetter) = rememberSaveable {
        mutableStateOf(Session())
    }

    if(sessions.isEmpty()) {
        EmptyScreen(
            animation = R.raw.empty,
            textEmpty = "A little bit empty here isn't it?",
            modifier = Modifier.padding(20.dp)
        )
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 10.dp)
        ) {
            items(
                items = sessions
            ) { session ->
                SessionCard(
                    session = session,
                    metricType = metricType,
                    showDialogStatistics = { s ->
                        dialogSessionSetter(
                            dialogSession.copy(
                                avgSpeedInMeters = s.avgSpeedInMeters,
                                distanceInMeters = s.distanceInMeters,
                                timeRunInMillis = s.timeRunInMillis,
                                caloriesBurned = s.caloriesBurned,
                                listPolyLine = s.listPolyLine,
                                timestamp = s.timestamp,
                                mapConfig = s.mapConfig,
                                uri = s.uri,
                                sessionID = s.sessionID,
                                userID = s.userID
                            )
                        )
                        changeVisibleDialog(true)
                    }
                )
                if (session != sessions.last())
                    Spacer(modifier = Modifier.height(10.dp))
            }
        }   
    }

    if (isDialogShow)
        DialogStatistics(
            hiddenDialog = { changeVisibleDialog(false) },
            deleteSession = deleteSession,
            session = dialogSession,
            metricType = metricType,
        )
}