package com.kodality.appointments.appointment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class AppointmentRepository {
    private final JdbcTemplate jdbcTemplate;

    public Appointment load(long id) {
        String sql = "select * from appointment where id = ?";

        return jdbcTemplate.queryForObject(sql, new AppointmentRepository.AppointmentRowMapper(), id);
    }

    public List<Appointment> getAppointments(AppointmentParams params) {
        String sql = "select * from appointment";
        sql += buildFilters(params);

        return jdbcTemplate.query(sql, new AppointmentRepository.AppointmentRowMapper());
    }

    private String buildFilters(AppointmentParams params) {
        //TODO: build filters here

        return "";
    }

    private static class AppointmentRowMapper implements RowMapper<Appointment> {
        @Override
        public Appointment mapRow(ResultSet rs, int rowNum) throws SQLException {
            Appointment appointment = new Appointment();
            appointment.setId(rs.getLong("id"));
            appointment.setSlotId(rs.getLong("slot_id"));
            appointment.setPatientId(rs.getLong("patient_id"));
            appointment.setPractitionerId(rs.getLong("practitioner_id"));
            appointment.setStatus(rs.getString("status"));
            appointment.setComment(rs.getString("comment"));

            return appointment;
        }
    }
}
