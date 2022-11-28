package com.n7labs.trackomatic.ui.screens.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.n7labs.trackomatic.domain.states.SignInFormState
import com.n7labs.trackomatic.domain.events.SignInFormEvent
import com.n7labs.trackomatic.domain.events.ValidationFormEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch


class SignInViewModel: ViewModel() {

    private val _formState = MutableStateFlow<SignInFormState>(SignInFormState())
    private val formState = _formState.asStateFlow()

    private val validationFormEventChannel = Channel<ValidationFormEvent>()
    val validationFormEvent = validationFormEventChannel.receiveAsFlow()

    fun onEvent(event: SignInFormEvent) = when(event) {
        is SignInFormEvent.IdentificationChanged -> {
            _formState.value = formState.value.copy(identification = event.identification)
        }
        is SignInFormEvent.PasswordChanged -> {
            _formState.value = formState.value.copy(password = event.password)
        }
        is SignInFormEvent.Submit -> {
            submitData()
        }
    }

    // To sign in
    private fun submitData() {
        viewModelScope.launch {
            validationFormEventChannel.send(ValidationFormEvent.Success)
        }
    }

}