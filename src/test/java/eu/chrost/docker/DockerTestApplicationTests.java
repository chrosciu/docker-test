package eu.chrost.docker;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class DockerTestApplicationTests {
    @Autowired
    private DatabaseHealthCheckService databaseHealthCheckService;


    @Test
    void contextLoads() {
    }

    @Test
    void selectOneTest() {
        assertThat(databaseHealthCheckService.selectOne()).isOne();
    }

}
