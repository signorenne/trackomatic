package com.n7labs.trackomatic.ui.screens.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.ui.screens.auth.restore.RestoreScreenRoute
import com.n7labs.trackomatic.ui.screens.home.HomeRoute
import com.n7labs.trackomatic.ui.screens.auth.signin.SignInRoute
import com.n7labs.trackomatic.ui.screens.auth.signup.SignUpRoute
import com.n7labs.trackomatic.ui.screens.auth.verify.VerifyScreenRoute

@Composable
@ExperimentalCoilApi
fun NavigationComponent(navHostController: NavHostController, paddingValues: PaddingValues) {
    NavHost(
        navController = navHostController,
        startDestination = SignInRoute.route,
        modifier = Modifier.padding(paddingValues)
    ) {
        SignInRoute.composable(this, navHostController)
        SignUpRoute.composable(this, navHostController)
        HomeRoute.composable(this, navHostController)
        RestoreScreenRoute.composable(this, navHostController)
        VerifyScreenRoute.composable(this, navHostController)
    }
}