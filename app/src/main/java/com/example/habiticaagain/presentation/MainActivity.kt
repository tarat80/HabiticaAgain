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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habiticaagain.presentation.authorizedArea.AuthorizedArea
import com.example.habiticaagain.presentation.authorizedArea.tasksScreen.appHeader.HeaderViewModel
import com.example.habiticaagain.presentation.loginscreen.LoginScreen
import com.example.habiticaagain.presentation.loginscreen.LoginViewModel
import com.example.habiticaagain.presentation.ui.theme.HabiticaAgainTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HabiticaAgainTheme {
                val mainViewModel by viewModels<MainViewModel>()
                val mainNavController = rememberNavController()
                val navState = mainViewModel.state
                LaunchedEffect(key1 = navState.isAuth) {
                    navState.isAuth?.let {
                        mainNavController.navigate(
                            if (it) {
                                Nav.Authorized
                            } else {
                                Nav.Login
                            }
                        )
                    }
                }
                NavHost(
                    navController = mainNavController,
                    startDestination = navState.navObject
                ) {
                    composable<Nav.IntroFirst> { FirstIntro(mainNavController) }
                    composable<Nav.IntroSecond> { SecondIntro(mainNavController) }
                    composable<Nav.IntroThird> { ThirdIntro(mainNavController) }
                    composable<Nav.Login> {
                        val loginViewModel by viewModels<LoginViewModel>()
                        val state = loginViewModel.state
                        LoginScreen(
                            state = state,
                            function = loginViewModel::onAnyClk
                        )
                    }
                    composable<Nav.Authorized> {
                        AuthorizedArea(
                            mainNavController
                        )
                    }
                }
            }
        }
    }





    @Composable
    private fun ThirdIntro(navController: NavHostController) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .clickable {
                    navController.navigate(
                        Nav.Login
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(text = "IntroThird")
        }
    }

    @Composable
    private fun SecondIntro(navController: NavHostController) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .clickable {
                    navController.navigate(
                        Nav.IntroThird
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(text = "IntroSecond")
        }
    }

    @Composable
    private fun FirstIntro(navController: NavHostController) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .clickable {
                    navController.navigate(
                        Nav.IntroSecond
                    )
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "IntroFirst")

            Button(onClick = {
                navController.navigate(Nav.Login)
            }) {
                Text(text = "Skip")
            }
        }
    }
}


