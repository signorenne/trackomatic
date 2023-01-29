package com.n7labs.trackomatic.ui.screens.main.home.components

import android.net.Uri
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.repository.Sessions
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

    LazyColumn(
        modifier = Modifier.fillMaxSize()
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