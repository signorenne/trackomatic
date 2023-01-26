package com.n7labs.trackomatic.ui.screens.main.home

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.ui.screens.main.home.components.Sessions
import com.n7labs.trackomatic.ui.screens.main.home.components.SessionsContent
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.dialogs.DialogStatistics

@Composable
@ExperimentalCoilApi
fun HomeScreen(
    viewModel: HomeViewModel,
) {
    Log.d("MARIO", "HOME")
    when(val response = viewModel.settingsResponse) {
        is Response.Loading -> ProgressBar()
        is Response.Success ->  {
            if (response.data != null) {
                viewModel.settings.mapType = response.data.mapType
                viewModel.settings.metrics = response.data.metrics
                viewModel.settings.polyLineColor = response.data.polyLineColor
                viewModel.settings.polyLineWidth = response.data.polyLineWidth
            }
        }
        is Response.Failure -> Log.d("Male", response.e.toString())
    }

    Column(
        modifier = Modifier.padding(top = 20.dp).padding(bottom = 20.dp)
    ) {
        Sessions(
            viewModel = viewModel,
            sessionContent = { sessions ->
                SessionsContent(
                    sessions = sessions,
                    metricType = viewModel.settings.metrics,
                    deleteSession = { sessionID ->
                        viewModel.deleteSession(sessionID)
                    }
                )
            }
        )
    }
}