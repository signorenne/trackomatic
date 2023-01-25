package com.n7labs.trackomatic.ui.screens.main.home.components

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.n7labs.trackomatic.core.*
import com.n7labs.trackomatic.domain.model.Session
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.ui.theme.ColorPalette
import com.n7labs.trackomatic.ui.theme.TextPalette

@Composable
fun SessionCard(
    session: Session,
    metricType: MetricType,
    deleteSession: () -> Unit,
) {
    Card(
        shape = MaterialTheme.shapes.small,
        backgroundColor = ColorPalette.grey1,
        modifier = Modifier
            .padding(
                start = 8.dp,
                end = 8.dp,
                top = 4.dp,
                bottom = 4.dp
            )
            .fillMaxWidth(),
        elevation = 3.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = deleteSession,
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    tint = ColorPalette.orange,
                    contentDescription = "DELETE_SESSION",
                )
            }
            Spacer(modifier = Modifier.weight(1f))
            Column {
                InfoSession(session = session, metricType = metricType)
            }

        }
    }
}



@Composable
private fun InfoSession(
    session: Session,
    metricType: MetricType,
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current
) {
    val date = remember { session.timestamp.toDateFormat() }
    val timeDay = remember { session.timestamp.toDateOnlyTime(context) }
    val timeRun = remember { session.timeRunInMillis.toFullFormatTime(false) }
    val distance = remember { session.distanceInMeters.toMeters(metricType) }
    val calories = remember { session.caloriesBurned.toCaloriesBurned(metricType) }
    val speed = remember { session.avgSpeedInMeters.toAVGSpeed(metricType) }

    Row(
        modifier = modifier
            .padding(vertical = 10.dp)
            .fillMaxWidth()
    ) {
        Column(verticalArrangement = Arrangement.SpaceAround, modifier = Modifier.fillMaxHeight()) {
            DetailsSessionText(text = "Date")
            DetailsSessionText(text = "Hour")
            DetailsSessionText(text = "Duration")
            DetailsSessionText(text = "Distance")
            DetailsSessionText(text = "Speed")
            DetailsSessionText(text = "Calories")
        }
        Spacer(modifier = Modifier.width(10.dp))
        Column(verticalArrangement = Arrangement.SpaceAround, modifier = Modifier.fillMaxHeight()) {
            DetailsSessionText(text = date)
            DetailsSessionText(text = timeDay)
            DetailsSessionText(text = timeRun)
            DetailsSessionText(text = distance)
            DetailsSessionText(text = speed)
            DetailsSessionText(text = calories)
        }
    }
}

@Composable
private fun DetailsSessionText(
    text: String,
) {
    Text(
        text = text,
        style = MaterialTheme.typography.caption,
        color = TextPalette.light,
        fontSize = 14.sp,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis
    )
}