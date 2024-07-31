package com.example.habiticaagain.presentation.intro.introsecond

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.habiticaagain.presentation.Nav

@Composable
fun SecondIntro(navController: NavHostController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clickable {
                navController.navigate(
                    Nav.IntroThird
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Text(text = "IntroSecond")
    }
}