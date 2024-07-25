package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun LabeledBar(
    modifier: Modifier = Modifier,
    bgColor: Color,
    barColor: Color,
    value: Double,
    maxValue: Double,
    ) {

    val animatedValue = animateFloatAsState(
        targetValue = value.toFloat(),
        animationSpec = spring(), label = "",
    ).value
    Column(
       modifier = modifier.border(
           2.dp, MaterialTheme.colorScheme.onBackground, CircleShape)
    ) {
        LinearProgressIndicator(
            progress = {
                (animatedValue /
                        java.lang.Double.max(1.0, maxValue)).toFloat()
            },
            modifier = Modifier.fillMaxSize(),
            trackColor = barColor,
            color = bgColor,
        )

    }
}
