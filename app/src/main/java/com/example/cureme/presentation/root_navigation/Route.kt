package com.example.cureme.presentation.root_navigation

import androidx.navigation3.runtime.NavKey
import com.example.cureme.domain.model.Appointment
import com.example.cureme.domain.model.AppointmentHistory
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object Auth : Route {
        @Serializable
        data object SignUpScreen : Route

        @Serializable
        data object LoginScreen : Route
    }
    @Serializable
    data object BottomNavigation : Route {
        @Serializable
        data object DashboardScreen : Route
        @Serializable
        data object StatisticsScreen : Route
        @Serializable
        data object HistoryScreen : Route
        @Serializable
        data class HistoryDetailsScreen(val appointmentHistory: AppointmentHistory) : Route
        @Serializable
        data object ScheduleScreen : Route
        @Serializable
        data class RequestAppointmentScreen(val appointment: Appointment) : Route
        @Serializable
        data object ProfileScreen : Route
    }
}






















