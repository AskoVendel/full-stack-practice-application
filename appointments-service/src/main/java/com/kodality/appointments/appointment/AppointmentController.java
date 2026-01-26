package com.kodality.appointments.appointment;

import io.micronaut.http.annotation.*;
import jakarta.annotation.Nullable;
import java.util.List;
import lombok.RequiredArgsConstructor;

@Controller("appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @Post("/book")
    public Appointment book(@Body Appointment appointment) {
        return appointmentService.bookAppointment(appointment);
    }

    @Put("/{id}")
    public Appointment edit(@PathVariable Long id, @Body Appointment appointment) {
        appointment.setId(id);
        return appointmentService.updateAppointment(appointment);
    }

    @Delete("/{id}")
    public void cancel(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
    }

    @Get
    public List<Appointment> list(@Nullable AppointmentParams params) {
        if (params == null) {
            params = new AppointmentParams();
        }
        return appointmentService.getAppointments(params);
    }

    @Get("/{id}")
    public Appointment getAppointment(Long id) {
        return appointmentService.getAppointment(id);
    }

    @Get("/views")
    public List<AppointmentView> getAppointmentViews(@Nullable AppointmentParams params) {
        if (params == null) {
            params = new AppointmentParams();
        }
        return appointmentService.getAppointmentViews(params);
    }
}
