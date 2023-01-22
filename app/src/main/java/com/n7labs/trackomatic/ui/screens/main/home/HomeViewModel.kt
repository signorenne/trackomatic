package com.n7labs.trackomatic.ui.screens.main.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.n7labs.trackomatic.data.repository.MySessionRepository
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.model.Settings
import com.n7labs.trackomatic.domain.repository.DeleteSessionResponse
import com.n7labs.trackomatic.domain.repository.SessionResponse
import com.n7labs.trackomatic.domain.repository.SettingsResponse
import com.n7labs.trackomatic.domain.usecase.setting.GetSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val sessionRepository: MySessionRepository,
    private val getSettings: GetSettings
): ViewModel() {

    var sessionsResponse by mutableStateOf<SessionResponse>(Response.Loading)
        private set

    var deleteSessionResponse by mutableStateOf<DeleteSessionResponse>(Response.Success(false))
        private set

    var settingsResponse by mutableStateOf<SettingsResponse>(Response.Loading)
        private set

    // Current values, init at default waiting for firebase data
    val settings by mutableStateOf<Settings>(Settings())

    init {
        loadSetting()
        getSessions()
    }


    // Keeps updating data on change see profile repo
    private fun loadSetting() = viewModelScope.launch {
        getSettings().collect { response ->
            settingsResponse = response
        }
    }

    private fun getSessions() = viewModelScope.launch {
        sessionRepository.getListSessionsByTimestamp().collect { response ->
            sessionsResponse = response
        }
    }

    fun deleteSession(sessionID: String) = viewModelScope.launch {
        deleteSessionResponse = Response.Loading
        deleteSessionResponse = sessionRepository.deleteSession(sessionID)
    }

}