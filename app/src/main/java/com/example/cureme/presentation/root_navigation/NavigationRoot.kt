package com.example.cureme.presentation.root_navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.cureme.presentation.auth.AuthNavigation
import com.example.cureme.presentation.bottom_navigation.navigation.BottomNavigation

@Composable
fun NavigationRoot() {
    val rootBackStack = rememberNavBackStack(
        Route.Auth // TODO: MAKE IT DYNAMIC BASED ON WHETHER USER IS LOGGED IN OR NOT
    )
    NavDisplay(
        backStack = rootBackStack,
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
            entry<Route.Auth> {
                AuthNavigation(
                    onSignUp = {
                        rootBackStack.remove(Route.Auth)
                        rootBackStack.add(Route.BottomNavigation)
                    },
                    onLogIn = {
                        rootBackStack.remove(Route.Auth)
                        rootBackStack.add(Route.BottomNavigation)
                    }
                )
            }
            entry<Route.BottomNavigation> {
                BottomNavigation()
            }
        }
    )
}






















