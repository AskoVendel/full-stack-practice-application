package com.kodality.appointments.appointment;

import lombok.Data;


@Data
public class AppointmentParams {
    private Long patientId;
    private Long practitionerId;
    private String status;
    private String service;
}
