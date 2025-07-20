package dev.hnvas.user.manager.test;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.SqlConfig;

import dev.hnvas.user.manager.test.configuration.PostgresInitializer;

@SqlConfig(transactionMode = SqlConfig.TransactionMode.ISOLATED)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ContextConfiguration(initializers = PostgresInitializer.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ActiveProfiles("test")
@ExtendWith(FreshDbExtension.AfterTestMethod.class)
@Tag("integrationTest")
public abstract class IntegrationTest {}
