package com.n7labs.trackomatic.ui.screens.main.settings

import android.annotation.SuppressLint
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.domain.events.SettingsUIEvent
import com.n7labs.trackomatic.domain.events.SignInUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Settings
import com.n7labs.trackomatic.domain.model.UserProfile
import com.n7labs.trackomatic.domain.model.types.GenderType
import com.n7labs.trackomatic.ui.screens.main.settings.components.*
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.buttons.SubmitButton
import com.n7labs.trackomatic.ui.shared.dialogs.EditInfoDialog
import com.n7labs.trackomatic.ui.shared.fields.PlainField
import com.n7labs.trackomatic.ui.shared.fields.SelectOptionConfig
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

//    var settings by remember {
//        mutableStateOf(Settings())
//    }
//
//    var userProfile by remember {
//        mutableStateOf(UserProfile())
//    }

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
                viewModel.onEvent(SettingsUIEvent.SettingsChanged(response.data))
            }
        }
        is Response.Failure -> Log.d("Male", response.e.toString())
    }

    when(val response = viewModel.profileResponse) {
        is Response.Loading -> ProgressBar()
        is Response.Success ->  {
            if (response.data != null) {
                viewModel.onEvent(SettingsUIEvent.ProfileChanged(response.data))
            }
        }
        is Response.Failure -> Log.d("Male", response.e.toString())
    }

    when(val response = viewModel.profileSaveResponse) {
        is Response.Loading -> Unit
        is Response.Success -> {
            if(response.data == true) {
                Toast.makeText(
                    LocalContext.current,
                    "Profile info's saved",
                    Toast.LENGTH_SHORT
                ).show()
                viewModel.onEvent(SettingsUIEvent.ResetProfileSaveResponse)
            }
        }
        is Response.Failure -> Log.d("Male", response.e.toString())
    }

    val (isDialogShow, changeVisibleDialog) = rememberSaveable {
        mutableStateOf(false)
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
                        style = viewModel.settingsUIState.collectAsState().value.style,
                        lineWeight = viewModel.settingsUIState.collectAsState().value.lineWeight,
                        lineColor = viewModel.settingsUIState.collectAsState().value.lineColor,
                        changeWeight = {
//                            settings.mapConfig.weight = it
//                            viewModel.updateSettings(settings)
                            viewModel.onEvent(SettingsUIEvent.LineWeightChanged(it))
                        },
                        changeMapType = {
//                            settings.mapConfig.style = it
//                            viewModel.updateSettings(settings)
                            viewModel.onEvent(SettingsUIEvent.StyleChanged(it))
                        },
                        changeColorMap = {
//                            settings.mapConfig.colorValue = it.hashCode()
//                            viewModel.updateSettings(settings)
                            viewModel.onEvent(SettingsUIEvent.LineColorChanged(it))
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
                        metricType = viewModel.settingsUIState.collectAsState().value.metrics,
                        changeMetric = {
//                            settings.metrics = it
//                            viewModel.updateSettings(settings)
                            viewModel.onEvent(SettingsUIEvent.MetricsChanged(it))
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
                        text = "Profile",
                        color = TextPalette.light,
                        textAlign = TextAlign.Center,
                        style = TextStyle(
                            fontSize = 20.sp,
                        )
                    )
                    SubmitButton(
                        onClick = {
                            viewModel.onEvent(SettingsUIEvent.ResetProfileState)
                            changeVisibleDialog(true)
                        },
                        text = "Modify profile info's"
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
                        onClick = { viewModel.onEvent(SettingsUIEvent.SignOut) },
                        text = "Sign out"
                    )
                    SubmitButton(
                        onClick = { viewModel.onEvent(SettingsUIEvent.RevokeGoogleAccess) },
                        text = "Revoke Google"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }

            }
        }
    }

    if (isDialogShow) {
        EditInfoDialog(
            settingsUIState = viewModel.settingsUIState.collectAsState().value,
            changeAge = { viewModel.onEvent(SettingsUIEvent.AgeChanged(it)) },
            changeHeight = { viewModel.onEvent(SettingsUIEvent.HeightChanged(it)) },
            changeWeight = { viewModel.onEvent(SettingsUIEvent.WeightChanged(it)) },
            changeGender = { viewModel.onEvent(SettingsUIEvent.GenderChanged(it)) },
            changedFocusAge = { viewModel.onEvent(SettingsUIEvent.AgeFocusChanged) },
            changedFocusHeight = { viewModel.onEvent(SettingsUIEvent.HeightFocusChanged) },
            changedFocusWeight = { viewModel.onEvent(SettingsUIEvent.WeightFocusChanged) },
            hiddenDialog = { changeVisibleDialog(false) },
            saveProfile = { viewModel.onEvent(SettingsUIEvent.SubmitProfile) },
        )
    }

}
