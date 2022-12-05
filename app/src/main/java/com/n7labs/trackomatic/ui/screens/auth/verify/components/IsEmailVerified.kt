package com.n7labs.trackomatic.ui.screens.auth.verify.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.n7labs.trackomatic.ui.screens.auth.verify.VerifyViewModel
import com.n7labs.trackomatic.ui.screens.home.HomeRoute

@Composable
fun IsEmailVerified(
    viewModel: VerifyViewModel
) {
    LaunchedEffect(Unit) {
        if(viewModel.isVerified) {
            viewModel.navigateToRoute(HomeRoute.route)
        }
    }
}