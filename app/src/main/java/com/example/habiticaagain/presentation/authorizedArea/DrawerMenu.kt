package com.example.habiticaagain.presentation.authorizedArea

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DrawerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.habiticaagain.R
import com.example.habiticaagain.presentation.Nav
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun DrawerMenu(
    drawerState: DrawerState,
    scope: CoroutineScope,
    mainController: NavHostController,
    middleController: NavHostController,
    viewModel: DrawerMenuViewModel = hiltViewModel()
) {

    val selectedItem = viewModel.state

    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.secondaryContainer,
        drawerContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        content = {
            LazyColumn() {
               items(menuItems) { it ->
                   NavigationDrawerItem(
                        label = { Text(stringResource(it.name)) },
                        selected =  it.nav == selectedItem ,
                        onClick = {
                            viewModel.onClick(it.nav)
                            scope.launch {
                                drawerState.close()
                                if (it.description != "Exit")middleController.navigate(it.nav)
                                  else   mainController.navigate(it.nav)
                            }

                        },
                        colors = NavigationDrawerItemDefaults.colors(
                            unselectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            unselectedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            selectedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                            selectedTextColor = MaterialTheme.colorScheme.onTertiaryContainer,
                        ),
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    )
}




private val menuItems  = listOf(
     ItemOfMenu(
        nav = Nav.Tasks,
        name = R.string.tasks,
        description = "Nav.Tasks"
    ),
    ItemOfMenu(
        nav = Nav.Settings,
        name = R.string.settings,
        description = "Nav.Settings"
    ),
    ItemOfMenu(
        nav = Nav.Notifications,
        name = R.string.notifications,
        description = "Nav.Notifications"
    ),
    ItemOfMenu(
        nav = Nav.Messages,
        name = R.string.messages,
        description = "Nav.Messages"
    ),
    ItemOfMenu(
        nav = Nav.Skills,
        name = R.string.skills,
        description = "Nav.Skills"
    ),
    ItemOfMenu(
        nav = Nav.Stats,
        name = R.string.stats,
        description = "Nav.Stats"
    ),
    ItemOfMenu(
        nav = Nav.Achievements,
        name = R.string.achievements,
        description = "Nav.Achievements"
    ),
    ItemOfMenu(
        nav = Nav.Market,
        name = R.string.market,
        description = "Nav.Market"
    ),
    ItemOfMenu(
        nav = Nav.Quests,
        name = R.string.quests,
        description = "Nav.Quests"
    ),
    ItemOfMenu(
        nav = Nav.Customizations,
        name = R.string.customizations,
        description = "Nav.Customizations"
    ),
    ItemOfMenu(
        nav = Nav.SeasonalShop,
        name = R.string.seasonalShop,
        description = "Nav.SeasonalShop"
    ),
    ItemOfMenu(
        nav = Nav.TimeTravelers,
        name = R.string.timeTravelers,
        description = "Nav.TimeTravelers"
    ),
    ItemOfMenu(
        nav = Nav.CustomizeAvatar,
        name = R.string.customizeAvatar,
        description = "Nav.CustomizeAvatar"
    ),
    ItemOfMenu(
        nav = Nav.Equipment,
        name = R.string.equipment,
        description = "Nav.Equipment"
    ),
    ItemOfMenu(
        nav = Nav.Items,
        name = R.string.items,
        description = "Nav.Items"
    ),
    ItemOfMenu(
        nav = Nav.PetsMounts,
        name = R.string.petsMounts,
        description = "Nav.PetsMounts"
    ),
    ItemOfMenu(
        nav = Nav.PurchaseGems,
        name = R.string.purchaseGems,
        description = "Nav.PurchaseGems"
    ),
    ItemOfMenu(
        nav = Nav.Subscription,
        name = R.string.subscription,
        description = "Nav.Subscription"
    ),
    ItemOfMenu(
        nav = Nav.Party,
        name = R.string.party,
        description = "Nav.Party"
    ),
    ItemOfMenu(
        nav = Nav.Challenges,
        name = R.string.challenges,
        description = "Nav.Challenges"
    ),
    ItemOfMenu(
        nav = Nav.News,
        name = R.string.news,
        description = "Nav.News"
    ),
    ItemOfMenu(
        nav = Nav.Support,
        name = R.string.support,
        description = "Nav.Support"
    ),
    ItemOfMenu(
        nav = Nav.About,
        name = R.string.about,
        description = "Nav.About"
        ),
    ItemOfMenu(
        nav = Nav.Login,
        name = R.string.exit,
        description = "Exit"
    ),

    )

data class ItemOfMenu(
    val nav : Nav,
    val name: Int,
    val description: String
)










