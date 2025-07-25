package dev.hnvas.user.manager.domain.model.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.hnvas.user.manager.domain.concerns.Identifier;
import dev.hnvas.user.manager.test.providers.AddressProvider;
import dev.hnvas.user.manager.test.providers.UserProvider;
import java.time.Instant;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class UserTest {

  @Test
  void of_shouldCreateUserWithAllAttributes() {
    // Arrange
    Identifier id = Identifier.unique();
    String authId = "auth123";
    String fullName = "John Doe";
    String email = "john@example.com";
    String phone = "+55123456789";
    Set<Role> roles = Set.of(Role.CUSTOMER);
    UserStatus status = UserStatus.ACTIVE;
    List<Address> addresses = List.of(AddressProvider.randomAddress());
    Preferences preferences = Preferences.of(true,
        NotificationPreferences.of(true, false, true));
    Instant createdAt = Instant.now();
    Instant updatedAt = Instant.now();

    // Act
    User user = User.of(id, authId, fullName, email, phone, roles, status, addresses,
        preferences, createdAt, updatedAt);

    // Assert
    assertEquals(id, user.id());
    assertEquals(authId, user.authId());
    assertEquals(fullName, user.fullName());
    assertEquals(email, user.email());
    assertEquals(phone, user.phone());
    assertEquals(roles, user.roles());
    assertEquals(status, user.status());
    assertEquals(addresses, user.addresses());
    assertEquals(preferences, user.preferences());
    assertEquals(createdAt, user.createdAt());
    assertEquals(updatedAt, user.updatedAt());
  }

  @Test
  void create_shouldCreateNewUser() {
    // Arrange
    String authId = "auth123";
    String fullName = "John Doe";
    String email = "john@example.com";
    String phone = "+55123456789";
    Set<Role> roles = Set.of(Role.CUSTOMER);
    UserStatus status = UserStatus.ACTIVE;
    List<Address> addresses = Collections.emptyList();
    Preferences preferences = Preferences.of(false,
        NotificationPreferences.of(false, false, false));

    // Act
    User user = User.create(authId, fullName, email, phone, roles, status, addresses, preferences);

    // Assert
    assertNotNull(user.id());
    assertEquals(authId, user.authId());
    assertEquals(fullName, user.fullName());
    assertEquals(email, user.email());
    assertEquals(phone, user.phone());
    assertEquals(Set.of(Role.CUSTOMER), user.roles());
    assertEquals(UserStatus.ACTIVE, user.status());
    assertEquals(Collections.emptyList(), user.addresses());
    assertNotNull(user.preferences());
    assertFalse(user.preferences().marketingOptIn());
    assertNotNull(user.createdAt());
    assertNotNull(user.updatedAt());
    assertEquals(user.createdAt(), user.updatedAt());
  }

  @Test
  void update_shouldUpdateUserFields() throws InterruptedException {
    // Arrange
    User user = UserProvider.randomUser(Identifier.unique());
    String newFullName = "Jane Doe";
    String newEmail = "jane@example.com";
    String newPhone = "+55987654321";
    List<Address> addresses = List.of(AddressProvider.randomAddress());
    Preferences preferences = Preferences.of(true,
        NotificationPreferences.of(true, false, true));
    Instant originalUpdatedAt = user.updatedAt();

    // Act
    User updatedUser = user.update(newFullName, newEmail, newPhone, addresses, preferences);

    // Assert
    assertEquals(newFullName, updatedUser.fullName());
    assertEquals(newEmail, updatedUser.email());
    assertEquals(newPhone, updatedUser.phone());
    assertTrue(updatedUser.updatedAt().isAfter(originalUpdatedAt));
  }


  @Test
  void withStatus_shouldUpdateUserStatus() {
    // Arrange
    User user = UserProvider.randomUser(Identifier.unique());
    UserStatus newStatus = UserStatus.INACTIVE;
    Instant originalUpdatedAt = user.updatedAt();

    // Act
    user.withStatus(newStatus);

    // Assert
    assertEquals(newStatus, user.status());
    assertTrue(user.updatedAt().isAfter(originalUpdatedAt));
  }

  @Test
  void withStatus_shouldNotUpdateWhenStatusIsTheSame() {
    // Arrange
    User user = UserProvider.randomUser(Identifier.unique());
    UserStatus sameStatus = user.status();
    Instant originalUpdatedAt = user.updatedAt();

    // Act
    user.withStatus(sameStatus);

    // Assert
    assertEquals(sameStatus, user.status());
    assertEquals(originalUpdatedAt, user.updatedAt(),
        "updatedAt should not change when status is unchanged");
  }

  @Test
  void withStatus_shouldThrowExceptionWhenUserIsDeleted() {
    // Arrange
    User user = UserProvider.randomUser(Identifier.unique());
    user.withStatus(UserStatus.DELETED);

    // Act & Assert
    IllegalStateException exception = assertThrows(
        IllegalStateException.class,
        () -> user.withStatus(UserStatus.ACTIVE)
    );
    assertEquals("User is already deleted.", exception.getMessage());
  }

  @Test
  void update_shouldThrowExceptionWhenUserIsDeleted() {
    // Arrange
    User user = UserProvider.randomUser(Identifier.unique());
    user.withStatus(UserStatus.DELETED);

    // Act & Assert
    IllegalStateException exception = assertThrows(
        IllegalStateException.class,
        () -> user.update("New Name", "new@email.com", "+5511999999999", Collections.emptyList(),
            Preferences.of(true, NotificationPreferences.of(true, true, true)))
    );
    assertEquals("Cannot update a deleted user.", exception.getMessage());
  }
}