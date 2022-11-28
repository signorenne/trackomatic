package com.n7labs.trackomatic.ui.screens.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.n7labs.trackomatic.domain.usecase.*
import com.n7labs.trackomatic.domain.events.SignUpFormEvent
import com.n7labs.trackomatic.domain.events.ValidationFormEvent
import com.n7labs.trackomatic.domain.states.SignUpFormState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val validateUsername: ValidateUsername,
    private val validateEmail: ValidateEmail,
    private val validatePassword: ValidatePassword,
    private val validatePasswordCheck: ValidatePasswordCheck,
    private val validateTerms: ValidateTerms
) : ViewModel() {

    private val _formState = MutableStateFlow<SignUpFormState>(SignUpFormState())
    val formState = _formState.asStateFlow()

    private val validationFormEventChannel = Channel<ValidationFormEvent>()
    val validationFormEvent = validationFormEventChannel.receiveAsFlow()

    fun onEvent(event: SignUpFormEvent) = when(event) {
        is SignUpFormEvent.UsernameChanged -> {
            _formState.value = formState.value.copy(username = event.username)
        }
        is SignUpFormEvent.EmailChanged -> {
            _formState.value = formState.value.copy(email = event.email)
        }
        is SignUpFormEvent.PasswordChanged -> {
            _formState.value = formState.value.copy(password = event.password)
        }
        is SignUpFormEvent.PasswordCheckChanged -> {
            _formState.value = formState.value.copy(passwordCheck = event.passwordCheck)
        }
        is SignUpFormEvent.TermsChanged -> {
            _formState.value = formState.value.copy(acceptedTerms = event.acceptedTerms)
        }
        is SignUpFormEvent.Submit -> {
            submitData()
        }
    }

    private fun submitData() {
        val usernameResult = validateUsername.execute(formState.value.username)
        val emailResult = validateEmail.execute(formState.value.email)
        val passwordResult = validatePassword.execute(formState.value.password)
        val passwordCheckResult = validatePasswordCheck.execute(
            formState.value.password,
            formState.value.passwordCheck
        )
        val acceptedTermsResult = validateTerms.execute(formState.value.acceptedTerms)

        val hasError = listOf(
            emailResult,
        ).any {
            !it.isSuccessful
        }

        if(hasError) {
            _formState.value = formState.value.copy(
                usernameError = usernameResult.errorMessage,
                emailError = emailResult.errorMessage,
                passwordError = passwordResult.errorMessage,
                passwordCheckError = passwordCheckResult.errorMessage,
                acceptedTermsError = acceptedTermsResult.errorMessage,
            )
        }
        else {
            viewModelScope.launch {
                validationFormEventChannel.send(ValidationFormEvent.Success)
            }
        }
    }

}