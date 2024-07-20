package com.example.habiticaagain.presentation.loginscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    state: LoginState,
    function: (UiCargo) -> Unit
) {
    LaunchedEffect(key1 = true) {
        function(UiCargo.ScreenLoad)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                MaterialTheme
                    .colorScheme.primaryContainer
            ),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = state.name,
            onValueChange = {
                function(UiCargo.Name(it))
            },
            placeholder = {Text(text = "Name")}
        )
        OutlinedTextField(
            value = state.password,
            onValueChange = {
                function(UiCargo.Password(it))
            },
            placeholder = {Text(text = "Password")}
        )
        OutlinedTextField(
            value = state.repeatedPassword,
            onValueChange = {
                function(
                    UiCargo.RepeatedPassword(it)
                )
            },
            placeholder = {Text(text = "RepeatedPassword")}
        )
        OutlinedTextField(
            value = state.email,
            onValueChange = {
                function(UiCargo.Email(it))
            },
            placeholder = {Text(text = "Email")}
        )
        Button(onClick = {   function(UiCargo.Button) }) {}

        Text(text = state.toString())
    }
}
