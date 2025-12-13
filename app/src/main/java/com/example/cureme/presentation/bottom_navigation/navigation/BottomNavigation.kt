package com.example.cureme.presentation.bottom_navigation.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.cureme.presentation.bottom_navigation.dashboard_screen.DashboardScreen
import com.example.cureme.presentation.bottom_navigation.history_screen.HistoryDetailsScreen
import com.example.cureme.presentation.bottom_navigation.history_screen.HistoryScreen
import com.example.cureme.presentation.bottom_navigation.profile_screen.ProfileScreen
import com.example.cureme.presentation.bottom_navigation.schedule_screen.RequestAppointmentScreen
import com.example.cureme.presentation.bottom_navigation.schedule_screen.ScheduleScreen
import com.example.cureme.presentation.root_navigation.Route
import com.example.cureme.presentation.statistics_screen.StatisticsScreen

@Composable
fun BottomNavigation() {
    val navigationState = rememberNavigationState(
        startRoute = Route.BottomNavigation.DashboardScreen,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )

    val navigator = remember {
        Navigator(state = navigationState)
    }

    Scaffold(
        bottomBar = {
            AppNavigationBar(
                selectedKey = navigationState.topLevelRoute,
                onSelectKey = { key ->
                    navigator.navigate(key)
                }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding),
            onBack = navigator::goBack,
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
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.BottomNavigation.DashboardScreen> {
                        DashboardScreen()
                    }
                    entry<Route.BottomNavigation.StatisticsScreen> {
                        StatisticsScreen()
                    }
                    entry<Route.BottomNavigation.HistoryScreen> {
                        HistoryScreen(
                            onClick = {
                                navigator.navigate(Route.BottomNavigation.HistoryDetailsScreen(
                                    it
                                ))
                            }
                        )
                    }
                    entry<Route.BottomNavigation.HistoryDetailsScreen> {
                        HistoryDetailsScreen(
                            it.appointmentHistory
                        )
                    }
                    entry<Route.BottomNavigation.ScheduleScreen> {
                        ScheduleScreen(
                            onClick = {
                                navigator.navigate(Route.BottomNavigation.RequestAppointmentScreen(it))
                            }
                        )
                    }
                    entry<Route.BottomNavigation.RequestAppointmentScreen> {
                        RequestAppointmentScreen(
                            it.appointment
                        )
                    }
                    entry<Route.BottomNavigation.ProfileScreen> {
                        ProfileScreen()
                    }
                }
            )
        )
    }


}










