package com.example.cureme.presentation.bottom_navigation.history_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cureme.domain.model.AppointmentHistory
import com.example.cureme.utils.toPrettyDate

@Composable
fun HistoryDetailsScreen(appo: AppointmentHistory) {
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "Treated on: ${appo.date.toPrettyDate()}",
                fontWeight = FontWeight.Bold,
                color = Color.Green
            )
            Text(
                text = "Treated by: ${appo.doctor}",
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Disease: ${appo.disease}"
            )

            Text(
                text = "Prescription: \n${appo.prescription}"
            )
        }
    }
}




























