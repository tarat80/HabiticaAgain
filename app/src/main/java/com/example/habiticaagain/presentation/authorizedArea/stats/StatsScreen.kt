package com.example.habiticaagain.presentation.authorizedArea.stats

import androidx.compose.foundation.gestures.rememberScrollableState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun StatsScreen(
statsViewModel: StatsViewModel = hiltViewModel()
) {
    val sct = rememberScrollState()
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(sct),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = statsViewModel.state)
    }
}