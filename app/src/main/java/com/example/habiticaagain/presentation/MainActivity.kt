package com.example.habiticaagain.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habiticaagain.presentation.loginscreen.LoginScreen
import com.example.habiticaagain.presentation.loginscreen.LoginViewModel
import com.example.habiticaagain.presentation.ui.theme.HabiticaAgainTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.serialization.Serializable

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabiticaAgainTheme {
                val navController = rememberNavController()
                val mainViewModel by viewModels<MainViewModel>()
                val navState = mainViewModel.state
                LaunchedEffect(key1 = navState.isAuth) {
                    if (navState.isAuth) {
                        navController.navigate(
                            NavigationObjects.Main
                        )
                    } else {
                        navController.navigate(
                            NavigationObjects.Login
                        )
                    }
                }
                NavHost(
                    navController = navController,
                    startDestination = navState.navigObject
                ) {
                    composable<NavigationObjects.IntroFirst> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .clickable {
                                    navController.navigate(
                                        NavigationObjects.IntroSecond
                                    )
                                },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(text = "IntroFirst")

                            Button(onClick = {
                                navController.navigate(NavigationObjects.Login)
                            }) {
                                Text(text = "Skip")
                            }
                        }
                    }
                    composable<NavigationObjects.IntroSecond> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .clickable {
                                    navController.navigate(
                                        NavigationObjects.IntroThird
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "IntroSecond")
                        }
                    }
                    composable<NavigationObjects.IntroThird> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .clickable {
                                    navController.navigate(
                                        NavigationObjects.Login
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "IntroThird")
                        }
                    }
                    composable<NavigationObjects.Login> {
                        val loginViewModel by viewModels<LoginViewModel>()
                        val state = loginViewModel.state

                        LoginScreen(
                            state = state,
                            function = loginViewModel::onAnyClk
                        )
                    }
                    composable<NavigationObjects.Main> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "Main")
                        }
                    }
                }
            }
        }
    }
}

interface NavigationObjects {

    @Serializable
    object IntroFirst : NavigationObjects

    @Serializable
    object IntroSecond : NavigationObjects

    @Serializable
    object IntroThird : NavigationObjects

    @Serializable
    object Login : NavigationObjects

    @Serializable
    object Main : NavigationObjects
}
