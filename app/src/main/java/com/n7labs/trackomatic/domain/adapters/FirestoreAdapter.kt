package com.n7labs.trackomatic.domain.adapters

import com.n7labs.trackomatic.core.Constants
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.model.Settings
import com.n7labs.trackomatic.domain.model.UserProfile

class FirestoreAdapter {

    operator fun invoke(session:Session, sessionID: String, userID: String) = hashMapOf(
        Constants.CALORIES_FIELD to session.caloriesBurned,
        Constants.TIMESTAMP_FIELD to session.timestamp,
        Constants.DISTANCE_FIELD to session.distanceInMeters,
        Constants.TIME_FIELD to session.timeRunInMillis,
        Constants.SPEED_FIELD to session.avgSpeedInMeters,
        Constants.POLYLINES_FIELD to session.listPolyLine,
        Constants.SESSION_ID to sessionID,
        Constants.USERID_FIELD to userID,
    )

    operator fun invoke(setting: Settings, userID: String) = hashMapOf(
        Constants.MAP_STYLE_FIELD to setting.mapType,
        Constants.METRICS_FIELD to setting.metrics,
        Constants.POLYLINE_COLOR_FIELD to setting.polyLineColor,
        Constants.POLYLINE_WIDTH_FIELD to setting.polyLineWidth,
        Constants.USERID_FIELD to userID,
    )

    operator fun invoke(profile: UserProfile, userID: String) = hashMapOf(
        Constants.AGE_FIELD to profile.age,
        Constants.GENDER_FIELD to profile.gender,
        Constants.HEIGHT_FIELD to profile.height,
        Constants.WEIGHT_FIELD to profile.weight,
        Constants.USERID_FIELD to userID,
    )

}