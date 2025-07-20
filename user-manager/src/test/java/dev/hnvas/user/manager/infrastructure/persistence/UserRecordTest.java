package dev.hnvas.user.manager.infrastructure.persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.test.providers.UserProvider;

class UserRecordTest {

  @Test
  void fromModel_shouldConvertUserToUserRecord() {
    UUID id = UUID.randomUUID();
    User user = UserProvider.randomUser(Identifier.of(id));

    UserRecord record = UserRecord.fromModel(user);

    Assertions.assertNotNull(record.getId());
    assertEquals(user.id().value(), record.getId().toString());
    assertEquals(user.authId(), record.getAuthId());
    assertEquals(user.fullName(), record.getFullName());
    assertEquals(user.email(), record.getEmail());
    assertEquals(user.phone(), record.getPhone());
    assertEquals(user.roles(), record.getRoles());
    assertEquals(user.status(), record.getStatus());
    assertEquals(user.preferences().marketingOptIn(), record.isMarketingOptIn());
    assertEquals(user.preferences().notificationPreferences().email(), record.isSendEmail());
    assertEquals(user.preferences().notificationPreferences().sms(), record.isSendSms());
    assertEquals(user.preferences().notificationPreferences().push(), record.isSendPush());
    assertEquals(user.createdAt(), record.getCreatedAt());
    assertEquals(user.updatedAt(), record.getUpdatedAt());
  }

  @Test
  void toModel_shouldConvertUserRecordToUser() {
    Identifier id = Identifier.unique();
    UserRecord record = UserRecord.fromModel(UserProvider.randomUser(id));
    User user = record.toModel();

    Assertions.assertNotNull(record.getId());
    assertEquals(record.getId().toString(), user.id().value());
    assertEquals(record.getAuthId(), user.authId());
    assertEquals(record.getFullName(), user.fullName());
    assertEquals(record.getEmail(), user.email());
    assertEquals(record.getPhone(), user.phone());
    assertEquals(record.getRoles(), user.roles());
    assertEquals(record.getStatus(), user.status());
    assertEquals(record.isMarketingOptIn(), user.preferences().marketingOptIn());
    assertEquals(record.isSendEmail(), user.preferences().notificationPreferences().email());
    assertEquals(record.isSendSms(), user.preferences().notificationPreferences().sms());
    assertEquals(record.isSendPush(), user.preferences().notificationPreferences().push());
    assertEquals(record.getCreatedAt(), user.createdAt());
    assertEquals(record.getUpdatedAt(), user.updatedAt());
  }
}
