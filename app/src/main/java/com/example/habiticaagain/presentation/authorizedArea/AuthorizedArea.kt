package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader.HeaderViewModel

@Composable
fun AuthorizedArea(
    mainNavController: NavHostController
){
    Scaffold(
        snackbarHost = {}
    ) {
        DrawerHost(
            modifier = Modifier.padding(it),
            mainNavController =mainNavController
        )
    }
}





