package com.example.habiticaagain.presentation.authorizedArea.inventoryitems

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.habiticaagain.presentation.Nav
import com.example.habiticaagain.presentation.authorizedArea.ItemOfMenu
import com.example.habiticaagain.presentation.authorizedArea.menuItems

@Composable
fun InventoryItems(
    modifier: Modifier=Modifier,
    navHostController: NavHostController,
    function: (ItemOfMenu) -> Unit,
    viewModel: ItemsViewModel= hiltViewModel()

){
    val scrr = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(state = scrr),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = viewModel.state.toString())
        Button(onClick = {
            function(menuItems()[7])
            navHostController.navigate(Nav.Market)
        }
        ) {}
    }
}