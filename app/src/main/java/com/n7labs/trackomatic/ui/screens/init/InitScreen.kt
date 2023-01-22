package com.n7labs.trackomatic.ui.screens.init

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun InitScreen(
    viewModel: InitViewModel,
    navToSignInScreen: () -> Unit,
    navToHomeScreen:() -> Unit
) {

    LaunchedEffect(Unit) {
        if (viewModel.isVerified) {
            navToHomeScreen()
        } else {
            navToSignInScreen()
        }
    }
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "TRACK-O-MATIC")
        }
    }
}