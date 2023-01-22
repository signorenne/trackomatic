package com.n7labs.trackomatic.ui.screens.main.settings

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.domain.events.HomeUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.ui.screens.main.settings.components.MapSettings
import com.n7labs.trackomatic.ui.screens.main.settings.components.MetricConfig
import com.n7labs.trackomatic.ui.screens.main.settings.components.SignOut
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.buttons.SubmitButton
import com.n7labs.trackomatic.ui.theme.*

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
@ExperimentalCoilApi
fun SettingsScreen(
    viewModel: SettingsViewModel,
    navToSignInScreen: () -> Unit
) {

    /**
     * Used to handle recomposition based on responses
     */
    SignOut(
        viewModel = viewModel,
        navToSignInScreen = navToSignInScreen
    )

    when(val response = viewModel.revokeAccessResponse) {
        is Response.Loading -> ProgressBar()
        is Response.Success -> {
            if(response.data == true)
                LaunchedEffect(response) {
                    navToSignInScreen()
                }
        }
        is Response.Failure -> LaunchedEffect(Unit) {
            Log.d("AUTH", response.toString())
        }
    }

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

    /**
     * Beginning of composable UI
     */
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        MapSettings(
            viewModel = viewModel,
            changeWeight = { viewModel.changeWeight(it) },
            changeMapType = { viewModel.changeMapType(it) },
            changeColorMap = { viewModel.changeColorMap(it) }
        )


        MetricConfig(
            viewModel = viewModel,
            changeMetric = { viewModel.changeMetrics(it) }
        )

        SubmitButton(
            onClick = { viewModel.onEvent(HomeUIEvent.SignOut) },
            text = "Sign out"
        )
        SubmitButton(
            onClick = { viewModel.onEvent(HomeUIEvent.RevokeGoogleAccess) },
            text = "Revoke Google"
        )

    }
}


