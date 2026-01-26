package com.kodality.appointments

import com.kodality.appointments.appointment.Appointment
import io.micronaut.http.HttpRequest
import io.micronaut.http.client.HttpClient
import io.micronaut.http.client.annotation.Client
import io.micronaut.test.extensions.spock.annotation.MicronautTest
import jakarta.inject.Inject
import spock.lang.Specification

@MicronautTest
class AppointmentControllerSpec extends Specification {

    @Inject
    @Client("/")
    HttpClient client

    def "can book and fetch an appointment"() {
        given: "an appointment request object"
        def request = new Appointment()
        request.setSlotId((long) 132)
        request.setPatientId((long) 1)
        request.setPractitionerId((long) 2)
        request.setComment("test comment 1")


        when:
        def created = client.toBlocking().retrieve(
                HttpRequest.POST("/appointments/book", request),
                Appointment
        )

        then:
        created.slotId == request.slotId
        created.patientId == request.patientId
        created.practitionerId == request.practitionerId
        created.comment == request.comment
    }

    def "can fetch an existing appointment"() {
        given:
        Long id = (long) 1

        when:
        Appointment fetched = client.toBlocking().retrieve(
                "/appointments/${id}",
                Appointment
        )

        then:
        fetched.id == id
        fetched.slotId != null
        fetched.patientId != null
        fetched.practitionerId != null
        fetched.comment != null
    }

    def "can edit an appointment"() {
        given: "an updated appointment object"
        Long id = (long) 1
        def updatedRequest = new Appointment()
        updatedRequest.setSlotId((long) 132)
        updatedRequest.setPatientId((long) 4)
        updatedRequest.setPractitionerId((long) 3)
        updatedRequest.setComment("edited comment")

        when: "we send PUT request to edit the appointment"
        def updated = client.toBlocking().retrieve(
                HttpRequest.PUT("/appointments/${id}", updatedRequest),
                Appointment
        )

        then: "the returned appointment has the updated values"
        updated.slotId == updatedRequest.slotId
        updated.patientId == updatedRequest.patientId
        updated.practitionerId == updatedRequest.practitionerId
        updated.comment == updatedRequest.comment
    }

    def "can cancel an appointment"() {
        given:
        Long id = (long) 1

        when:
        client.toBlocking().exchange(HttpRequest.DELETE("/appointments/${id}"))

        then:
        noExceptionThrown()
    }
}