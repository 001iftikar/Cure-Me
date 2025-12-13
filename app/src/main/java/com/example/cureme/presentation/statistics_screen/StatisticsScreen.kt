package com.example.cureme.presentation.statistics_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.cureme.ui.theme.DarkRed

@Composable
fun StatisticsScreen() {
    val appointedCount = 5 // TODO: REPLACE WITH ACTUAL DATA
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Your monthly overview",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.Green
                )
            }
            Spacer(Modifier.height(12.dp))

            Text("You visited doctor $appointedCount times")
            FrequentDiseases(dummyDiseases)
        }
    }
}

@Composable
private fun FrequentDiseases(
    diseases: List<String>
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "Some of the common diseases you had:"
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            diseases.forEach {
                Chip(it)
            }
        }
    }
}

@Composable
fun Chip(
    text: String
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = DarkRed
        )
    ) {
        Text(
            text = text,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
        )
    }
}

val dummyDiseases = listOf(
    "Fever",
    "Headache",
    "Depression",
    "Suicidal",
    "Anxiety"
)































