package com.n7labs.trackomatic.domain.model

import com.google.firebase.firestore.GeoPoint
import com.google.maps.android.compose.MapType

data class Session(
    val avgSpeedInMeters: Double = 0.0,
    val distanceInMeters: Double = 0.0,
    val timeRunInMillis: Long = 0L,
    val caloriesBurned: Double = 0.0,
    val listPolyLine: List<GeoPoint>? = null,
    val timestamp: Long = System.currentTimeMillis(),
    val mapType: MapType = MapType.NORMAL,
    val sessionID: String? = null,
    val userID: String? = null
)