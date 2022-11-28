package com.n7labs.trackomatic.ui.shared.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.n7labs.trackomatic.ui.theme.LightTextColor
import com.n7labs.trackomatic.ui.theme.Nova
import com.n7labs.trackomatic.ui.theme.TrackOMaticTheme

@Composable
fun FormTextButton(
    onClick: () -> Unit,
    text: String
) {
    TextButton(
        onClick = onClick,
        contentPadding = PaddingValues(vertical = 0.dp),
    )
    {
        Text(
            text = text,
            color = LightTextColor,
            fontFamily = Nova,
            fontSize = 12.sp,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FormTextButtonPreview() {
    TrackOMaticTheme {
        FormTextButton({}, "SampleText")
    }
}