package com.n7labs.trackomatic.ui.screens.main.settings.components

import android.content.Context
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.*
import com.n7labs.trackomatic.domain.model.MapConfig
import com.n7labs.trackomatic.ui.screens.main.settings.SettingsViewModel

fun LatLngBounds.Builder.includeAll(points: List<LatLng>): LatLngBounds.Builder {
    points.forEach(::include)
    return this
}

@Composable
fun MapFromConfig(
    mapConfig: MapConfig,
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current,
) {
    val polyData = remember {
        listOf(
            LatLng(53.3477, -6.2597),
            LatLng(51.5008, -0.1224),
            LatLng(48.8567, 2.3508),
            LatLng(52.5166, 13.3833),
        )
    }

    val bounds = remember {
        LatLngBounds.builder().includeAll(polyData).build()
    }

    val cameraPositionState = remember {
        CameraPositionState(CameraPosition.fromLatLngZoom(bounds.center, 4.8f))
    }

    GoogleMap(
        modifier = Modifier.height(220.dp),
        cameraPositionState = cameraPositionState,
        properties = MapProperties(
            mapType =mapConfig.style,
        ),
        uiSettings = MapUiSettings(
            compassEnabled = false,
            rotationGesturesEnabled = false,
            scrollGesturesEnabled = false,
            scrollGesturesEnabledDuringRotateOrZoom = false,
            mapToolbarEnabled = false,
            myLocationButtonEnabled = false,
            zoomControlsEnabled = false,
            zoomGesturesEnabled = false,
            tiltGesturesEnabled = false,
            indoorLevelPickerEnabled = false,
        )
    ) {
        polyData?.let { Polyline(points = it, width = mapConfig.weight.value, color = Color(mapConfig.colorValue))  }
    }
}

