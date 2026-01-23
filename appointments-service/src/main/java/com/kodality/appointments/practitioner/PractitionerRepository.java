package com.kodality.appointments.practitioner;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PractitionerRepository {
    private final JdbcTemplate jdbcTemplate;

    public Practitioner load(long id) {
        String sql = "select * from practitioner where id = ?";
        return jdbcTemplate.queryForObject(sql, new PractitionerRowMapper(), id);
    }

    public List<Practitioner> getAll() {
        String sql = "select * from practitioner";
        return jdbcTemplate.query(sql, new PractitionerRowMapper());
    }

    private static class PractitionerRowMapper implements RowMapper<Practitioner> {
        @Override
        public Practitioner mapRow(ResultSet rs, int rowNum) throws SQLException {
            Practitioner practitioner = new Practitioner();
            practitioner.setId(rs.getLong("id"));
            practitioner.setName(rs.getString("name"));
            return practitioner;
        }
    }
}
