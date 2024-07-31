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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.habiticaagain.presentation.Nav
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun DrawerMenu(
    drawerState: DrawerState,
    scope: CoroutineScope,
    mainController: NavHostController,
    middleController: NavHostController,
    viewModel: DraverMenuViewModel = hiltViewModel()
) {

    val selectedItem = viewModel.state

    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.secondaryContainer,
        drawerContentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        content = {
            LazyColumn {
                items(menuItems()) { item ->
                    NavigationDrawerItem(
                        label = { Text(item.name) },
                        selected = item.name == selectedItem.name,
                        onClick = {
                            viewModel.onClick(item)
                            scope.launch {
                                drawerState.close()
                                middleController.navigate(item.nav)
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


fun menuItems(): List<ItemOfMenu> = listOf(
    ItemOfMenu(
        name = "Tasks",
        nav = Nav.Tasks
    ),
    ItemOfMenu(
        name = "Settings",
        nav = Nav.Settings
    ),
    ItemOfMenu(
        name = "Notifications",
        nav = Nav.Notifications
    ),
    ItemOfMenu(
        name = "Messages",
        nav = Nav.Messages
    ),
    ItemOfMenu(
        name = "Skills",
        nav = Nav.Skills
    ),
    ItemOfMenu(
        name = "Stats",
        nav = Nav.Stats
    ),
    ItemOfMenu(
        name = "Achievements",
        nav = Nav.Achievements
    ),
    ItemOfMenu(
        name = "Market",
        nav = Nav.Market
    ),
    ItemOfMenu(
        name = "Quests",
        nav = Nav.Quests
    ),
    ItemOfMenu(
        name = "Customizations",
        nav = Nav.Customizations
    ),
    ItemOfMenu(
        name = "Seasonal Shop",
        nav = Nav.SeasonalShop
    ),
    ItemOfMenu(
        name = "Time Travelers",
        nav = Nav.TimeTravelers
    ),
    ItemOfMenu(
        name = "Customize Avatar",
        nav = Nav.CustomizeAvatar
    ),
    ItemOfMenu(
        name = "Equipment",
        nav = Nav.Equipment
    ),
    ItemOfMenu(
        name = "Items",
        nav = Nav.Items
    ),
    ItemOfMenu(
        name = "Pets & Mounts",
        nav = Nav.PetsMounts
    ),
    ItemOfMenu(
        name = "Purchase Gems",
        nav = Nav.PurchaseGems
    ),
    ItemOfMenu(
        name = "Subscription",
        nav = Nav.Subscription
    ),
    ItemOfMenu(
        name = "Party",
        nav = Nav.Party
    ),
    ItemOfMenu(
        name = "Challenges",
        nav = Nav.Challenges
    ),
    ItemOfMenu(
        name = "News",
        nav = Nav.News
    ),
    ItemOfMenu(
        name = "Support",
        nav = Nav.Support
    ),
    ItemOfMenu(
        name = "About",
        nav = Nav.About
    ),

    )

data class ItemOfMenu(
    val name: String,
    val nav: Nav
)










