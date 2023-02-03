package com.n7labs.trackomatic.ui.screens.main.home

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Settings
import com.n7labs.trackomatic.ui.screens.main.home.components.Sessions
import com.n7labs.trackomatic.ui.screens.main.home.components.SessionsContent
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar

@Composable
@ExperimentalCoilApi
fun HomeScreen(
    viewModel: HomeViewModel,
) {

    val settings by remember { mutableStateOf(Settings()) }

    when(val response = viewModel.settingsResponse) {
        is Response.Loading -> ProgressBar()
        is Response.Success ->  {
            if (response.data != null) {
                settings.mapConfig = response.data.mapConfig
                settings.metrics = response.data.metrics
            }
        }
        is Response.Failure -> Log.d("Male", response.e.toString())
    }

    Column(
        modifier = Modifier.padding(horizontal = 10.dp).padding(top = 10.dp)
    ) {
        Sessions(
            viewModel = viewModel,
            sessionContent = { sessions ->
                SessionsContent(
                    sessions = sessions,
                    metricType = settings.metrics,
                    deleteSession = { id, uri ->
                        viewModel.dImage(uri)
                        viewModel.dSession(id)
                    }
                )
            }
        )
    }
}