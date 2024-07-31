package com.example.habiticaagain.presentation.authorizedArea.tasksScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader.AppHeader
import com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader.HeaderViewModel

@Composable
fun TasksScreen(){
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        AppHeader(
           modifier = Modifier
               .fillMaxWidth()
               .fillMaxHeight(0.33f)
               .background(MaterialTheme.colorScheme.primaryContainer)
        )
    }
}