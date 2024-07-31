package com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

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
        LabeledBar(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(14f)
                .clip(CircleShape),
            trackColor = Color.Yellow.copy(0.1f),
            barColor = Color.Yellow.copy(0.6f),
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
                    .fillMaxHeight(0.4f)
                    .aspectRatio(1f)
                    .clip(CircleShape)
                ,
                trackColor = Color.Red.copy(alpha = 0.3f),
                barColor = Color.Red.copy(alpha = 0.6f),
                value = state.hp,
                maxValue = state.maxHp.toDouble(),
                rotate = -90f
            )
            Column {
                Text(
                    text = state.displayName,
                    fontStyle = FontStyle.Italic,
                    fontSize = 30.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = state.rpgClass + "   lvl. "+state.level,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            LabeledBar(
                modifier = Modifier
                    .fillMaxHeight(0.4f)
                    .aspectRatio(1f)
                    .clip(CircleShape),
                trackColor = Color.Blue.copy(0.3f),
                barColor = Color.Blue.copy(0.6f),
                value = state.mana,
                maxValue = state.maxMana.toDouble(),
                rotate = -90f
            )


        }
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {
            Text(text = "gold"+state.habiticGold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(text = "green crystals"+state.greenCrystals,
                color = MaterialTheme.colorScheme.onPrimaryContainer
                )
        }
    }
}


