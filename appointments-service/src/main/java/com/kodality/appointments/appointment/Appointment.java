package com.kodality.appointments.appointment;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

@Serdeable
@Data
public class Appointment {
    private Long id;
    private Long slotId;
    private Long patientId;
    private Long practitionerId;
    private String status;
    private String comment;

}
