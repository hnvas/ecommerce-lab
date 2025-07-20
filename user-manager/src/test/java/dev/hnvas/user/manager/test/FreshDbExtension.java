package dev.hnvas.user.manager.test;

import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import io.r2dbc.spi.ConnectionFactory;

import lombok.SneakyThrows;
import reactor.core.publisher.Mono;

public class FreshDbExtension {

  public static class AfterTestClass implements AfterAllCallback {

    @Override
    public void afterAll(ExtensionContext extensionContext) {
      cleanDb(extensionContext);
    }
  }

  public static class AfterTestMethod implements AfterEachCallback {

    @Override
    public void afterEach(ExtensionContext extensionContext) {
      cleanDb(extensionContext);
    }
  }

  @SneakyThrows
  private static void cleanDb(ExtensionContext extensionContext) {
    ApplicationContext applicationContext = SpringExtension.getApplicationContext(extensionContext);
    Resource resource = applicationContext.getResource("classpath:db/cleanup.sql");
    ConnectionFactory connectionFactory = applicationContext.getBean(ConnectionFactory.class);
    String sql = new String(resource.getInputStream().readAllBytes());
    Mono.from(connectionFactory.create())
        .flatMapMany(conn -> conn.createStatement(sql).execute())
        .blockLast();
  }
}
