package com.n7labs.trackomatic.core

import android.Manifest
import android.app.Activity
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.PackageManager
import android.os.Build
import android.text.format.DateFormat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.google.android.gms.maps.model.LatLng
import com.google.firebase.firestore.GeoPoint
import com.n7labs.trackomatic.domain.model.types.MetricType
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit
import kotlin.collections.List

/**
 * Checks if we have all permission needed for Location
 */
fun Context.hasLocationPermission(): Boolean {
    return ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED &&
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
}

/**
 * Find the activity
 */
fun Context.findActivity(): Activity {
    var context = this
    while(context is ContextWrapper) {
        if (context is Activity)
            return context
        else
            context = context.baseContext
    }
    throw IllegalStateException("no activity")
}

fun Context.getNotifyManager(): NotificationManager {
    return  getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
}

val Context.correctFlag:Int get() {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
    } else {
        PendingIntent.FLAG_UPDATE_CURRENT
    }
}


fun Long.toDateOnlyTime(context: Context): String {
    val base = "hh:mm"
    val newPattern = if (DateFormat.is24HourFormat(context)) base else "$base a"
    val sdf = SimpleDateFormat(newPattern, Locale.getDefault())
    return sdf.format(this)
}

fun Long.toDateFormat(): String {
    val base = "dd/MM/yyyy"
    val sdf = SimpleDateFormat(base, Locale.getDefault())
    return sdf.format(this)
}

fun Double.toMeters(metricType: MetricType, precision: Int = 2) =
    when (metricType) {
        MetricType.METERS -> "%.${precision}f m".format(this)
        MetricType.KILOS -> "%.${precision}f km".format(this / 1000f)
    }


fun Double.toAVGSpeed(metricType: MetricType, precision: Int = 2): String =
    when (metricType) {
        MetricType.METERS -> "%.${precision}f m/s".format(this)
        MetricType.KILOS -> "%.${precision}f km/h".format(this * 3.6)
    }


fun Double.toCaloriesBurned(metricType: MetricType, precision: Int = 2): String =
    when (metricType) {
        MetricType.METERS -> "%.${precision}f cal".format(this)
        MetricType.KILOS -> "%.${precision}f kcal".format(this / 1000)
    }

fun Long.toFullFormatTime(includeMillis: Boolean): String {
    var milliseconds = this
    val hours = TimeUnit.MILLISECONDS.toHours(milliseconds)
    milliseconds -= TimeUnit.HOURS.toMillis(hours)
    val minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds)
    milliseconds -= TimeUnit.MINUTES.toMillis(minutes)
    val seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds)
    if (!includeMillis) {
        return "${if (hours < 10) "0" else ""}$hours:" +
                "${if (minutes < 10) "0" else ""}$minutes:" +
                "${if (seconds < 10) "0" else ""}$seconds"
    }
    milliseconds -= TimeUnit.SECONDS.toMillis(seconds)
    milliseconds /= 10
    return "${if (hours < 10) "0" else ""}$hours:" +
            "${if (minutes < 10) "0" else ""}$minutes:" +
            "${if (seconds < 10) "0" else ""}$seconds:" +
            "${if (milliseconds < 10) "0" else ""}$milliseconds"
}

//get fields actions and remove all using empty array
fun NotificationCompat.Builder.clearActionsNotification() {
    javaClass.getDeclaredField("mActions").apply {
        isAccessible = true
        set(this@clearActionsNotification, ArrayList<NotificationCompat.Action>())
    }
}
fun List<GeoPoint>.toLatLng(): List<LatLng> {
    val mutableList = mutableListOf<LatLng>()
    this.forEach {
        mutableList.add(LatLng(it.latitude, it.longitude))
    }
    return mutableList
}