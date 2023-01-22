package com.n7labs.trackomatic.ui.screens.main.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.maps.android.compose.MapType
import com.n7labs.trackomatic.domain.events.HomeUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Settings
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.domain.model.types.PolyLineWidthType
import com.n7labs.trackomatic.domain.repository.RevokeAccessResponse
import com.n7labs.trackomatic.domain.repository.SettingsResponse
import com.n7labs.trackomatic.domain.repository.SignOutResponse
import com.n7labs.trackomatic.domain.usecase.auth.RevokeGoogleAccess
import com.n7labs.trackomatic.domain.usecase.auth.SignOut
import com.n7labs.trackomatic.domain.usecase.setting.GetSettings
import com.n7labs.trackomatic.domain.usecase.setting.SaveSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val signOut: SignOut,
    private val revokeGoogleAccess: RevokeGoogleAccess,
    private val saveSettings: SaveSettings,
    private val getSettings: GetSettings
): ViewModel() {

    var signOutResponse by mutableStateOf<SignOutResponse>(Response.Success(false))
        private set
    var revokeAccessResponse by mutableStateOf<RevokeAccessResponse>(Response.Success(false))
        private set
    var settingsResponse by mutableStateOf<SettingsResponse>(Response.Loading)
        private set

    // Current values, init at default waiting for firebase data
    val settings by mutableStateOf<Settings>(Settings())

    fun changeMetrics(metricType: MetricType) {
        settings.metrics = metricType
        updateSettings(settings)
    }

    fun changeWeight(polyLineWidthType: PolyLineWidthType) {
        settings.polyLineWidth = polyLineWidthType
        updateSettings(settings)
    }

    fun changeMapType(mapType: MapType) {
        settings.mapType = mapType
        updateSettings(settings)
    }

    fun changeColorMap(color: Color) {
        settings.polyLineColor = color.toArgb()
        updateSettings(settings)
    }

    private fun updateSettings(settings: Settings) = viewModelScope.launch {
        saveSettings(settings)
    }

    init {
        loadSetting()
    }

    // Keeps updating data on change see profile repo
    private fun loadSetting() = viewModelScope.launch {
        getSettings().collect { response ->
            settingsResponse = response
        }
    }

    fun onEvent(event: HomeUIEvent) = when(event) {
        HomeUIEvent.RevokeGoogleAccess -> revokeAccess()
        HomeUIEvent.SignOut -> optOut()
    }

    private fun optOut() = viewModelScope.launch {
        signOutResponse = Response.Loading
        signOutResponse = signOut()
    }

    private fun revokeAccess() = viewModelScope.launch {
        revokeAccessResponse = Response.Loading
        revokeAccessResponse = revokeGoogleAccess()
    }
}