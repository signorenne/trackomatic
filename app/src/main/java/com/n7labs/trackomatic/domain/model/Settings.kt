package com.n7labs.trackomatic.domain.model

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.google.maps.android.compose.MapType
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.model.types.PolyLineWidthType

data class Settings (
    var mapType: MapType = MapType.NORMAL,
    var metrics: MetricType = MetricType.METERS,
    var polyLineColor: Int = Color.Black.toArgb(),
    var polyLineWidth: PolyLineWidthType = PolyLineWidthType.MEDIUM,
    var userID: String? = null,
)