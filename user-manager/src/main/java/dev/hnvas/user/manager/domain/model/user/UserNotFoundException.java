package dev.hnvas.user.manager.domain.model.user;

import dev.hnvas.user.manager.domain.concerns.DomainException;

public class UserNotFoundException extends DomainException {

  private static final String MESSAGE = "User %s not found";

  public UserNotFoundException(String id) {
    super(String.format(MESSAGE, id));
  }

  public UserNotFoundException(String id, Throwable cause) {
    super(String.format(MESSAGE, id), cause);
  }
}
