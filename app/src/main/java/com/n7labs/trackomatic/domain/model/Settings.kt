package com.n7labs.trackomatic.domain.model

import com.n7labs.trackomatic.domain.model.types.MetricType

data class Settings (
    var mapConfig: MapConfig = MapConfig(),
    var metrics: MetricType = MetricType.METERS,
    var userID: String? = null,
)