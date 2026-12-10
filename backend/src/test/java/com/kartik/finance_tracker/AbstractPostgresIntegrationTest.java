package com.kartik.finance_tracker;

import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.TimeZone;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.PostgreSQLContainer;

public abstract class AbstractPostgresIntegrationTest {

    static {
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Kolkata"));
    }

    // One PostgreSQL and one Redis container shared by every integration test class.
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:18");

    @SuppressWarnings("resource")
    static final GenericContainer<?> redis =
            new GenericContainer<>("redis:7-alpine").withExposedPorts(6379);

    static {
        postgres.start();
        redis.start();
    }

    @DynamicPropertySource
    static void configureDataSource(
            DynamicPropertyRegistry registry
    ) throws URISyntaxException {

        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);

        registry.add("spring.data.redis.host", redis::getHost);
        registry.add("spring.data.redis.port", () -> redis.getMappedPort(6379));

        Path privateKeyPath = Path.of(
                AbstractPostgresIntegrationTest.class
                        .getClassLoader()
                        .getResource("jwt/jwt-private.pem")
                        .toURI()
        );

        registry.add("jwt.private-key-path", privateKeyPath::toString);

        // Spring AI builds its model client at startup and needs a key.
        // Tests never call the model, so a dummy value is enough.
        registry.add("spring.ai.google.genai.api-key", () -> "test-key");
    }
}