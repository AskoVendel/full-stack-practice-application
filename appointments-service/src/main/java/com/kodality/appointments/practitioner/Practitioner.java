package com.kodality.appointments.practitioner;

import io.micronaut.serde.annotation.Serdeable;
import lombok.Data;

@Serdeable
@Data
public class Practitioner {
    private Long id;
    private String name;

}
