package com.example.cureme.data.model

import java.time.Instant
import kotlin.random.Random

data class AppointmentDto(
    val id: Int = Random.nextInt(),
    val start: Long,
    val end: Long,
    val appointedOn: Long = Instant.now().toEpochMilli(),
    val appointedBy: String?,
    val patientId: Int = Random.nextInt(),
    val isBooked: Boolean = false,
    val illness: String?,
    val isSeen: Boolean = false
)
