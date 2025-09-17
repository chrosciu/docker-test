package eu.chrost.docker;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
class DatabaseHealthCheckService {
    private final JdbcTemplate jdbcTemplate;

    public Integer selectOne() {
        return jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    }
}

