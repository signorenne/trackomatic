package com.n7labs.trackomatic.ui.shared.fields

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActionScope
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.n7labs.trackomatic.R
import com.n7labs.trackomatic.ui.theme.*


@Composable
fun SecretField(
    label: String = "",
    painter: Painter,
    keyboardType: KeyboardType = KeyboardType.Password,
    imeAction: ImeAction = ImeAction.Next,
    errorMessage: String? = null,
    onTextChanged: (String) -> Unit,
    onNext: (KeyboardActionScope) -> Unit,
    onDone: (KeyboardActionScope) -> Unit
) {
    var text by remember { mutableStateOf("") }
    var hidden by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp)
            .padding(horizontal = 20.dp),
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = text,
            onValueChange = {
                text = it
                onTextChanged(it)
            },
            label = { Text(text = label, color = InvisibleTextColor) },
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = imeAction
            ),
            keyboardActions = KeyboardActions(
                onDone = onDone,
                onNext = onNext
            ),
            isError = errorMessage != null,
            singleLine = true,
            leadingIcon = {
                IconButton(onClick = { text = "" }) {
                    Icon(
                        painter = painter,
                        contentDescription = "trailing_field_icon",
                        tint = PrimaryColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            visualTransformation =
                if(!hidden)
                    PasswordVisualTransformation()
                else
                    VisualTransformation.None,
            trailingIcon =  {
                IconButton(onClick = { hidden = !hidden }) {
                    if(!hidden)
                        Icon(
                            painter = painterResource(id = R.drawable.ic_eye_open),
                            contentDescription = "trailing_field_icon",
                            tint = PrimaryColor,
                            modifier = Modifier.size(24.dp)
                        )
                    else
                        Icon(
                            painter = painterResource(id = R.drawable.ic_eye_close),
                            contentDescription = "trailing_field_icon",
                            tint = PrimaryColor,
                            modifier = Modifier.size(24.dp)
                        )
                }
            },
            colors = TextFieldDefaults.outlinedTextFieldColors(
                unfocusedBorderColor = PrimaryColor,
                focusedBorderColor = SecondaryColor,
                textColor = LightTextColor,
                focusedLabelColor = PurpleColor
            )
        )
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 1.dp),
                fontSize = 10.sp,
                color = Color.Red
            )
        }
    }
}