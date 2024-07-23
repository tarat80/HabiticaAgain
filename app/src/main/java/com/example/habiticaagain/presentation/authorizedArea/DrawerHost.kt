package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun DrawerHost(
    modifier: Modifier,
    mainNavController: NavHostController
) {
    val drawerState = rememberDrawerState(DrawerValue.Closed)

    val scope = rememberCoroutineScope()

    val mediumNavController = rememberNavController()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { DrawerMenu(drawerState, scope, mediumNavController) },
        content = {
            DrawerScreens(drawerState, scope, mediumNavController)
        }
    )
}



/*
 vm: AuthorizedViewModel,
    string: String


    Column(
verticalArrangement = Arrangement.Center,
modifier = Modifier.padding(padding)
) {
    Text(text = vm.state)

    Text(text = string)

    Button(onClick = { vm.onBtnClk() }) {

    }
 */