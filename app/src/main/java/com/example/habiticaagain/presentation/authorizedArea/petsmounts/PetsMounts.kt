package com.example.habiticaagain.presentation.authorizedArea.petsmounts

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun PetsMounts(
    vm: PetsMountsViewModel = hiltViewModel()
) {

    val state = vm.state
    LazyColumn(
        Modifier
            .fillMaxSize()

    ) {
        items(state.pets) { it.Show()
        }
    }
}