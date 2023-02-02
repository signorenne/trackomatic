package com.n7labs.trackomatic.ui.screens.main.home.components

import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.repository.Sessions
import com.n7labs.trackomatic.ui.shared.dialogs.DialogStatistics
import com.n7labs.trackomatic.ui.theme.ColorPalette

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
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "A little bit empty here isn't it?",
                color = ColorPalette.Blue.medium,
                style = MaterialTheme.typography.caption,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center
            )
        }

    } else {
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
    }

    if (isDialogShow)
        DialogStatistics(
            hiddenDialog = { changeVisibleDialog(false) },
            deleteSession = deleteSession,
            session = dialogSession,
            metricType = metricType,
        )
}