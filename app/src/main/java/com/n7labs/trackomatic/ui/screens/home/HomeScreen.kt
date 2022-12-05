package com.n7labs.trackomatic.ui.screens.home

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.domain.events.HomeUIEvent
import com.n7labs.trackomatic.domain.model.Response
import com.n7labs.trackomatic.ui.screens.auth.signin.SignInRoute
import com.n7labs.trackomatic.ui.screens.home.components.SignOut
import com.n7labs.trackomatic.ui.screens.navigation.NavRoute
import com.n7labs.trackomatic.ui.shared.bars.ProgressBar
import com.n7labs.trackomatic.ui.shared.buttons.SubmitButton
import com.n7labs.trackomatic.ui.theme.ColorPalette
import com.n7labs.trackomatic.ui.theme.TrackOMaticTheme

object HomeRoute : NavRoute<HomeViewModel> {

    override val route = "home_route/"

    @Composable
    override fun viewModel(): HomeViewModel = hiltViewModel()

    @Composable
    @ExperimentalCoilApi
    override fun Content(viewModel: HomeViewModel) = HomeScreen(viewModel)
}

@Composable
@ExperimentalCoilApi
fun HomeScreen(
    viewModel: HomeViewModel
) {

    /**
     * Used to handle recomposition based on responses
     */

    SignOut(viewModel = viewModel)

    when(val response = viewModel.revokeAccessResponse) {
        is Response.Loading -> ProgressBar()
        is Response.Success -> {
            if(response.data == true)
                LaunchedEffect(response) {
                    viewModel.navigateToRoute(SignInRoute.route)
                }
        }
        is Response.Failure -> LaunchedEffect(Unit) {
            Log.d("AUTH", response.toString())
        }
    }

    /**
     * Beginning of composable UI
     */
    TrackOMaticTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = ColorPalette.Blue.medium
        ) {
            Box(contentAlignment = Alignment.TopCenter){
                SubmitButton(
                    onClick = { viewModel.onEvent(HomeUIEvent.SignOut) },
                    text = "Sign out"
                )
            }
            Box(contentAlignment = Alignment.BottomCenter) {
                SubmitButton(
                    onClick = { viewModel.onEvent(HomeUIEvent.RevokeGoogleAccess) },
                    text = "Revoke Google"
                )
            }

        }
    }
}