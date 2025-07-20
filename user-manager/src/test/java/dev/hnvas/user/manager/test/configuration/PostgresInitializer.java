package dev.hnvas.user.manager.test.configuration;

import org.flywaydb.core.Flyway;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.test.context.support.TestPropertySourceUtils;
import org.testcontainers.containers.PostgreSQLContainer;

public class PostgresInitializer
    implements ApplicationContextInitializer<ConfigurableApplicationContext> {

  private static final Logger log = LoggerFactory.getLogger(PostgresInitializer.class);

  private static final PostgreSQLContainer<?> postgres =
      new PostgreSQLContainer<>("postgres:13.6")
          .withDatabaseName("user_management")
          .withUsername("postgres")
          .withPassword("secret");

  @Override
  public void initialize(@NotNull ConfigurableApplicationContext applicationContext) {
    postgres.start();

    log.info("PostgreSQL container started at: {}", postgres.getJdbcUrl());

    int mappedPort = postgres.getMappedPort(5432);

    String r2dbcUrl =
        String.format(
            "r2dbc:postgresql://%s:%d/%s",
            postgres.getHost(), mappedPort, postgres.getDatabaseName());

    log.info("Configuring R2DBC connection with URL: {}", r2dbcUrl);

    TestPropertySourceUtils.addInlinedPropertiesToEnvironment(
        applicationContext,
        "spring.r2dbc.url=" + r2dbcUrl,
        "spring.r2dbc.username=" + postgres.getUsername(),
        "spring.r2dbc.password=" + postgres.getPassword(),
        "spring.flyway.enabled=false");

    Flyway flyway =
        Flyway.configure()
            .dataSource(postgres.getJdbcUrl(), postgres.getUsername(), postgres.getPassword())
            .load();
    flyway.migrate();
  }
}
