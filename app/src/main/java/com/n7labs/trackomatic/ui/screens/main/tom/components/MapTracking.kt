package com.n7labs.trackomatic.ui.screens.main.tom.components

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.model.LatLng

@Composable
fun MapTracking(
    lastLocation: LatLng?,
    mapViewState: MapView,
    polyData: List<LatLng>,
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current
) {

}