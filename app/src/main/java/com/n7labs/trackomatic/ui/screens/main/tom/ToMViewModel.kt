package com.n7labs.trackomatic.ui.screens.main.tom

import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.GeoPoint
import com.google.maps.android.SphericalUtil
import com.n7labs.trackomatic.domain.model.*
import com.n7labs.trackomatic.domain.repository.*
import com.n7labs.trackomatic.domain.usecase.images.InsertImage
import com.n7labs.trackomatic.domain.usecase.profile.GetProfile
import com.n7labs.trackomatic.domain.usecase.session.InsertSession
import com.n7labs.trackomatic.domain.usecase.setting.GetSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.ByteArrayOutputStream
import javax.inject.Inject


@HiltViewModel
class ToMViewModel @Inject constructor(
    private val locationRepository: TrackingRepository,
    private val getProfile: GetProfile,
    private val getSettings: GetSettings,
    private val insertSession: InsertSession,
    private val insertImage: InsertImage
): ViewModel() {

    /**
     * Responses
     */
    var insertSessionResponse by mutableStateOf<InsertSessionResponse>(Response.Success(false))
        private set
    var insertImageResponse by mutableStateOf<ImageAddResponse>(Response.Success(null))
        private set

    /**
     * Loading
     */
    private var profilesResponse by mutableStateOf<ProfileResponse>(Response.Loading)

    private val profile: UserProfile?
        get() = when(val response = profilesResponse) {
            is Response.Success -> response.data
            else -> null
        }

    var settingsResponse by mutableStateOf<SettingsResponse>(Response.Loading)
        private set

    // Current values, init at default waiting for firebase data
    val settings by mutableStateOf<Settings>(Settings())

    init {
        loadProfile()
        loadSetting()
    }

    // Keeps updating data on change see profile repo
    private fun loadProfile() = viewModelScope.launch {
        getProfile().collect { response ->
            profilesResponse = response
        }
    }

    // Keeps updating data on change see profile repo
    private fun loadSetting() = viewModelScope.launch {
        getSettings().collect { response ->
            settingsResponse = response
        }
    }

    /**
     * Tracking Flow
     */
    private var isEnableAnimation by mutableStateOf(true)

    val stateTracking = locationRepository.stateTracking.flowOn(Dispatchers.IO).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TrackingState.WAITING
    )

    val polyData = locationRepository.lastLocationSaved.flowOn(Dispatchers.IO).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )

     val lastLocation = locationRepository.lastLocation.filter { isEnableAnimation }.flowOn(Dispatchers.IO).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = null
    )

    val timeRun = locationRepository.timeTracking.flowOn(Dispatchers.IO).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = 0L
    )
    fun changeAnimation(isEnable: Boolean) {
        isEnableAnimation = isEnable
    }

    fun submitImage(bitmap: Bitmap) = viewModelScope.launch {
        insertImageResponse = Response.Loading

        val baos = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos)
        val data: ByteArray = baos.toByteArray()

        insertImageResponse = insertImage(data)
    }
    fun submitSession(uri: Uri) = viewModelScope.launch {

        insertSessionResponse = Response.Loading
        insertImageResponse = Response.Loading

        val weight = profile!!.weight
        val mapType = settings!!.mapConfig.style
        val currentTime = System.currentTimeMillis()

        val lastPolyData = polyData.value!!.first()

        var distanceInMeters = SphericalUtil.computeLength(lastPolyData)
        val avgSpeedInMS = distanceInMeters / (timeRun.value / 1000f)
        val caloriesBurned = distanceInMeters * (weight / 1000f)


        // Conversion from LatLng to Geopoint
        val geoPoints: MutableList<GeoPoint> = mutableListOf()
        lastPolyData.forEach {
            geoPoints.add(GeoPoint(it.latitude, it.longitude))
        }

        val session = Session(
            avgSpeedInMeters = if (avgSpeedInMS.isNaN()) 0.0 else avgSpeedInMS,
            distanceInMeters = if (distanceInMeters.isNaN()) 0.0 else distanceInMeters,
            timeRunInMillis = timeRun.value,
            caloriesBurned = if (caloriesBurned.isNaN()) 0.0 else caloriesBurned,
            listPolyLine = geoPoints,
            mapConfig = MapConfig(
                settings.mapConfig.style,
                settings.mapConfig.weight,
                settings.mapConfig.colorValue
            ),
            uri = uri.toString(),
            timestamp = currentTime,
        )

        Log.d("GAGA1", "VIEWM")
        Log.d("GAGA1", session.toString())

        insertSessionResponse = insertSession(session)
    }
}