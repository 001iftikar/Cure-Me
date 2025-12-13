package com.example.cureme.presentation.bottom_navigation.history_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cureme.domain.model.AppointmentHistory
import com.example.cureme.utils.toPrettyDate
import java.time.Instant

@Composable
fun HistoryScreen(
    onClick: (AppointmentHistory) -> Unit
) {
    // TODO: SORT THIS LIST IN VM BY DATE
    val dummyData = listOf(
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, talk with friends take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc Y",
            disease = "Anxiety",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug B"
        ),
        AppointmentHistory(
            doctor = "Doc Z",
            disease = "Madness",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug C"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),
        AppointmentHistory(
            doctor = "Doc X",
            disease = "Depression",
            date = Instant.now().toEpochMilli(),
            prescription = "Take sleep, take Drug A"
        ),


        )
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            items(dummyData) { appo ->
                AppointmentHistory(
                    appointmentHistory = appo,
                    onClick = { onClick(appo) })
            }
        }
    }
}

@Composable
private fun AppointmentHistory(
    appointmentHistory: AppointmentHistory,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.DarkGray,
            contentColor = Color.White
        ),
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 50.dp,
            pressedElevation = 30.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = appointmentHistory.date.toPrettyDate(),
                color = Color.Green,
                fontSize = 24.sp
            )
            Text(
                text = appointmentHistory.doctor
            )
            Text(
                text = appointmentHistory.disease,
                fontStyle = FontStyle.Italic
            )
        }
    }
}

























