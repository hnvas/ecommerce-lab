package dev.hnvas.user.manager.domain.concerns;

import java.util.Objects;
import java.util.UUID;

public class Identifier extends ValueObject<String> {

  private final UUID id;

  private Identifier(UUID id) {
    Objects.requireNonNull(id, "'id' should not be null");
    this.id = id;
  }

  public static Identifier unique() {
    return of(UUID.randomUUID());
  }

  public static Identifier of(UUID id) {
    return new Identifier(id);
  }

  public static Identifier of(String id) {
    return new Identifier(UUID.fromString(id));
  }

  @Override
  public String value() {
    return id.toString();
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Identifier that = (Identifier) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }
}
