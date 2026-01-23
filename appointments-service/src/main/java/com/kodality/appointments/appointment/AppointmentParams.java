package com.kodality.appointments.appointment;

import lombok.Data;


@Data
public class AppointmentParams {
    private long patientId;
    private long practitionerId;
    private String status;
    private String service;
}
