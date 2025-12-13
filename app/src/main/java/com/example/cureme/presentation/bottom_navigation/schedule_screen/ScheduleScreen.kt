package com.example.cureme.presentation.bottom_navigation.schedule_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cureme.data.model.AppointmentDto
import com.example.cureme.domain.model.Appointment
import com.example.cureme.mapper.toAppointment
import com.example.cureme.utils.toReadableTime
import java.time.Instant

@Composable
fun ScheduleScreen(
    onClick: (Appointment) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(horizontal = 12.dp)
        ) {
            // TODO: REPLACE WITH REAL DATA
            items(dummyAppointments) { appo ->
                AvailableAppointment(
                    appointment = appo.toAppointment(),
                    onClick = {
                        onClick(it)
                    }
                )
            }
        }
    }
}

@Composable
private fun AvailableAppointment(
    appointment: Appointment,
    onClick: (Appointment) -> Unit
) {
    ElevatedCard(
        modifier = Modifier.padding(6.dp),
        onClick = { onClick(appointment) },
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.DarkGray
        )
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(
                space = 4.dp,
                alignment = Alignment.CenterVertically
            )
        ) {
            Text(
                text = appointment.start.toReadableTime(),
                color = Color.Green,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "to",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = appointment.end.toReadableTime(),
                color = Color.Green,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

private val dummyAppointments = listOf(
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Micheal",
        isBooked = false,
        illness = "Anxiety"
    ),
    AppointmentDto(
        start = 1765180200000,
        end = Instant.now().toEpochMilli(),
        appointedBy = "Adam",
        isBooked = true,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = null,
        isBooked = true,
        illness = "Depression, Anxiety"
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = null,
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = null,
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    ),
    AppointmentDto(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointedBy = "Joe",
        isBooked = false,
        illness = null
    )
)
    .filter { it.appointedBy == null }
    .sortedBy { it.start }





















