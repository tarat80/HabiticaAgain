package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.DrawerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.habiticaagain.R
import com.example.habiticaagain.presentation.Nav
import com.example.habiticaagain.presentation.authorizedArea.achievements.AchievementsScreen
import com.example.habiticaagain.presentation.authorizedArea.inventoryitems.InventoryItems
import com.example.habiticaagain.presentation.authorizedArea.skills.SkillsScreen
import com.example.habiticaagain.presentation.authorizedArea.tasksScreen.TasksScreen
import com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader.HeaderViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun DrawerScreens(
    drawerState: DrawerState,
    scope: CoroutineScope,
    navController: NavHostController
) {

    val viewModel: DraverMenuViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = Nav.Tasks) {
        composable<Nav.Tasks> {
            TasksScreen()
        }
        composable<Nav.Notifications> { }
        composable<Nav.Messages> { }
        composable<Nav.Settings> { }
        composable<Nav.Skills> { SkillsScreen()}
        composable<Nav.Stats> { }
        composable<Nav.Achievements> { AchievementsScreen() }
        composable<Nav.Market> { }
        composable<Nav.Quests> { }
        composable<Nav.Customizations> { }
        composable<Nav.SeasonalShop> { }
        composable<Nav.TimeTravelers> { }
        composable<Nav.CustomizeAvatar> { }
        composable<Nav.Equipment> { }
        composable<Nav.Items> {
            InventoryItems(
                navHostController = navController,
                function = viewModel::onClick
            )
        }
        composable<Nav.PetsMounts> { }
        composable<Nav.PurchaseGems> { }
        composable<Nav.Subscription> { }
        composable<Nav.Party> { }
        composable<Nav.Challenges> { }
        composable<Nav.News> { }
        composable<Nav.Support> { }
        composable<Nav.About> { }
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { scope.launch { drawerState.open() } },
            colors = ButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                disabledContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                disabledContainerColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        ) {
            Image(
                painter = painterResource(id = R.drawable.baseline_arrow_forward_ios_24),
                contentDescription = "",
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSecondaryContainer)
            )
        }

    }
}