package eu.chrost.docker;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
class DatabaseHealthCheckRunner implements CommandLineRunner {
    private final DatabaseHealthCheckService databaseHealthCheckService;

    @Override
    public void run(String... args) {
        log.info("SELECT 1 result: {}", databaseHealthCheckService.selectOne());
    }
}
