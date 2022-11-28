package com.n7labs.trackomatic.ui.screens.signup

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.domain.events.SignUpFormEvent
import com.n7labs.trackomatic.domain.events.ValidationFormEvent
import com.n7labs.trackomatic.ui.shared.buttons.FormButton
import com.n7labs.trackomatic.ui.shared.buttons.FormTextButton
import com.n7labs.trackomatic.ui.shared.fields.PlainField
import com.n7labs.trackomatic.ui.shared.fields.SecretField
import com.n7labs.trackomatic.ui.shared.images.BackgroundImage
import com.n7labs.trackomatic.ui.theme.*

@Composable
fun SignUpScreen() {

    val viewModel = viewModel<SignUpViewModel>()
    val context = LocalContext.current
    val localFocus = LocalFocusManager.current

    TrackOMaticTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = PrimaryColor
        ) {
            LaunchedEffect(key1 = context) {
                viewModel.validationFormEvent.collect { event ->
                    when(event) {
                        is ValidationFormEvent.Success -> {
                            Toast.makeText(
                                context,
                                "Signup Successful",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
            BackgroundImage(
                id = R.drawable.signup_illustration,
                modifier = Modifier.size(300.dp),
                contentScale = ContentScale.Crop,
                contentDescription = "signup_illustration"
            )
            Box (
                contentAlignment = Alignment.BottomCenter
            ) {
                SignUpFormSection(viewModel, localFocus)
            }
        }
    }
}

@Composable
fun SignUpFormSection(
    viewModel: SignUpViewModel,
    localFocus: FocusManager
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp),
        backgroundColor = Color.White,
        elevation = 0.dp,
        shape = LoginBottomBoxShape.medium
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "CREATE YOUR ACCOUNT",
                color = LightTextColor,
                fontFamily = Nova,
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 16.dp)
            )
            PlainField(
                label = "Username",
                painter = painterResource(id = R.drawable.ic_user),
                onTextChanged = {
                    viewModel.onEvent(SignUpFormEvent.UsernameChanged(it))
                },
                keyboardType = KeyboardType.Text,
                errorMessage = viewModel.formState.collectAsState().value.usernameError,
                onNext = {
                    localFocus.moveFocus(FocusDirection.Down)
                },
                onDone = {
                    // localFocus.clearFocus()
                }
            )
            PlainField(
                label = "Email",
                painter = painterResource(id = R.drawable.ic_email),
                onTextChanged = {
                    viewModel.onEvent(SignUpFormEvent.UsernameChanged(it))
                },
                keyboardType = KeyboardType.Text,
                errorMessage = viewModel.formState.collectAsState().value.emailError,
                onNext = {
                    localFocus.moveFocus(FocusDirection.Down)
                },
                onDone = {
                    // localFocus.clearFocus()
                }
            )
            SecretField(
                label = "Password",
                painter = painterResource(id = R.drawable.ic_lock),
                onTextChanged = {
                    viewModel.onEvent(SignUpFormEvent.PasswordChanged(it))
                },
                keyboardType = KeyboardType.Password,
                errorMessage = viewModel.formState.collectAsState().value.passwordError,
                onNext = {
                    localFocus.moveFocus(FocusDirection.Down)
                },
                onDone = {
                    // localFocus.clearFocus()
                }
            )
            SecretField(
                label = "Password Check",
                painter = painterResource(id = R.drawable.ic_lock),
                onTextChanged = {
                    viewModel.onEvent(SignUpFormEvent.PasswordCheckChanged(it))
                },
                keyboardType = KeyboardType.Password,
                errorMessage = viewModel.formState.collectAsState().value.passwordCheckError,
                onNext = {
                    // localFocus.moveFocus(FocusDirection.Down)
                },
                onDone = {
                    localFocus.clearFocus()
                }
            )
            FormButton(
                onClick = { viewModel.onEvent(SignUpFormEvent.Submit) },
                text = "Sign Up"
            )
            FormTextButton(
                onClick = {},
                text = "Already have a profile? Sign In!",
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview() {
    TrackOMaticTheme {
        SignUpScreen()
    }
}