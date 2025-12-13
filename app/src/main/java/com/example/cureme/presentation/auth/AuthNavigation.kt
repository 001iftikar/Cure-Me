package com.example.cureme.presentation.auth

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.cureme.presentation.auth.login_screen.LoginScreen
import com.example.cureme.presentation.auth.signup_screen.SignUpScreen
import com.example.cureme.presentation.root_navigation.Route

@Composable
fun AuthNavigation(
    onSignUp: () -> Unit,
    onLogIn: () -> Unit
) {
    val authBackStack = rememberNavBackStack(
        Route.Auth.SignUpScreen
    )

    NavDisplay(
        backStack = authBackStack,
        transitionSpec = {
            slideInHorizontally { it } + fadeIn() togetherWith
                    slideOutHorizontally { -it } + fadeOut()
        },
        popTransitionSpec = {
            slideInHorizontally { -it } + fadeIn() togetherWith
                    slideOutHorizontally { it } + fadeOut()
        },
        predictivePopTransitionSpec = {
            slideInHorizontally { -it } + fadeIn() togetherWith
                    slideOutHorizontally { it } + fadeOut()
        },
        entryProvider = entryProvider {
            entry<Route.Auth.SignUpScreen> {
                SignUpScreen(
                    onSignUp = onSignUp,
                    onAccountExistsClick = {
                        authBackStack.remove(Route.Auth.SignUpScreen)
                        authBackStack.add(Route.Auth.LoginScreen)
                    }
                )
            }
            entry<Route.Auth.LoginScreen> {
                LoginScreen(
                    onLogin = onLogIn,
                    onNotRegisteredClick = {
                        authBackStack.remove(Route.Auth.LoginScreen)
                        authBackStack.add(Route.Auth.SignUpScreen)
                    }
                )
            }
        }
    )
}





















