package dev.hnvas.user.manager.infrastructure.persistence;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.NotificationPreferences;
import dev.hnvas.user.manager.domain.model.user.Preferences;
import dev.hnvas.user.manager.domain.model.user.Role;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserStatus;

@Table(name = "users")
public record UserRecord(
    @Id UUID id,
    String authId,
    String fullName,
    String email,
    String phone,
    Set<Role> roles,
    UserStatus status,
    List<AddressRecord> addresses,
    boolean marketingOptIn,
    boolean sendEmail,
    boolean sendSms,
    boolean sendPush,
    Instant createdAt,
    Instant updatedAt) {

  public static UserRecord fromModel(User user) {
    return new UserRecord(
        UUID.fromString(user.id().value()),
        user.authId(),
        user.fullName(),
        user.email(),
        user.phone(),
        user.roles(),
        user.status(),
        user.addresses().stream().map(AddressRecord::fromModel).toList(),
        user.preferences().marketingOptIn(),
        user.preferences().notificationPreferences().email(),
        user.preferences().notificationPreferences().sms(),
        user.preferences().notificationPreferences().push(),
        user.createdAt(),
        user.updatedAt());
  }

  public static User toModel(UserRecord record, List<AddressRecord> addresses) {
    return User.of(
        Identifier.of(record.id),
        record.authId(),
        record.fullName(),
        record.email(),
        record.phone(),
        record.roles(),
        record.status(),
        addresses.stream().map(AddressRecord::toModel).toList(),
        Preferences.of(
            record.marketingOptIn(),
            NotificationPreferences.of(record.sendEmail(), record.sendSms(), record.sendPush())),
        record.createdAt(),
        record.updatedAt);
  }
}
