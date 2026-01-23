package com.kodality.appointments.patient;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

@Serdeable
@Data
public class Patient {
    private Long id;
    private String firstName;
    private String lastName;

}
