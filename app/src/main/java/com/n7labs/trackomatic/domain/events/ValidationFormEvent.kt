package com.n7labs.trackomatic.domain.events

sealed class ValidationFormEvent {
    object Success: ValidationFormEvent()
}