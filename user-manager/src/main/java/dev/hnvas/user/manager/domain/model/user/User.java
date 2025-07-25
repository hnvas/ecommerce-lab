package dev.hnvas.user.manager.domain.model.user;

import java.time.Instant;
import java.util.List;
import java.util.Set;

import dev.hnvas.user.manager.domain.concerns.AggregateRoot;
import dev.hnvas.user.manager.domain.concerns.Identifier;

public class User extends AggregateRoot {

  private final String authId;
  private String fullName;
  private String email;
  private String phone;
  private final Set<Role> roles;
  private UserStatus status;
  private List<Address> addresses;
  private Preferences preferences;
  private final Instant createdAt;
  private Instant updatedAt;

  private User(
      Identifier id,
      String authId,
      String fullName,
      String email,
      String phone,
      Set<Role> roles,
      UserStatus status,
      List<Address> addresses,
      Preferences preferences,
      Instant createdAt,
      Instant updatedAt) {
    super(id);
    this.authId = authId;
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.roles = roles;
    this.status = status;
    this.addresses = addresses;
    this.preferences = preferences;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public static User create(
      String authId,
      String fullName,
      String email,
      String phone,
      Set<Role> roles,
      UserStatus status,
      List<Address> addresses,
      Preferences preferences) {
    Instant now = Instant.now();
    return new User(
        Identifier.unique(),
        authId,
        fullName,
        email,
        phone,
        roles,
        status,
        addresses,
        preferences,
        now,
        now);
  }

  public static User of(
      Identifier id,
      String authId,
      String fullName,
      String email,
      String phone,
      Set<Role> roles,
      UserStatus status,
      List<Address> addresses,
      Preferences preferences,
      Instant createdAt,
      Instant updatedAt) {
    return new User(
        id,
        authId,
        fullName,
        email,
        phone,
        roles,
        status,
        addresses,
        preferences,
        createdAt,
        updatedAt);
  }

  public User update(
      String fullName,
      String email,
      String phone,
      List<Address> addresses,
      Preferences preferences) {
    if (this.status == UserStatus.DELETED) {
      throw new IllegalStateException("Cannot update a deleted user.");
    }
    this.fullName = fullName;
    this.email = email;
    this.phone = phone;
    this.addresses = addresses;
    this.preferences = preferences;
    this.updatedAt = Instant.now();
    return this;
  }

  public void withStatus(UserStatus status) {
    if (this.status == UserStatus.DELETED) {
      throw new IllegalStateException("User is already deleted.");
    } else if (this.status != status) {
      this.status = status;
      this.updatedAt = Instant.now();
    }
  }

  public String authId() {
    return authId;
  }

  public String fullName() {
    return fullName;
  }

  public String email() {
    return email;
  }

  public String phone() {
    return phone;
  }

  public Set<Role> roles() {
    return roles;
  }

  public UserStatus status() {
    return status;
  }

  public List<Address> addresses() {
    return addresses;
  }

  public Preferences preferences() {
    return preferences;
  }

  public Instant createdAt() {
    return createdAt;
  }

  public Instant updatedAt() {
    return updatedAt;
  }
}
