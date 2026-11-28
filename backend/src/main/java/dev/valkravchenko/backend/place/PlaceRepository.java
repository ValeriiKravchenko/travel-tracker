package dev.valkravchenko.backend.place;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PlaceRepository {

    private static final RowMapper<Place> MAPPER = (rs, rowNum) -> new Place(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("country_code"));
    private final JdbcClient jdbcClient;

    public PlaceRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<Place> findAll() {

        return jdbcClient.sql("SELECT id, name, country_code FROM places")
                .query(MAPPER)
                .list();
    }

    public Optional<Place> findById(Long id) {
        return jdbcClient.sql("SELECT id, name, country_code FROM places WHERE id = :id")
                .param("id", id)
                .query(MAPPER)
                .optional();
    }
}
