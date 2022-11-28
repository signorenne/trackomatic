package com.n7labs.trackomatic.ui.screens.signin

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.domain.events.SignInFormEvent
import com.n7labs.trackomatic.domain.events.ValidationFormEvent
import com.n7labs.trackomatic.ui.shared.fields.PlainField
import com.n7labs.trackomatic.ui.shared.fields.SecretField
import com.n7labs.trackomatic.ui.shared.buttons.FormButton
import com.n7labs.trackomatic.ui.shared.buttons.FormTextButton
import com.n7labs.trackomatic.ui.shared.buttons.GoogleButton
import com.n7labs.trackomatic.ui.shared.images.BackgroundImage
import com.n7labs.trackomatic.ui.theme.*

@Composable
fun SignInScreen() {

    val viewModel = viewModel<SignInViewModel>()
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
                                "Credentials Verified Succesfully!",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
            BackgroundImage(
                id = R.drawable.login_illustration_2,
                contentDescription = "signin_illustration"
            )
            SignInSection(viewModel, localFocus)
        }
    }
}

@Composable
fun SignInSection(
    viewModel: SignInViewModel,
    localFocus: FocusManager
) {
    Box (
        contentAlignment = Alignment.BottomCenter
    )
    {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Welcome to Track-O-Matic",
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                style = TextStyle(
                    fontSize = 50.sp,
                    shadow = Shadow(
                        color = Color.Black,
                        offset = Offset(3.0f, 3.0f),
                        blurRadius = 5f
                    )
                ),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontFamily = Nova,
            )
            GoogleButton(
                onClick = { /*TODO*/ }
            )
            SignInFormSection(viewModel, localFocus)
        }
    }
}

@Composable
fun SignInFormSection(
    viewModel: SignInViewModel,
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
                text = "Login with email",
                color = LightTextColor,
                fontFamily = Nova,
                fontSize = 20.sp,
                modifier = Modifier.padding(top = 16.dp)
            )
            PlainField(
                label = "Username or Email",
                painter = painterResource(id = R.drawable.ic_email),
                onTextChanged = {
                    viewModel.onEvent(SignInFormEvent.IdentificationChanged(it))
                },
                keyboardType = KeyboardType.Email,
                // isError = false, not needed here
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
                    viewModel.onEvent(SignInFormEvent.PasswordChanged(it))
                },
                keyboardType = KeyboardType.Password,
                // isError = false, not needed here
                onNext = {
                    // localFocus.moveFocus(FocusDirection.Down)
                },
                onDone = {
                    localFocus.clearFocus()
                }
            )
            FormButton(
                onClick = { viewModel.onEvent(SignInFormEvent.Submit) },
                text = "Sign In"
            )
            Row() {
                FormTextButton(
                    onClick = { /*TODO*/ },
                    text = "Forgot Password?",
                )
                Spacer(modifier = Modifier.width(30.dp))
                FormTextButton(
                    onClick = { /*TODO*/ },
                    text = "Don't have an account?",
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignInScreenPreview() {
    TrackOMaticTheme {
        SignInScreen()
    }
}