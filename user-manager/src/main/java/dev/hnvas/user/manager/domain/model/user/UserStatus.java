package dev.hnvas.user.manager.domain.model.user;

public enum UserStatus {
  ACTIVE,
  INACTIVE,
  DELETED;

  public boolean is(UserStatus status) {
    return this == status;
  }
}
