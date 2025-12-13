package com.example.cureme.presentation.bottom_navigation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.cureme.presentation.root_navigation.Route

data class BottomNavItem(
    val icon: ImageVector,
    val title: String
)

val TOP_LEVEL_DESTINATIONS = mapOf(
    Route.BottomNavigation.DashboardScreen to BottomNavItem(
        icon = Icons.Default.Dashboard,
        title = "Dashboard"
    ),
    Route.BottomNavigation.StatisticsScreen to BottomNavItem(
        icon = Icons.Default.Analytics,
        title = "Statistics"
    ),
    Route.BottomNavigation.HistoryScreen to BottomNavItem(
        icon = Icons.Default.History,
        title = "History"
    ),
    Route.BottomNavigation.ScheduleScreen to BottomNavItem(
        icon = Icons.Default.Schedule,
        title = "Schedule"
    ),
    Route.BottomNavigation.ProfileScreen to BottomNavItem(
        icon = Icons.Default.AccountCircle,
        title = "Dashboard"
    )
)