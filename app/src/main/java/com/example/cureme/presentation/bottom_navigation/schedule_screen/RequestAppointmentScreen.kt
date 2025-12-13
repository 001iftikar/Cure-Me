package com.example.cureme.presentation.bottom_navigation.schedule_screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.DialogProperties
import com.example.cureme.domain.model.Appointment
import com.example.cureme.presentation.components.TextFieldComponent
import com.example.cureme.ui.theme.DarkGreen
import com.example.cureme.utils.toReadableTime

@Composable
fun RequestAppointmentScreen(
    appointment: Appointment
) {
    var name by remember { mutableStateOf("") }
    var isRequestDialogOpen by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "${appointment.start.toReadableTime()} to ${appointment.end.toReadableTime()}",
                style = MaterialTheme.typography.titleLarge
            )

            TextFieldComponent(
                modifier = Modifier.fillMaxWidth(),
                value = name,
                label = "Enter your name",
                onValueChange = { name = it }
            )

            Button(
                onClick = {
                    isRequestDialogOpen = true
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = DarkGreen,
                    contentColor = Color.White
                ),
                enabled = name.isNotEmpty()
            ) {
                Text(
                    text = "Request appointment"
                )
            }
        }
        RequestPopUpDialog(
            state = isRequestDialogOpen,
            onDismissRequest = {isRequestDialogOpen = false},
            onConfirmClick = {
                // TODO: SET THIS PATIENT IN THE SPECIFIC APPOINTMENT
                isRequestDialogOpen = false
            },
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RequestPopUpDialog(
    state: Boolean,
    onDismissRequest: () -> Unit,
    onConfirmClick: () -> Unit
) {
    if (state) {
        BasicAlertDialog(
            modifier = Modifier
                .padding(6.dp),
            onDismissRequest = onDismissRequest,
            properties = DialogProperties(
                dismissOnBackPress = true,
                dismissOnClickOutside = true
            ),
            content = {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "Are you sure you want book this appointment?", color = Color.White)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(
                            onClick = onDismissRequest
                        ) {
                            Text("Cancel")
                        }
                        TextButton(
                            onClick = onConfirmClick
                        ) {
                            Text("Yes")
                        }
                    }
                }
            }
        )
    }
}



















































