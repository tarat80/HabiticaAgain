package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LabeledBar(
    modifier: Modifier = Modifier,
    barColor: Color,
    trackColor: Color,
    value: Double,
    maxValue: Double,
    rotate : Float=0f
    ) {

    val animatedValue = animateFloatAsState(
        targetValue = value.toFloat(),
        animationSpec = spring(), label = "",
    ).value
    Box(
       modifier = modifier
           .border(
               2.dp, MaterialTheme.colorScheme.onPrimaryContainer, CircleShape
           ),

        contentAlignment = Alignment.Center
    ) {
        LinearProgressIndicator(
            progress = {
                (animatedValue /
                        java.lang.Double.max(1.0, maxValue)).toFloat()
            },
            modifier = Modifier.fillMaxSize() .rotate(rotate),
            trackColor = trackColor,
            color = barColor,
        )
        Text(
            text = value.toInt().toString()+"/"+maxValue.toInt().toString(),
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            fontSize = 10.sp
        )

    }


}
