package com.n7labs.trackomatic.ui.screens.main.profile

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.domain.events.HomeUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.ui.screens.main.profile.components.GraphSessions
import com.n7labs.trackomatic.ui.screens.main.profile.components.Sessions
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.buttons.SubmitButton
import com.n7labs.trackomatic.ui.theme.ColorPalette
import com.n7labs.trackomatic.ui.theme.TextPalette

@Composable
@ExperimentalCoilApi
fun ProfileScreen(
    viewModel: ProfileViewModel
) {

    when(val response = viewModel.settingsResponse) {
        is Response.Loading -> {}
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
        modifier = Modifier.padding(vertical = 20.dp)
    ) {
        Card(
            shape = MaterialTheme.shapes.small,
            backgroundColor = ColorPalette.grey1,
            modifier = Modifier
                .padding(
                    start = 8.dp,
                    end = 8.dp,
                    top = 4.dp,
                    bottom = 4.dp
                )
                .fillMaxWidth(),
            elevation = 3.dp,
        ) {
            Column(
                modifier = Modifier.padding(vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Sessions(
                    viewModel = viewModel,
                    graphSessions = { sessions ->
                        GraphSessions(
                            sessions = sessions,
                            metricType = viewModel.settings.metrics,
                        )
                    }
                )
            }

        }
//        Sessions(
//            viewModel = viewModel,
//            sessionContent = { sessions ->
//                SessionsContent(
//                    sessions = sessions,
//                    metricType = viewModel.settings.metrics,
//                    deleteSession = { sessionID ->
//                        viewModel.deleteSession(sessionID)
//                    }
//                )
//            }
//        )
    }

}


