package com.n7labs.trackomatic.ui.screens.main.tom

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.annotation.ExperimentalCoilApi
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.*
import com.n7labs.trackomatic.core.*
import com.n7labs.trackomatic.data.services.TrackingServices
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.ui.screens.main.tom.components.ButtonsServices
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.dialogs.SaveDialog
import com.n7labs.trackomatic.ui.theme.ColorPalette
import com.n7labs.trackomatic.ui.theme.TextPalette

@RequiresApi(Build.VERSION_CODES.O)
@Composable
@ExperimentalCoilApi
fun ToMScreen(
    viewModel: ToMViewModel,
    navToHomeScreen:() -> Unit
) {

    /**
     * Used to handle recomposition based on responses
     */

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

    val applicationContext = LocalContext.current.applicationContext

    val (isDialogShow, changeVisibleDialog) = rememberSaveable {
        mutableStateOf(false)
    }

    val servicesState by viewModel.stateTracking.collectAsState()
    val lastLocation by viewModel.lastLocation.collectAsState()
    val polyData by viewModel.polyData.collectAsState()
    val timeRun by viewModel.timeRun.collectAsState()

    val cameraPositionState = rememberCameraPositionState {}
    lastLocation?.let {
        LaunchedEffect(key1 = lastLocation) {
            cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(lastLocation!!, 17.5f))
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(modifier = Modifier
            .fillMaxHeight(0.7f)
        ) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(
                    isMyLocationEnabled = true,
                    mapType = viewModel.settings.mapType,
                ),
                uiSettings = MapUiSettings(
                    compassEnabled = false,
                    //rotationGesturesEnabled = false,
                    //scrollGesturesEnabled = false,
                    //scrollGesturesEnabledDuringRotateOrZoom = false,
                    mapToolbarEnabled = false,
                    myLocationButtonEnabled = false,
                    zoomControlsEnabled = false,
                    //zoomGesturesEnabled = false,
                    tiltGesturesEnabled = false,
                    indoorLevelPickerEnabled = false,
                )
            ) {
//                if (listPolyline.size != polyData!!.size) {
//                    listPolyline.clear()
                    polyData!!.forEach {
                        Polyline(
                            points = it,
                            width = viewModel.settings.polyLineWidth.value,
                            color = Color(viewModel.settings.polyLineColor)
                        )
                    }
//                } else {
//                    polyData?.let { Polyline(
//                        points = it.last(),
//                        width = viewModel.settings.polyLineWidth.value,
//                        color = Color(viewModel.settings.polyLineColor)
//                    ) }
//                }
            }
        }
        Box(modifier = Modifier.fillMaxHeight()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(35.dp))
                Text(
                    text = timeRun.toFullFormatTime(true),
                    style = MaterialTheme.typography.h4,
                    color = TextPalette.light,
                )
                Spacer(modifier = Modifier.height(20.dp))
                Row {
                    ButtonsServices(
                        actionServices = { action ->
                            when (action) {
                                TrackingActions.START -> TrackingServices.startServicesOrResume(applicationContext)
                                TrackingActions.RESUME -> TrackingServices.pauseServices(applicationContext)
                                TrackingActions.SAVED -> {
                                    TrackingServices.pauseServices(applicationContext)
                                    viewModel.changeAnimation(false)
                                    changeVisibleDialog(true)
                                }
                            }
                        },
                        servicesState = servicesState
                    )
                }
            }
        }
    }

    if(isDialogShow) {
        SaveDialog(
            hiddenDialog = {
                changeVisibleDialog(false)
            },
            saveSession = {
                val bounds = LatLngBounds.builder().apply {
                    polyData!!.forEach { list ->
                        list.forEach { latLng ->
                            include(latLng)
                        }
                    }
                }.build()
                val cameraUpdate = CameraUpdateFactory.newLatLngBounds(bounds, 500, 500, 10)
                cameraPositionState.move(cameraUpdate)
                viewModel.submitSession()
                TrackingServices.finishServices(applicationContext)
                navToHomeScreen()
            },
            deleteSession = {
                TrackingServices.finishServices(applicationContext)
            },
            cancel = { }
        )
    }
}


