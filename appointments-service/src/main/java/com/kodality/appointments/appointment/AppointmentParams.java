package com.kodality.appointments.appointment;

import io.micronaut.core.annotation.Introspected;
import lombok.Data;

@Introspected
@Data
public class AppointmentParams {
    private Long patientId;
    private Long practitionerId;
    private String status;
    private String service;
}
