package com.example.cureme.domain.model

import kotlinx.serialization.Serializable
import kotlin.random.Random

@Serializable
data class AppointmentHistory(
    // TODO: SIMULATING PRIMARY KEY
    val appointmentId: Int = Random.nextInt(),
    val doctor: String,
    val disease: String,
    val date: Long,
    val prescription: String
)
