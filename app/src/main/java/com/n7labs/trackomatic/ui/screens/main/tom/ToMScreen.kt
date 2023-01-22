package com.n7labs.trackomatic.ui.screens.main.tom

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.annotation.ExperimentalCoilApi
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.maps.android.compose.*
import com.n7labs.trackomatic.core.*
import com.n7labs.trackomatic.data.services.TrackingServices
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar

@RequiresApi(Build.VERSION_CODES.O)
@Composable
@ExperimentalCoilApi
fun ToMScreen(
    viewModel: ToMViewModel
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
                )
            ) {
                polyData?.let { Polyline(
                    points = it.last(),
                    width = viewModel.settings.polyLineWidth.value,
                    color = Color(viewModel.settings.polyLineColor)
                ) }
            }
        }
        Box(modifier = Modifier.fillMaxHeight()) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Button(onClick = {
                    TrackingServices.startServicesOrResume(applicationContext)

                }) {
                    Text(text = "Start")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    TrackingServices.finishServices(applicationContext)
                    viewModel.submitSession()
                }) {
                    Text(text = "Stop")
                }
                Text(text = lastLocation.toString())
                Text(text = timeRun.toString())
            }
        }
    }
}


