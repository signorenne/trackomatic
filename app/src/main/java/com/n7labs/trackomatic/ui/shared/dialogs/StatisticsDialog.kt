package com.n7labs.trackomatic.ui.shared.dialogs

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.github.skydoves.colorpicker.compose.rememberColorPickerController
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import com.n7labs.trackomatic.core.*
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.model.types.PolyLineWidthType

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun DialogStatistics(
    hiddenDialog: () -> Unit,
    deleteSession: (id: String, uri: String) -> Unit,
    session: Session,
    metricType: MetricType,
    modifier: Modifier = Modifier,
) {
    val controller = rememberColorPickerController()
    controller.setWheelColor(Color.DarkGray)

    Dialog(
        properties = DialogProperties(usePlatformDefaultWidth = false),
        onDismissRequest = hiddenDialog,
    ){
        Surface(modifier = Modifier.fillMaxSize()) {
            Column {
                Column(modifier = Modifier.fillMaxWidth().fillMaxHeight(.5f)) {
                    GMap(
                        mapType = session.mapConfig.style,
                        polyData = session.listPolyLine!!.toLatLng(),
                        polyLineWidth = session.mapConfig.weight,
                        polyLineColor = Color(session.mapConfig.colorValue)
                    )
                }
                Column(modifier = Modifier.fillMaxSize()) {
                    TitleStatistics(
                        fontSizeTitle = 20.sp,
                    )
                    InfoSession(
                        session = session,
                        modifier = Modifier.padding(10.dp),
                        metricType = metricType,
                        fontSize = 15.sp
                    )
                    Row(
                        modifier = Modifier.padding(all = 8.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Button(
                            onClick = {
                                Log.d("GAGA1", "H1")
                                Log.d("GAGA1", session.sessionID!!)
                                Log.d("GAGA1", session.toString())
                                deleteSession(session.sessionID!!, session.uri!!)
                                Log.d("GAGA1", "H2")
                                hiddenDialog()
                            }
                        ) {
                            Text(text = "Delete")
                        }
                        OutlinedButton(
                            onClick = {
                                hiddenDialog()
                            }
                        ) {
                            Text(text = "Quit")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GMap(
    mapType: MapType,
    polyData: List<LatLng>,
    polyLineWidth: PolyLineWidthType,
    polyLineColor: Color
) {
    val cameraPositionState = rememberCameraPositionState {}
//    LaunchedEffect(Unit) {
//        cameraPositionState.animate(CameraUpdateFactory.newLatLngZoom(lastLocation!!, 17.5f))
//    }

    GoogleMap(
        modifier = Modifier.fillMaxSize(),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(
            isMyLocationEnabled = true,
            mapType = mapType,
        )
    ) {
        Polyline(
            points = polyData,
            width = polyLineWidth.value,
            color = polyLineColor
        )
    }
}

@Composable
fun TitleStatistics(
    fontSizeTitle: TextUnit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(5.dp),
            text = "Statistics",
            style = MaterialTheme.typography.h5.copy(fontSize = fontSizeTitle)
        )
    }
}

@Composable
private fun InfoSession(
    session: Session,
    fontSize: TextUnit,
    metricType: MetricType,
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current
) {
    val date = remember { session.timestamp.toDateFormat() }
    val timeDay = remember { session.timestamp.toDateOnlyTime(context) }
    val speed = remember { session.avgSpeedInMeters.toAVGSpeed(metricType) }
    val distance = remember { session.distanceInMeters.toMeters(metricType) }
    val calories = remember { session.caloriesBurned.toCaloriesBurned(metricType) }
    val timeRun = remember { session.timeRunInMillis.toFullFormatTime(true) }

    Column(modifier = modifier.verticalScroll(rememberScrollState())) {
        TitleAndInfo("Date", date, fontSize)
        TitleAndInfo("Hour", timeDay, fontSize)
        TitleAndInfo("Duration", timeRun, fontSize)
        TitleAndInfo("Distance", distance, fontSize)
        TitleAndInfo("AVG speed", speed, fontSize)
        TitleAndInfo("Calories", calories, fontSize)
    }

}

@Composable
private fun TitleAndInfo(
    info: String,
    title: String,
    fontSize: TextUnit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = info,
            style = MaterialTheme.typography.body1.copy(fontSize = fontSize),
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.body1.copy(fontSize = fontSize),
        )
    }
}