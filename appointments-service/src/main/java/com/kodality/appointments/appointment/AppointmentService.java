package com.kodality.appointments.appointment;

import com.kodality.appointments.slot.Slot;
import com.kodality.appointments.slot.SlotService;
import com.kodality.appointments.patient.PatientRepository;
import com.kodality.appointments.practitioner.PractitionerRepository;
import jakarta.annotation.Nullable;
import jakarta.inject.Singleton;
import lombok.RequiredArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;

@Singleton
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final SlotService slotService;
    private final PatientRepository patientRepository;
    private final PractitionerRepository practitionerRepository;

    public Appointment getAppointment(long id) {
        return appointmentRepository.load(id);
    }

    public List<Appointment> getAppointments(AppointmentParams params) {
        return appointmentRepository.getAppointments(params);
    }

    public Appointment bookAppointment(Appointment appointment) {

        Slot slot = slotService.getSlot(appointment.getSlotId());

        if (slotService.isExpired(slot.getId())) {
            throw new IllegalStateException("Slot is expired");
        }

        if (!slotService.isFree(slot.getId())) {
            throw new IllegalStateException("Slot is not free");
        }

        if (appointmentRepository.existsOverlappingAppointment(
                appointment.getPatientId(),
                slot.getStartTime(),
                slot.getEndTime())) {
            throw new IllegalStateException("Appointments overlap");
        }

        if (appointmentRepository.existsOverlappingAppointmentForPractitioner(
                appointment.getPractitionerId(),
                slot.getStartTime(),
                slot.getEndTime())) {
            throw new IllegalStateException("Practitioner is already booked");
        }

        appointment.setStatus("active");
        appointmentRepository.insert(appointment);

        slotService.updateStatus(slot.getId(), "busy");

        return appointment;
    }

    public void cancelAppointment(long appointmentId) {

        Appointment appointment = appointmentRepository.load(appointmentId);

        if ("cancelled".equals(appointment.getStatus())) {
            throw new IllegalStateException("Appointment is already cancelled");
        }

        appointmentRepository.cancel(appointmentId);

        slotService.updateStatus(appointment.getSlotId(), "free");
    }

    public Appointment updateAppointment(Appointment appointment) {

        Appointment existing = appointmentRepository.load(appointment.getId());


        if ("cancelled".equals(existing.getStatus())) {
            throw new IllegalStateException("Cannot edit a cancelled appointment");
        }

        Slot slot = slotService.getSlot(appointment.getSlotId());
        if (slotService.isExpired(slot.getId())) {
            throw new IllegalStateException("Slot is expired");
        }

        if (!slotService.isFree(slot.getId()) && !slot.getId().equals(existing.getSlotId())) {
            throw new IllegalStateException("Slot is not free");
        }

        // Check overlap for Patient
        if (appointmentRepository.existsOverlappingAppointmentForPatientExcludingId(
                appointment.getPatientId(), slot.getStartTime(), slot.getEndTime(), appointment.getId())) {
            throw new IllegalStateException("Patient has overlapping appointment");
        }

        // Check overlap for Practitioner
        if (appointmentRepository.existsOverlappingAppointmentForPractitionerExcludingId(
                appointment.getPractitionerId(), slot.getStartTime(), slot.getEndTime(), appointment.getId())) {
            throw new IllegalStateException("Practitioner is already booked");
        }

        appointmentRepository.update(appointment);

        if (!existing.getSlotId().equals(appointment.getSlotId())) {
            slotService.updateStatus(existing.getSlotId(), "free");
            slotService.updateStatus(appointment.getSlotId(), "busy");
        }

        return appointment;
    }

    public List<AppointmentView> getAppointmentViews(AppointmentParams params) {
        return appointmentRepository.getAppointmentViews(params);
    }
}
