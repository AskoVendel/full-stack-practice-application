package com.kodality.appointments.practitioner;

import com.kodality.appointments.patient.Patient;
import com.kodality.appointments.patient.PatientRepository;
import jakarta.inject.Singleton;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Singleton
@RequiredArgsConstructor
public class PractitionerService {
    private final PractitionerRepository practitionerRepository;

    public List<Practitioner> getPractitioners() {
        return practitionerRepository.getAll();
    }

}
