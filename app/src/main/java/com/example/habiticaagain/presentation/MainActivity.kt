package com.example.habiticaagain.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.habiticaagain.presentation.authorizedArea.AuthorizedArea
import com.example.habiticaagain.presentation.intro.introfirst.FirstIntro
import com.example.habiticaagain.presentation.intro.introsecond.SecondIntro
import com.example.habiticaagain.presentation.intro.introthird.ThirdIntro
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
                        AuthorizedArea(mainNavController)
                    }
                }
            }
        }
    }
}












