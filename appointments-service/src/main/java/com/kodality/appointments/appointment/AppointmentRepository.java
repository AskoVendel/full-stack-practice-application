package com.kodality.appointments.appointment;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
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
        String sql = """
        SELECT a.*
        FROM appointment a
        JOIN slot s ON s.id = a.slot_id
    """;

        sql += buildFilters(params);

        return jdbcTemplate.query(sql, new AppointmentRowMapper());
    }

    private String buildFilters(AppointmentParams params) {
        String sql = " WHERE 1=1";

        if (params.getStatus() != null) {
            sql += " AND a.status = '" + params.getStatus() + "'";
        }

        if (params.getPatientId() != null) {
            sql += " AND a.patient_id = " + params.getPatientId();
        }

        if (params.getPractitionerId() != null) {
            sql += " AND a.practitioner_id = " + params.getPractitionerId();
        }

        if (params.getService() != null) {
            sql += " AND s.service = '" + params.getService() + "'";
        }

        return sql;
    }

    public void insert(Appointment appointment) {
        String sql = """
        INSERT INTO appointment (
            slot_id,
            patient_id,
            practitioner_id,
            status,
            comment
        ) VALUES (?, ?, ?, ?, ?)
        """;

        jdbcTemplate.update(
                sql,
                appointment.getSlotId(),
                appointment.getPatientId(),
                appointment.getPractitionerId(),
                appointment.getStatus(),
                appointment.getComment()
        );
    }

    public void update(Appointment appointment) {
        String sql = """
        UPDATE appointment
        SET slot_id = ?, patient_id = ?, practitioner_id = ?, status = ?, comment = ?
        WHERE id = ?
    """;

        jdbcTemplate.update(
                sql,
                appointment.getSlotId(),
                appointment.getPatientId(),
                appointment.getPractitionerId(),
                appointment.getStatus(),
                appointment.getComment(),
                appointment.getId()
        );
    }

    public void cancel(long appointmentId) {
        String sql = "UPDATE appointment SET status = 'cancelled' WHERE id = ?";
        jdbcTemplate.update(sql, appointmentId);
    }


    public boolean existsOverlappingAppointment(Long patientId, OffsetDateTime start, OffsetDateTime end) {
        String sql = """
        SELECT COUNT(*) 
        FROM appointment a
        JOIN slot s ON s.id = a.slot_id
        WHERE a.patient_id = ? 
          AND a.status != 'cancelled'
          AND s.start_time < ? 
          AND s.end_time > ?
    """;

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, patientId, end, start);
        return count != null && count > 0;
    }

    public boolean existsOverlappingAppointmentForPractitioner(Long practitionerId, OffsetDateTime start, OffsetDateTime end) {
        String sql = """
        SELECT COUNT(*) 
        FROM appointment a
        JOIN slot s ON s.id = a.slot_id
        WHERE a.practitioner_id = ?
          AND a.status != 'cancelled'
          AND s.start_time < ?
          AND s.end_time > ?
    """;

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, practitionerId, end, start);
        return count != null && count > 0;
    }

    public boolean existsOverlappingAppointmentForPatientExcludingId(
            Long patientId, OffsetDateTime start, OffsetDateTime end, Long excludeId) {

        String sql = """
        SELECT COUNT(*) 
        FROM appointment a
        JOIN slot s ON s.id = a.slot_id
        WHERE a.patient_id = ?
          AND a.status != 'cancelled'
          AND s.start_time < ?
          AND s.end_time > ?
          AND a.id != ?
    """;

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, patientId, end, start, excludeId);
        return count != null && count > 0;
    }

    public boolean existsOverlappingAppointmentForPractitionerExcludingId(
            Long practitionerId, OffsetDateTime start, OffsetDateTime end, Long excludeId) {

        String sql = """
        SELECT COUNT(*) 
        FROM appointment a
        JOIN slot s ON s.id = a.slot_id
        WHERE a.practitioner_id = ?
          AND a.status != 'cancelled'
          AND s.start_time < ?
          AND s.end_time > ?
          AND a.id != ?
    """;

        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, practitionerId, end, start, excludeId);
        return count != null && count > 0;
    }

    public List<AppointmentView> getAppointmentViews(AppointmentParams params) {
        String sql = """
        SELECT
          a.id,
          a.status,
          s.service,
          s.start_time,
          s.end_time,
          p.first_name || ' ' || p.last_name AS patient_name,
          pr.name AS practitioner_name
        FROM appointment a
        JOIN slot s ON s.id = a.slot_id
        JOIN patient p ON p.id = a.patient_id
        JOIN practitioner pr ON pr.id = a.practitioner_id
        WHERE 1=1
    """;

        List<Object> args = new ArrayList<>();
        if (params != null) {
            if (params.getPatientId() != null) {
                sql += " AND p.id = ?";
                args.add(params.getPatientId());
            }
            if (params.getPractitionerId() != null) {
                sql += " AND pr.id = ?";
                args.add(params.getPractitionerId());
            }
            if (params.getStatus() != null) {
                sql += " AND a.status = ?";
                args.add(params.getStatus());
            }
            if (params.getService() != null) {
                sql += " AND s.service = ?";
                args.add(params.getService());
            }
        }

        sql += " ORDER BY s.start_time";

        return jdbcTemplate.query(sql, args.toArray(), (rs, rowNum) -> {
            AppointmentView v = new AppointmentView();
            v.setId(rs.getLong("id"));
            v.setStatus(rs.getString("status"));
            v.setService(rs.getString("service"));
            v.setStartTime(rs.getObject("start_time", OffsetDateTime.class));
            v.setEndTime(rs.getObject("end_time", OffsetDateTime.class));
            v.setPatientName(rs.getString("patient_name"));
            v.setPractitionerName(rs.getString("practitioner_name"));
            return v;
        });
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
