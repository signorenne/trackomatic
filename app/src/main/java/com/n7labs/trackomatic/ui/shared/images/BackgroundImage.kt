package com.n7labs.trackomatic.ui.shared.images

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

@Composable
fun BackgroundImage(
    @DrawableRes id: Int,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit,
    contentDescription: String
) {
    Box (contentAlignment = Alignment.TopCenter)
    {
        Image(
            modifier = modifier.fillMaxWidth(),
            painter = painterResource(id = id),
            contentScale = contentScale,
            contentDescription = contentDescription
        )
    }
}