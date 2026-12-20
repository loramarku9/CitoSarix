package mk.finki.citosarix.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class DatabaseConnectionRepository {
    private final JdbcTemplate jdbcTemplate;

    public DatabaseConnectionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Read-only connection check, not a P3 use case.
    public boolean isConnected() {
        return Integer.valueOf(1).equals(jdbcTemplate.queryForObject("SELECT 1", Integer.class));
    }
}
