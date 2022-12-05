package com.n7labs.trackomatic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.Scaffold
import androidx.navigation.compose.rememberNavController
import coil.annotation.ExperimentalCoilApi
import com.n7labs.trackomatic.ui.screens.navigation.NavigationComponent
import com.n7labs.trackomatic.ui.theme.TrackOMaticTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalCoilApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            TrackOMaticTheme {
                Scaffold {
                    NavigationComponent(navController, it)
                }
            }
        }
    }
}

//@Composable
//fun MapCompose() {
//    val singapore = LatLng(1.35, 103.87)
//    val cameraPositionState = rememberCameraPositionState {
//        position = CameraPosition.fromLatLngZoom(singapore, 10f)
//    }
//    GoogleMap(
//        modifier = Modifier.fillMaxSize(),
//        cameraPositionState = cameraPositionState
//    ) {
//        Marker(
//            state = MarkerState(position = singapore),
//            title = "Singapore",
//            snippet = "Marker in Singapore"
//        )
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun MapComposePreview() {
//    TrackOMaticTheme {
//        MapCompose()
//    }
//}