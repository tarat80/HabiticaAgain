package com.example.habiticaagain.presentation.authorizedArea.inventoryitems

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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

@Composable
fun InventoryItems(
    modifier: Modifier=Modifier,
    navHostController: NavHostController,
    functionApplyNavState: (Nav) -> Unit,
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
            functionApplyNavState(Nav.Market)
            navHostController.navigate(Nav.Market)
        }
        ) {}
    }
}