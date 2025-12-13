package com.example.cureme.mapper

import com.example.cureme.data.model.AppointmentDto
import com.example.cureme.domain.model.Appointment

fun AppointmentDto.toAppointment() = Appointment(
    appointmentId = id,
    start = start,
    end = end
)