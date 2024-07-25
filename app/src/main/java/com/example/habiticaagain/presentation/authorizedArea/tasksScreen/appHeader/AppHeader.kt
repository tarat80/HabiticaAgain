package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AppHeader(
    modifier: Modifier = Modifier,
    headerViewModel: HeaderViewModel = hiltViewModel(),
) {
    val state = headerViewModel.state
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(
            modifier = Modifier.height(20.dp)
        )
        //  Text(text =headerViewModel.state.toString())
        LabeledBar(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(14f)
                .clip(CircleShape),
            barColor = MaterialTheme.colorScheme.secondaryContainer,
            bgColor = Color.Yellow.copy(0.5f),
            value = state.exp,
            maxValue = state.maxExp.toDouble()
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.9f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            LabeledBar(
                modifier = Modifier
                    .fillMaxHeight(0.5f)
                    .aspectRatio(1f)
                    .rotate(-90f)
                    .clip(CircleShape),
                barColor = MaterialTheme.colorScheme.secondaryContainer,
                bgColor = Color.Red.copy(alpha = 0.5f),
                value = state.hp,
                maxValue = state.maxHp.toDouble(),
            )
            LabeledBar(
                modifier = Modifier
                    .fillMaxHeight(0.5f)
                    .aspectRatio(1f)
                    .rotate(-90f)
                    .clip(CircleShape),
                barColor = MaterialTheme.colorScheme.secondaryContainer,
                bgColor = Color.Blue.copy(0.5f),
                value = state.mana,
                maxValue = state.maxMana.toDouble(),
            )


        }
        Button(onClick = { headerViewModel.onClk() }) {}
    }
}


