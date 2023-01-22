package com.n7labs.trackomatic.data.services

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.os.Looper
import android.util.Log
import com.google.android.gms.location.*
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class SharedLocationManager constructor(
    context: Context,
) {

    companion object {
        private const val LOCATION_UPDATE_INTERVAL = 5000L
        private const val FASTEST_LOCATION_INTERVAL = 2000L
    }

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    private val locationRequest =
        LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, LOCATION_UPDATE_INTERVAL)
            .setMinUpdateIntervalMillis(FASTEST_LOCATION_INTERVAL)
            .build()
//    private val locationRequest = LocationRequest.create().apply {
//        interval = LOCATION_UPDATE_INTERVAL
//        fastestInterval = FASTEST_LOCATION_INTERVAL
//        priority = Priority.PRIORITY_HIGH_ACCURACY
//    }

    @SuppressLint("MissingPermission")
    private val _lastLocation = callbackFlow {
        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { trySend(it.toLatLng()) }
            }
        }
        Log.d("TRACKING", "Starting location updates")

        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            callback,
            Looper.getMainLooper()
        ).addOnFailureListener { e ->
            close(e) // in case of exception, close the Flow
        }

        awaitClose {
            Log.d("TRACKING", "Stopping location updates")
            fusedLocationClient.removeLocationUpdates(callback) // clean up when Flow collection ends
        }
    }

    fun lastLocationFlow(): Flow<LatLng> {
        return _lastLocation
    }
}

private fun Location.toText(): String {
    return "lat:${this.latitude} log${this.longitude}"
}

private fun Location.toLatLng(): LatLng {
    return LatLng(this.latitude, this.longitude)
}
