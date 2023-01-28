package com.n7labs.trackomatic.ui.screens.main.settings

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.domain.events.HomeUIEvent
import com.n7labs.trackomatic.domain.events.RestoreUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Settings
import com.n7labs.trackomatic.ui.screens.main.settings.components.MapSettings
import com.n7labs.trackomatic.ui.screens.main.settings.components.MetricConfig
import com.n7labs.trackomatic.ui.screens.main.settings.components.SignOut
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.buttons.SubmitButton
import com.n7labs.trackomatic.ui.shared.fields.PlainField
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

    var settings by remember { mutableStateOf(Settings()) }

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
                settings.mapConfig.style = response.data.mapConfig.style
                settings.mapConfig.weight = response.data.mapConfig.weight
                settings.mapConfig.colorValue = response.data.mapConfig.colorValue
                settings.metrics = response.data.metrics
                settings.userID = response.data.userID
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
            .padding(top = 20.dp)
            .padding(bottom = 20.dp)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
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
                    MapSettings(
                        settings = settings,
                        changeWeight = {
                            settings.mapConfig.weight = it
                            viewModel.updateSettings(settings)
                        },
                        changeMapType = {
                            settings.mapConfig.style = it
                            viewModel.updateSettings(settings)
                        },
                        changeColorMap = {
                            settings.mapConfig.colorValue = it.hashCode()
                            viewModel.updateSettings(settings)
                        },
                    )
                }
            }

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
                    MetricConfig(
                        settings = settings,
                        changeMetric = {
                            settings.metrics = it
                            viewModel.updateSettings(settings)
                        },
                    )
                }
            }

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
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = "Account",
                        color = TextPalette.light,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            fontSize = 20.sp,
                        )
                    )
                    SubmitButton(
                        onClick = { viewModel.onEvent(HomeUIEvent.SignOut) },
                        text = "Sign out"
                    )
                    SubmitButton(
                        onClick = { viewModel.onEvent(HomeUIEvent.RevokeGoogleAccess) },
                        text = "Revoke Google"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

            }
        }
    }
}


