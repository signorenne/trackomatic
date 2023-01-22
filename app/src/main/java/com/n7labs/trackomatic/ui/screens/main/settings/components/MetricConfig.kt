package com.n7labs.trackomatic.ui.screens.main.settings.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.n7labs.trackomatic.domain.model.types.MetricType
import com.n7labs.trackomatic.ui.screens.main.settings.SettingsViewModel
import com.n7labs.trackomatic.ui.shared.fields.SelectOptionConfig
import com.n7labs.trackomatic.ui.shared.text.TitleText


@Composable
fun MetricConfig(
    viewModel: SettingsViewModel,
    changeMetric: (MetricType) -> Unit
) {
    val listMetrics = remember { MetricType.values().toList() }
    TitleText(text = "Other Options")
    SelectOptionConfig(textField = "Metric Options",
        selected = viewModel.settings.metrics.name,
        listItems = listMetrics,
        listNamed = listMetrics.map { it.name },
        onChange = changeMetric
    )
}