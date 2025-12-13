package com.example.cureme.domain.model

import kotlinx.serialization.Serializable

// As the model come from db with all the details,
// since we will only show the free appointments
// hence we only care about the id and the time
// when the user book the appointment, we make change to the appointedBy property making it not null

@Serializable
data class Appointment(
    val appointmentId: Int,
    val start: Long,
    val end: Long
)
