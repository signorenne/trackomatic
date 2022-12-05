package com.n7labs.trackomatic.domain.events

sealed class HomeUIEvent {
    object SignOut: HomeUIEvent()
    object RevokeGoogleAccess: HomeUIEvent()
}