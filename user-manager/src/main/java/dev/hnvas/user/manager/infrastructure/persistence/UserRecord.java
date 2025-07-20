package dev.hnvas.user.manager.infrastructure.persistence;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.domain.model.user.Address;
import dev.hnvas.user.manager.domain.model.user.NotificationPreferences;
import dev.hnvas.user.manager.domain.model.user.Preferences;
import dev.hnvas.user.manager.domain.model.user.Role;
import dev.hnvas.user.manager.domain.model.user.User;
import dev.hnvas.user.manager.domain.model.user.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Table(name = "users")
@Getter
@AllArgsConstructor
public final class UserRecord implements Persistable<UUID> {

  @Id private UUID id;
  private String authId;
  private String fullName;
  private String email;
  private String phone;
  private Set<Role> roles;
  private UserStatus status;
  private boolean marketingOptIn;
  private boolean sendEmail;
  private boolean sendSms;
  private boolean sendPush;
  private Instant createdAt;
  private Instant updatedAt;

  public static UserRecord fromModel(User user) {
    return new UserRecord(
        UUID.fromString(user.id().value()),
        user.authId(),
        user.fullName(),
        user.email(),
        user.phone(),
        user.roles(),
        user.status(),
        user.preferences().marketingOptIn(),
        user.preferences().notificationPreferences().email(),
        user.preferences().notificationPreferences().sms(),
        user.preferences().notificationPreferences().push(),
        user.createdAt(),
        user.updatedAt());
  }

  public User toModel(List<Address> addresses) {
    return User.of(
        Identifier.of(this.id),
        this.authId,
        this.fullName,
        this.email,
        this.phone,
        this.roles,
        this.status,
        addresses,
        Preferences.of(
            this.marketingOptIn,
            NotificationPreferences.of(this.sendEmail, this.sendSms, this.sendPush)),
        this.createdAt,
        this.updatedAt);
  }

  public User toModel() {
    return toModel(new ArrayList<>());
  }

  @Override
  public boolean isNew() {
    return createdAt.compareTo(updatedAt) == 0;
  }
}
