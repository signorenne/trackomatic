package com.n7labs.trackomatic.ui.screens.main.tom.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.domain.model.TrackingState
import com.n7labs.trackomatic.ui.screens.main.tom.TrackingActions

@Composable
fun ButtonsServices(
    actionServices: (TrackingActions) -> Unit,
    servicesState: TrackingState
) {
    if (servicesState == TrackingState.WAITING || servicesState == TrackingState.PAUSE) {
        FloatingActionButton(onClick = { actionServices(TrackingActions.START) }) {
            Icon(
                painter = painterResource(id = R.drawable.ic_play),
                contentDescription = "play_icon"
            )
        }
    }

    if (servicesState == TrackingState.TRACKING) {
        FloatingActionButton(onClick = { actionServices(TrackingActions.RESUME) }) {
            Icon(
                painter = painterResource(id = R.drawable.ic_pause),
                contentDescription = "resume_icon"
            )
        }
    }

    if (servicesState != TrackingState.WAITING) {
        Spacer(modifier = Modifier.size(20.dp))
        FloatingActionButton(onClick = { actionServices(TrackingActions.SAVED) }) {
            Icon(
                painter = painterResource(id = R.drawable.ic_stop),
                contentDescription = "stop_icon"
            )
        }
    }
}