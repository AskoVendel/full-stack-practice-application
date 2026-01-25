package com.kodality.appointments.appointment;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

import java.time.OffsetDateTime;

@Serdeable
@Data
public class AppointmentView {
    private Long id;
    private String status;
    private String service;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;
    private String patientName;
    private String practitionerName;
}
