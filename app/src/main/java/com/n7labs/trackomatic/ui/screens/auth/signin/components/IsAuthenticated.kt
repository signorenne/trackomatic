package com.n7labs.trackomatic.ui.screens.auth.signin.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.n7labs.trackomatic.ui.screens.auth.signin.SignInViewModel
import com.n7labs.trackomatic.ui.screens.auth.verify.VerifyScreenRoute

@Composable
fun IsAuthenticated(
    viewModel: SignInViewModel
) {
    LaunchedEffect(Unit) {
        if (viewModel.isAuthenticated) {
            viewModel.navigateToRoute(VerifyScreenRoute.route)
        }
    }
}