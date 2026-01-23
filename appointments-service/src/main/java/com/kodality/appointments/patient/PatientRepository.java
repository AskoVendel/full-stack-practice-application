package com.kodality.appointments.patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PatientRepository {
    private final JdbcTemplate jdbcTemplate;

    public Patient load(long id) {
        String sql = "select * from patient where id = ?";
        return jdbcTemplate.queryForObject(sql, new PatientRowMapper(), id);
    }

    public List<Patient> getAll() {
        String sql = "select * from patient";
        return jdbcTemplate.query(sql, new PatientRowMapper());
    }

    private static class PatientRowMapper implements RowMapper<Patient> {
        @Override
        public Patient mapRow(ResultSet rs, int rowNum) throws SQLException {
            Patient patient = new Patient();
            patient.setId(rs.getLong("id"));
            patient.setFirstName(rs.getString("first_name"));
            patient.setLastName(rs.getString("last_name"));
            return patient;
        }
    }
}
