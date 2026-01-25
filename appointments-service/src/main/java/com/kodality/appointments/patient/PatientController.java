package com.kodality.appointments.patient;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Controller("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @Get
    public List<Patient> getPatients() {
        return patientService.getPatients();
    }
}