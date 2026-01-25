package com.kodality.appointments.practitioner;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Controller("/practitioners")
@RequiredArgsConstructor
public class PractitionerController {

    private final PractitionerService practitionerService;

    @Get
    public List<Practitioner> getPractitioners() {
        return practitionerService.getPractitioners();
    }
}
