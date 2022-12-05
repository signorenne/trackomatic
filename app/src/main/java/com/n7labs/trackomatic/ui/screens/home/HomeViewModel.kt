package com.n7labs.trackomatic.ui.screens.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.n7labs.trackomatic.domain.events.HomeUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.domain.repository.RevokeAccessResponse
import com.n7labs.trackomatic.domain.repository.SignOutResponse
import com.n7labs.trackomatic.domain.usecase.auth.RevokeGoogleAccess
import com.n7labs.trackomatic.domain.usecase.auth.SignOut
import com.n7labs.trackomatic.ui.screens.navigation.RouteNavigator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val routeNavigator: RouteNavigator,
    private val signOut: SignOut,
    private val revokeGoogleAccess: RevokeGoogleAccess
): ViewModel(), RouteNavigator by routeNavigator {

    var signOutResponse by mutableStateOf<SignOutResponse>(Response.Success(false))
        private set
    var revokeAccessResponse by mutableStateOf<RevokeAccessResponse>(Response.Success(false))
        private set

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